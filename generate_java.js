// Turns Protocol TypeScript types into Java types
import fs from "node:fs";
import path from "node:path";
import { Project, SyntaxKind } from "ts-morph";

const OUT_DIR = path.resolve(process.env.OUT_DIR || "dist/java");
const BASE_PKG = "uk.co.rebuttalchat.java.protocol";
const UUID_ALIASES = new Set(["ConnUUID", "RoomUUID", "UserUUID", "PeerUUID"]);

const project = new Project({ compilerOptions: { strictNullChecks: true } });
project.addSourceFilesAtPaths("iface/**/*.iface.ts");

/* Java Readability */
function toPascal(snake) {
    return snake.split("_").filter(Boolean).map(s => s[0].toUpperCase() + s.slice(1)).join("");
}

function toCamel(snake) {
    const p = toPascal(snake);
    return p[0].toLowerCase() + p.slice(1);
}

/* Check for breaking names */
function safeJavaIdent(name) {
    const reserved = new Set([
        "default", "switch", "case", "class", "interface", "package",
        "private", "public", "static", "final", "boolean", "int",
        "long", "double", "null", "true", "false"
    ]);
    return reserved.has(name) ? name + "_" : name;
}

/* Put the binding in place */
function writeJavaFile(pkg, className, content) {
    const dir = path.join(OUT_DIR, ...pkg.split("."));
    fs.mkdirSync(dir, { recursive: true });
    fs.writeFileSync(path.join(dir, `${className}.java`), content, "utf8");
}

function classifyVersion(filePath) {
    if (filePath.includes("/v0/")) return "v0";
    if (filePath.includes("/v1/")) return "v1";
    return "root";
}

function classifyRole(name) {
    if (name.includes("_cts_")) return "cts";
    if (name.includes("_stc_")) return "stc";
    return "shared";
}



const interfaces = new Map();
const typeAliases = new Map();

for (const sf of project.getSourceFiles()) {
    const ver = classifyVersion(sf.getFilePath().replace(/\\/g, "/"));
    for (const iface of sf.getInterfaces()) interfaces.set(iface.getName(), { ver, iface });
    for (const alias of sf.getTypeAliases()) typeAliases.set(alias.getName(), { ver, alias });
}

/* Making a whole protocol out of Typescript seemed like a good
   idea at the time... */
const unionParents = new Map();
const aliasParents = new Map();
for (const [aliasName, { alias }] of typeAliases) {
    const tn = alias.getTypeNode();
    if (tn && tn.getKind() === SyntaxKind.UnionType) {
        const members = tn.getTypeNodes();
        if (members.every(m => m.getKind() === SyntaxKind.TypeReference)) {
            for (const m of members) {
                const target = m.getText();
                if (interfaces.has(target)) {
                    if (!unionParents.has(target)) unionParents.set(target, new Set());
                    unionParents.get(target).add(aliasName);
                } else if (typeAliases.has(target)) {
                    if (!aliasParents.has(target)) aliasParents.set(target, new Set());
                    aliasParents.get(target).add(aliasName);
                }
            }
        }
    }
}
function annotateType(annotation, javaType) {
    if (!annotation) return javaType;
    const genericStart = javaType.indexOf("<");
    const raw = genericStart === -1 ? javaType : javaType.slice(0, genericStart);
    const generics = genericStart === -1 ? "" : javaType.slice(genericStart);
    const lastDot = raw.lastIndexOf(".");
    if (lastDot === -1) return `${annotation} ${raw}${generics}`;
    return `${raw.slice(0, lastDot + 1)}${annotation} ${raw.slice(lastDot + 1)}${generics}`;
}


function parseFieldType(propSig, currentVer, currentName) {
    const rawName = propSig.getName();
    const isQuestion = propSig.hasQuestionToken();
    const typeNode = propSig.getTypeNode();

    if (rawName === "type" && typeNode && typeNode.getKind() === SyntaxKind.LiteralType) {
        return { kind: "discriminator", literal: String(typeNode.getLiteral().getLiteralValue()) };
    }

    let nullable = false;
    let optional = isQuestion;
    let coreNode = typeNode;

    if (typeNode && typeNode.getKind() === SyntaxKind.UnionType) {
        const nonNullUndefined = [];
        for (const p of typeNode.getTypeNodes()) {
            const txt = p.getText();
            if (txt === "null" || p.getKind() === SyntaxKind.NullKeyword) nullable = true;
            else if (txt === "undefined" || p.getKind() === SyntaxKind.UndefinedKeyword) {
                if (isQuestion) {
                    throw new Error(
                        `Redundant '| undefined' on optional property '${currentName}.${rawName}'; use either '${rawName}?: ...' or '${rawName}: ... | undefined'`
                    );
                }
                optional = true;
            } else nonNullUndefined.push(p);
        }
        if (nonNullUndefined.length === 1) coreNode = nonNullUndefined[0];
    }

    const mapped = mapCoreTypeNode(coreNode, currentVer, currentName, rawName);
    const valueAnnotatedType = annotateType(
        nullable ? "@Nullable" : "@NonNull",
        mapped.javaType
    );

    const annotatedType = optional
        ? `@NonNull Presence<${valueAnnotatedType}>`
        : valueAnnotatedType;

    return {
        kind: "field",
        wireName: rawName,
        javaName: safeJavaIdent(toCamel(rawName)),
        nullable,
        optional,
        annotatedType,
        valueAnnotatedType,
        ...mapped
    };
}
const ALLOWED_UNKNOWN_FIELDS = new Set([
    "v1_cts_peer_video.payload",
    "v1_stc_peer_video.payload",
]);

function mapCoreTypeNode(node, currentVer, currentName, wireName) {
    if (!node) {
        throw new Error(`Missing type annotation on ${currentName}.${wireName}`);
    }
    const k = node.getKind();

    if (k === SyntaxKind.StringKeyword) return { javaType: "String", cat: "string" };
    if (k === SyntaxKind.BooleanKeyword) return { javaType: "Boolean", cat: "boolean" };

    if (k === SyntaxKind.UnknownKeyword || k === SyntaxKind.AnyKeyword) {
        const fieldKey = `${currentName}.${wireName}`;
        if (!ALLOWED_UNKNOWN_FIELDS.has(fieldKey)) {
            throw new Error(`Disallowed 'any'/'unknown' on ${fieldKey}`);
        }
        return { javaType: "Object", cat: "unknown" };
    }

    if (k === SyntaxKind.NumberKeyword) {
        if (["spacing", "step", "duration", "min", "max"].includes(wireName) ||
            (wireName === "value" && ["v1_shared_ui_slider", "v1_shared_ui_numberinput"].includes(currentName))) {
            return { javaType: "Double", cat: "double" };
        }
        if (wireName.endsWith("_at") || ["last_seen", "size", "idx", "segment"].includes(wireName)) {
            return { javaType: "Long", cat: "long" };
        }
        return { javaType: "Integer", cat: "int" };
    }

    if (k === SyntaxKind.ArrayType) {
        const elem = mapCoreTypeNode(node.getElementTypeNode(), currentVer, currentName, wireName);
        if (elem.cat === "unknown") {
            throw new Error(`Array of 'any'/'unknown' is forbidden on ${currentName}.${wireName}`);
        }
        return {
            javaType: `java.util.List<${annotateType("@NonNull", elem.javaType)}>`,
            cat: "list",
            elem
        };

    }

    if (k === SyntaxKind.TypeLiteral) {
        const idx = node.getIndexSignatures()[0];
        if (idx) {
            const keyMapped = mapIndexKeyType(idx);
            const valMapped = mapCoreTypeNode(idx.getReturnTypeNode(), currentVer, currentName, wireName);
            if (valMapped.cat === "unknown") {
                throw new Error(`Map with 'any'/'unknown' values is forbidden on ${currentName}.${wireName}`);
            }
            return {
                javaType: `java.util.Map<${keyMapped.javaType}, ${valMapped.javaType}>`,
                cat: "map",
                key: keyMapped,
                val: valMapped
            };
        }
    }

    if (k === SyntaxKind.UnionType) {
        throw new Error(`Inline union on ${fieldKey} (${node.getText()}) must be extracted to a named type alias`);
    }

    const symName = node.getType?.().getSymbol?.()?.getName?.();
    const rawRef = (k === SyntaxKind.TypeReference ? node.getTypeName().getText() : node.getText()).trim();
    const refName = (interfaces.has(rawRef) || typeAliases.has(rawRef) || UUID_ALIASES.has(rawRef))
        ? rawRef
        : (symName ?? rawRef);
    /* Since UUID looks bad in Camel... */
    if (UUID_ALIASES.has(refName)) {
        return { javaType: refName.replace("UUID", "Id"), cat: "uuid" };
    }
    if (interfaces.has(refName)) return { javaType: toPascal(refName), cat: "object", refName };
    if (typeAliases.has(refName)) {
        const aliasNode = typeAliases.get(refName).alias.getTypeNode();
        if (aliasNode && aliasNode.getKind() === SyntaxKind.UnionType) {
            const isEnum = aliasNode.getTypeNodes().every(m => m.getKind() === SyntaxKind.LiteralType);
            return { javaType: toPascal(refName), cat: isEnum ? "enum" : "union", refName };
        }
    }

    throw new Error(`Unsupported type '${node.getText()}' on ${currentName}.${wireName}`);
}

function genJsonWriteExpr(field, expr) {
    switch (field.cat) {
        case "string":
        case "boolean":
        case "int":
        case "long":
        case "double":
        case "unknown": return `ProtocolJson.encodeAny(${expr})`;
        case "uuid": return `${expr}.toString()`;
        case "enum": return `${expr}.wireValue()`;
        case "object":
        case "union": return `${expr}.toJson()`;
        case "list": return `ProtocolJson.toJsonArray(${expr}, item -> ${genJsonWriteExpr(field.elem, "item")})`;
        case "map": return `ProtocolJson.toJsonObject(${expr}, ${field.key.writeKey}, val -> ${genJsonWriteExpr(field.val, "val")})`;
    }
}

function genJsonReadExpr(field, objExpr, keyExpr) {
    switch (field.cat) {
        case "string": return `ProtocolJson.requireString(${objExpr}, ${keyExpr})`;
        case "uuid": return `${field.javaType}.of(ProtocolJson.requireUuid(${objExpr}, ${keyExpr}))`;
        case "boolean": return `ProtocolJson.requireBoolean(${objExpr}, ${keyExpr})`;
        case "int": return `ProtocolJson.requireInt(${objExpr}, ${keyExpr})`;
        case "long": return `ProtocolJson.requireLong(${objExpr}, ${keyExpr})`;
        case "double": return `ProtocolJson.requireDouble(${objExpr}, ${keyExpr})`;
        case "unknown": return `ProtocolJson.requireAny(${objExpr}, ${keyExpr})`;
        case "enum": return `${field.javaType}.fromWire(ProtocolJson.requireString(${objExpr}, ${keyExpr}))`;
        case "object":
        case "union": return `${field.javaType}.fromJson(ProtocolJson.requireObject(${objExpr}, ${keyExpr}))`;
        case "list": {
            const itemRead = genJsonReadExpr(field.elem, "arr", "i")
                .replace("requireString(arr, i)", "requireArrayString(arr, i)")
                .replace("requireUuid(arr, i)", "requireArrayUuid(arr, i)")
                .replace("requireAny(arr, i)", "requireArrayAny(arr, i)")
                .replace("requireObject(arr, i)", "requireArrayObject(arr, i)");
            return `ProtocolJson.requireList(${objExpr}, ${keyExpr}, (arr, i) -> ${itemRead})`;
        }
        case "map": {
            const valRead = genJsonReadExpr(field.val, "mapObj", "k");
            return `ProtocolJson.requireMap(${objExpr}, ${keyExpr}, ${field.key.readKey}, (mapObj, k) -> ${valRead})`;
        }
    }
}

writeJavaFile(BASE_PKG, "Presence", [
    `package ${BASE_PKG};`,
    "import java.util.Objects;",
    "public record Presence<T>(State state, T value) {",
    "    public enum State { ABSENT, NULL, VALUE }",
    "    public Presence {",
    "        Objects.requireNonNull(state, \"state\");",
    "        if (state == State.VALUE) Objects.requireNonNull(value, \"value\");",
    "        else if (value != null) throw new IllegalArgumentException(\"Only VALUE may carry a value\");",
    "    }",
    "    public static <T> Presence<T> absent() { return new Presence<>(State.ABSENT, null); }",
    "    public static <T> Presence<T> nullValue() { return new Presence<>(State.NULL, null); }",
    "    public static <T> Presence<T> of(T value) { return new Presence<>(State.VALUE, value); }",
    "    public boolean isAbsent() { return state == State.ABSENT; }",
    "    public boolean isNull() { return state == State.NULL; }",
    "    public boolean isValue() { return state == State.VALUE; }",
    "    public T orNull() { return value; }",
    "    public T requireValue() { if (state != State.VALUE) throw new IllegalStateException(\"Expected VALUE, got \" + state); return value; }",
    "}"
].join("\n"));


writeJavaFile(BASE_PKG, "ProtocolException", [
    `package ${BASE_PKG};`,
    "public final class ProtocolException extends RuntimeException {",
    "    public ProtocolException(String message) { super(message); }",
    "}"
].join("\n"));

writeJavaFile(BASE_PKG, "ProtocolJson", [
    `package ${BASE_PKG};`,
    "import org.json.*;",
    "import java.util.*;",
    "import java.util.function.*;",
    "public final class ProtocolJson {",
    "    private ProtocolJson() {}",
    "    public static void requireKey(JSONObject obj, String key) { if (!obj.has(key)) throw new ProtocolException(\"Missing key: \" + key); }",
    "    public static boolean isAbsentOrNull(JSONObject obj, String key) { return !obj.has(key) || obj.isNull(key); }",
    "    public static String requireString(JSONObject obj, String key) { requireKey(obj, key); try { if (!(obj.get(key) instanceof String s)) throw new ProtocolException(\"Expected string: \" + key); return s; } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static UUID parseUuid(String raw) { try { return UUID.fromString(raw); } catch (IllegalArgumentException e) { throw new ProtocolException(\"Invalid UUID: \" + raw); } }",
    "    public static UUID requireUuid(JSONObject obj, String key) { String raw = requireString(obj, key); try { return UUID.fromString(raw); } catch (IllegalArgumentException e) { throw new ProtocolException(\"Invalid UUID for \" + key + \": \" + raw); } }",
    "    public static boolean requireBoolean(JSONObject obj, String key) { requireKey(obj, key); try { if (!(obj.get(key) instanceof Boolean b)) throw new ProtocolException(\"Expected boolean: \" + key); return b; } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static int requireInt(JSONObject obj, String key) { requireKey(obj, key); try { if (!(obj.get(key) instanceof Number n)) throw new ProtocolException(\"Expected number: \" + key); return n.intValue(); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static long requireLong(JSONObject obj, String key) { requireKey(obj, key); try { if (!(obj.get(key) instanceof Number n)) throw new ProtocolException(\"Expected number: \" + key); return n.longValue(); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static double requireDouble(JSONObject obj, String key) { requireKey(obj, key); try { if (!(obj.get(key) instanceof Number n)) throw new ProtocolException(\"Expected number: \" + key); return n.doubleValue(); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static Object requireAny(JSONObject obj, String key) { requireKey(obj, key); try { return obj.get(key); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static JSONObject requireObject(JSONObject obj, String key) { requireKey(obj, key); try { if (!(obj.get(key) instanceof JSONObject o)) throw new ProtocolException(\"Expected object: \" + key); return o; } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static String requireArrayString(JSONArray arr, int idx) { try { if (!(arr.get(idx) instanceof String s)) throw new ProtocolException(\"Expected string at: \" + idx); return s; } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static UUID requireArrayUuid(JSONArray arr, int idx) { String raw = requireArrayString(arr, idx); try { return UUID.fromString(raw); } catch (IllegalArgumentException e) { throw new ProtocolException(\"Invalid UUID at \" + idx + \": \" + raw); } }",
    "    public static JSONObject requireArrayObject(JSONArray arr, int idx) { try { if (!(arr.get(idx) instanceof JSONObject o)) throw new ProtocolException(\"Expected object at: \" + idx); return o; } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static <T> List<T> requireList(JSONObject obj, String key, BiFunction<JSONArray, Integer, T> mapper) { requireKey(obj, key); try { if (!(obj.get(key) instanceof JSONArray arr)) throw new ProtocolException(\"Expected array: \" + key); List<T> out = new ArrayList<>(arr.length()); for (int i = 0; i < arr.length(); i++) out.add(mapper.apply(arr, i)); return Collections.unmodifiableList(out); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } }",
    "    public static <K, V> Map<K, V> requireMap(JSONObject obj, String key, Function<String, K> keyMapper, BiFunction<JSONObject, String, V> valMapper) { JSONObject mapObj = requireObject(obj, key); Map<K, V> out = new LinkedHashMap<>(); Iterator<String> keys = mapObj.keys(); while (keys.hasNext()) { String k = keys.next(); out.put(keyMapper.apply(k), valMapper.apply(mapObj, k)); } return Collections.unmodifiableMap(out); }",
    "    public static <T> JSONArray toJsonArray(List<T> list, Function<T, Object> mapper) { JSONArray arr = new JSONArray(); for (T item : list) arr.put(mapper.apply(item)); return arr; }",
    "    public static Object encodeAny(Object val) { if (val == null || val == JSONObject.NULL) return JSONObject.NULL; if (val instanceof String || val instanceof Number || val instanceof Boolean || val instanceof JSONObject || val instanceof JSONArray) return val; if (val instanceof Map<?, ?> map) { JSONObject obj = new JSONObject(); try { for (Map.Entry<?, ?> e : map.entrySet()) if (e.getKey() != null) obj.put(String.valueOf(e.getKey()), encodeAny(e.getValue())); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } return obj; } if (val instanceof Iterable<?> it) { JSONArray arr = new JSONArray(); for (Object item : it) arr.put(encodeAny(item)); return arr; } throw new ProtocolException(\"Unsupported unknown payload type: \" + val.getClass().getName()); }",
    "    public static <K, V> JSONObject toJsonObject(Map<K, V> map, Function<K, String> keyMapper, Function<V, Object> valMapper) { JSONObject obj = new JSONObject(); try { for (Map.Entry<K, V> e : map.entrySet()) obj.put(keyMapper.apply(e.getKey()), valMapper.apply(e.getValue())); } catch (JSONException e) { throw new ProtocolException(e.getMessage()); } return obj; }",
    "}"
].join("\n"));

for (const aliasName of UUID_ALIASES) {
    const idClassName = aliasName.replace("UUID", "Id");
    writeJavaFile(BASE_PKG, idClassName, [
        `package ${BASE_PKG};`,
        "import java.io.Serializable;",
        "import java.util.Objects;",
        "import java.util.UUID;",
        `public record ${idClassName}(UUID value) implements Serializable {`,
        `    public ${idClassName} { Objects.requireNonNull(value, "value"); }`,
        `    public static ${idClassName} random() { return new ${idClassName}(UUID.randomUUID()); }`,
        `    public static ${idClassName} of(UUID raw) { return raw != null ? new ${idClassName}(raw) : null; }`,
        `    public static ${idClassName} parse(String raw) { return new ${idClassName}(UUID.fromString(raw)); }`,
        "    @Override public String toString() { return value.toString(); }",
        "}"
    ].join("\n"));
}

for (const [aliasName, { ver, alias }] of typeAliases) {
    if (UUID_ALIASES.has(aliasName)) continue;
    const className = toPascal(aliasName);
    const tn = alias.getTypeNode();

    if (tn && tn.getKind() === SyntaxKind.UnionType) {
        const members = tn.getTypeNodes();
        if (members.every(m => m.getKind() === SyntaxKind.LiteralType)) {
            const values = members.map(m => String(m.getLiteral().getLiteralValue()));
            const enumConsts = values.map(v => "    " + v.toUpperCase().replace(/[^A-Z0-9]/g, "_") + "(\"" + v + "\")").join(",\n");
            writeJavaFile(BASE_PKG, className, [
                `package ${BASE_PKG};`,
                `import ${BASE_PKG}.ProtocolException;`,
                `public enum ${className} {`,
                `${enumConsts};`,
                "    private final String wire;",
                `    ${className}(String wire) { this.wire = wire; }`,
                "    public String wireValue() { return wire; }",
                `    public static ${className} fromWire(String raw) { for (${className} v : values()) if (v.wire.equals(raw)) return v; throw new ProtocolException("Unknown ${aliasName}: " + raw); }`,
                "}"
            ].join("\n"));
        } else if (members.every(m => m.getKind() === SyntaxKind.TypeReference)) {
            const memberNames = members.map(m => m.getText());
            const getMemberFqcn = (m) => {
                const mVer = interfaces.get(m)?.ver ?? typeAliases.get(m)?.ver ?? ver;
                return BASE_PKG + "." + toPascal(m);
            };
            const validMembers = memberNames.filter(m => interfaces.has(m) || typeAliases.has(m));
            const permits = validMembers.map(getMemberFqcn).join(", ");
            const superUnions = aliasParents.get(aliasName);
            const extendsClause = superUnions && superUnions.size > 0
                ? " extends " + [...superUnions].map(getMemberFqcn).join(", ")
                : "";

            const leafInterfaces = [];
            const collectLeaves = (m) => {
                if (interfaces.has(m)) leafInterfaces.push(m);
                else if (typeAliases.has(m)) {
                    const sub = typeAliases.get(m).alias.getTypeNode();
                    if (sub && sub.getKind() === SyntaxKind.UnionType) {
                        sub.getTypeNodes().forEach(n => collectLeaves(n.getText()));
                    }
                }
            };
            validMembers.forEach(collectLeaves);

            const cases = leafInterfaces.map(m => {
                const { iface } = interfaces.get(m);
                const discVal = iface.getProperties().find(p => p.getName() === "type").getTypeNode().getLiteral().getLiteralValue();
                const fqcn = `${BASE_PKG}.${toPascal(m)}`;
                return `            case "${discVal}" -> ${fqcn}.fromJson(obj);`;
            }).join("\n");

            writeJavaFile(BASE_PKG, className, [
                `package ${BASE_PKG};`,
                `import ${BASE_PKG}.ProtocolException;`,
                `import ${BASE_PKG}.ProtocolJson;`,
                "import org.json.JSONObject;",
                `public sealed interface ${className}${extendsClause} permits ${permits} {`,
                "    JSONObject toJson();",
                `    static ${className} parse(String rawJson) { try { return fromJson(new JSONObject(rawJson)); } catch (Exception e) { if (e instanceof ProtocolException pe) throw pe; throw new ProtocolException("Malformed JSON: " + e.getMessage()); } }`,
                `    static ${className} fromJson(JSONObject obj) {`,
                "        String type = ProtocolJson.requireString(obj, \"type\");",
                "        return switch (type) {",
                cases,
                "            default -> throw new ProtocolException(\"Unknown packet type: \" + type);",
                "        };",
                "    }",
                "}"
            ].join("\n"));
        }
    }
}

function mapIndexKeyType(idxSig) {
    const keyText = idxSig.getKeyTypeNode()?.getText().trim() ?? "string";
    if (UUID_ALIASES.has(keyText)) {
        const javaType = keyText.replace("UUID", "Id");
        return {
            javaType,
            writeKey: "k -> k.toString()",
            readKey: `k -> ${javaType}.of(ProtocolJson.parseUuid(k))`,
            readExpr: (v) => `${javaType}.of(ProtocolJson.parseUuid(${v}))`
        };
    }
    return {
        javaType: "String",
        writeKey: "k -> k",
        readKey: "k -> k",
        readExpr: (v) => v
    };
}


for (const [ifaceName, { ver, iface }] of interfaces) {
    const className = toPascal(ifaceName);

    const idxSigs = iface.getIndexSignatures();
    if (idxSigs.length > 0 && iface.getProperties().length === 0) {
        const keyMapped = mapIndexKeyType(idxSigs[0]);
        const valMapped = mapCoreTypeNode(idxSigs[0].getReturnTypeNode(), ver, ifaceName, ifaceName);
        writeJavaFile(BASE_PKG, className, [
            `package ${BASE_PKG};`,
            "import org.jspecify.annotations.NonNull;",
            "import org.json.JSONObject;",
            "import java.util.*;",
            `public record ${className}(Map<${keyMapped.javaType}, ${valMapped.javaType}> entries) {`,
            `    public JSONObject toJson() { return ProtocolJson.toJsonObject(entries, ${keyMapped.writeKey}, val -> ${genJsonWriteExpr(valMapped, "val")}); }`,
            `    public static ${className} fromJson(JSONObject obj) {`,
            `        Map<${keyMapped.javaType}, ${valMapped.javaType}> map = new LinkedHashMap<>();`,
            "        Iterator<String> keys = obj.keys();",
            `        while (keys.hasNext()) { String rawKey = keys.next(); map.put(${keyMapped.readExpr("rawKey")}, ${genJsonReadExpr(valMapped, "obj", "rawKey")}); }`,
            `        return new ${className}(Collections.unmodifiableMap(map));`,
            "    }",
            "}"
        ].join("\n"));
        continue;
    }


    const parsedProps = iface.getProperties().map(p => parseFieldType(p, ver, ifaceName));
    const disc = parsedProps.find(p => p.kind === "discriminator");
    const fields = parsedProps.filter(p => p.kind === "field");

    const parents = unionParents.get(ifaceName);
    const impls = parents && parents.size > 0
        ? " implements " + [...parents].map(p => `${BASE_PKG}.${toPascal(p)}`).join(", ")
        : "";

    const comps = fields.map(f => `${f.annotatedType} ${f.javaName}`).join(", ");
    const ctorChecks = fields.flatMap(f => {
        if (f.optional) {
            return [
                `        java.util.Objects.requireNonNull(${f.javaName}, "${f.wireName}");`,
                ...(!f.nullable
                    ? [`        if (${f.javaName}.isNull()) throw new IllegalArgumentException("${f.wireName} cannot be null");`]
                    : [])
            ];
        }

        if (!f.nullable) {
            return [
                `        java.util.Objects.requireNonNull(${f.javaName}, "${f.wireName}");`
            ];
        }

        return [];
    });

    const compactCtor = ctorChecks.length > 0
        ? [`    public ${className} {`, ...ctorChecks, "    }"]
        : [];

    const convenienceGetters = fields.flatMap(f => {
        const pascalField = toPascal(f.wireName);
        const orNullName = safeJavaIdent(`${f.javaName}OrNull`);
        const nullableType = annotateType("@Nullable", f.javaType);
        const nonNullType = annotateType("@NonNull", f.javaType);
        if (f.optional) {
            return [
                `    public ${nullableType} ${orNullName}() { return ${f.javaName}.orNull(); }`,
                `    public ${nonNullType} require${pascalField}() { return ${f.javaName}.requireValue(); }`,
            ];
        }
        if (f.nullable) {
            return [
                `    public ${nonNullType} require${pascalField}() { return java.util.Objects.requireNonNull(${f.javaName}, "${f.wireName}"); }`,
            ];
        }
        return [];
    });



    const toJson = ["        JSONObject obj = new JSONObject();", "        try {"];
    if (disc) toJson.push(`            obj.put("type", "${disc.literal}");`);
    for (const f of fields) {
        const w = genJsonWriteExpr(f, f.javaName);
        if (f.optional) {
            const valueWrite = genJsonWriteExpr(f, `${f.javaName}.value()`);

            toJson.push(
                `            if (${f.javaName}.isValue()) obj.put("${f.wireName}", ${valueWrite});`
            );

            if (f.nullable) {
                toJson.push(
                    `            else if (${f.javaName}.isNull()) obj.put("${f.wireName}", JSONObject.NULL);`
                );
            } else {
                toJson.push(
                    `            else if (${f.javaName}.isNull()) throw new ProtocolException("Unexpected null: ${f.wireName}");`
                );
            }
        }
        else if (f.nullable) toJson.push(`            obj.put("${f.wireName}", ${f.javaName} == null ? JSONObject.NULL : ${w});`);
        else if (f.isPrimitive) toJson.push(`            obj.put("${f.wireName}", ${w});`);
        else toJson.push(`            java.util.Objects.requireNonNull(${f.javaName}, "${f.wireName}"); obj.put("${f.wireName}", ${w});`);
    }
    toJson.push(`        } catch (org.json.JSONException e) { throw new ${BASE_PKG}.ProtocolException(e.getMessage()); }`, "        return obj;");

    const fromJson = [];
    for (const f of fields) {
        const r = genJsonReadExpr(f, "obj", `"${f.wireName}"`);
        if (f.optional) {
            const innerType = annotateType(f.nullable ? "@Nullable" : "@NonNull", f.javaType);

            fromJson.push(`        Presence<${innerType}> ${f.javaName};`);
            fromJson.push(`        if (!obj.has("${f.wireName}")) {`);
            fromJson.push(`            ${f.javaName} = Presence.absent();`);
            fromJson.push(`        } else if (obj.isNull("${f.wireName}")) {`);

            if (f.nullable) {
                fromJson.push(`            ${f.javaName} = Presence.nullValue();`);
            } else {
                fromJson.push(
                    `            throw new ProtocolException("Unexpected null: ${f.wireName}");`
                );
            }

            fromJson.push("        } else {");
            fromJson.push(`            ${f.javaName} = Presence.of(${r});`);
            fromJson.push("        }");
        } else if (f.nullable) {
            fromJson.push(
                `        ProtocolJson.requireKey(obj, "${f.wireName}"); ${f.javaType} ${f.javaName} = obj.isNull("${f.wireName}") ? null : ${r};`
            );
        } else {
            // This guard also rejects JSON null for `unknown`/`any`, whose reader
            // otherwise returns JSONObject.NULL.
            fromJson.push(`        ProtocolJson.requireKey(obj, "${f.wireName}");`);
            fromJson.push(`        if (obj.isNull("${f.wireName}")) throw new ProtocolException("Unexpected null: ${f.wireName}");`);
            fromJson.push(`        ${f.javaType} ${f.javaName} = ${r};`);
        }

    }

    const req = fields.filter(f => !f.optional);
    const opt = fields.filter(f => f.optional);
    const bDecls = fields.map(f =>
        `        private ${f.annotatedType} ${f.javaName}${f.optional ? " = Presence.absent()" : ""};`
    ).join("\n");

    const bParams = req.map(f =>
        `${f.annotatedType} ${f.javaName}`
    ).join(", ");

    const bAssigns = req.map(f => f.nullable
        ? `            this.${f.javaName} = ${f.javaName};`
        : `            this.${f.javaName} = java.util.Objects.requireNonNull(${f.javaName}, "${f.wireName}");`
    ).join("\n");

    const bOpts = opt.map(f => {
        const nullFallback = f.nullable ? "Presence.nullValue()" : "Presence.absent()";
        return [
            `        public Builder ${f.javaName}(${f.annotatedType} ${f.javaName}) {`,
            `            java.util.Objects.requireNonNull(${f.javaName}, "${f.wireName}");`,
            ...(!f.nullable
                ? [`            if (${f.javaName}.isNull()) throw new IllegalArgumentException("${f.wireName} cannot be null");`]
                : []),
            `            this.${f.javaName} = ${f.javaName};`,
            `            return this;`,
            `        }`,
            `        public Builder ${f.javaName}(${annotateType("@Nullable", f.javaType)} ${f.javaName}) {`,
            `            this.${f.javaName} = ${f.javaName} == null ? ${nullFallback} : Presence.of(${f.javaName});`,
            `            return this;`,
            `        }`,
        ].join("\n");
    }).join("\n");

    writeJavaFile(BASE_PKG, className, [
        `package ${BASE_PKG};`,
        `import ${BASE_PKG}.ProtocolJson;`,
        "import org.jspecify.annotations.NonNull;",
        "import org.jspecify.annotations.Nullable;",
        "import org.json.JSONObject;",
        `public record ${className}(${comps})${impls} {`,
        ...compactCtor,
        ...convenienceGetters,
        "    public JSONObject toJson() {",
        ...toJson,
        "    }",
        `    public static ${className} fromJson(JSONObject obj) {`,
        ...fromJson,
        `        return new ${className}(${fields.map(f => f.javaName).join(", ")});`,
        "    }",
        `    public static Builder builder(${bParams}) { return new Builder(${req.map(f => f.javaName).join(", ")}); }`,
        "    public static final class Builder {",
        bDecls,
        `        private Builder(${bParams}) {`,
        bAssigns,
        "        }",
        bOpts,
        `        public ${className} build() { return new ${className}(${fields.map(f => f.javaName).join(", ")}); }`,
        "    }",
        "}"
    ].join("\n"));
}
console.log("Generated RebuttalProtocol Java bindings " + OUT_DIR);
