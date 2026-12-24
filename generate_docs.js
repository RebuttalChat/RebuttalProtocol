import { Project } from 'ts-morph';
import * as fs from 'fs';
import * as path from 'path';

const project = new Project();

const versions = ['v0', 'v1'];
const files = [
    { name: 'server_to_client.iface.ts', section: 'Server to Client Messages', type: "packet" },
    { name: 'client_to_server.iface.ts', section: 'Client to Server Messages', type: "packet" },
    { name: 'shared.iface.ts', section: 'Shared Objects', type: "shared" }
];

function extractLeadingComments(node) {
    const ranges = node.getLeadingCommentRanges();
    if (!ranges || ranges.length === 0) return '';
    return ranges
        .map(r => r.getText().replace(/^\/\/\s?|^\/\*+\s?|\s?\*+\/$/g, '').replace(/^\s*\*\s?/gm, ''))
        .join(' ')
        .trim();
}

function processDescription(node, multiline = false) {
    const docs = node.getJsDocs();
    let cleanText = '';

    if (docs && docs.length > 0) {
        cleanText = docs.map(d => d.getDescription()).join(multiline ? '\n\n' : ' ').trim();
    } else {
        cleanText = extractLeadingComments(node);
    }

    if (!multiline) {
        cleanText = cleanText.replace(/\r?\n/g, ' ').trim();
    }
    return cleanText;
}

function escapePipes(text) {
    return text.replace(/\|/g, '\\|');
}

versions.forEach(version => {
    let markdownOutput = `# Rebuttal Protocol ${version}\n\n`;

    let fileFound = false;


    files.forEach(fileSpec => {
        const filePath = path.join(process.cwd(), 'iface', version, fileSpec.name);

        if (!fs.existsSync(filePath)) {
            return;
        }

        let sectionOutput = `## ${fileSpec.section}\n\n`;
        let itemCount = 0;
        fileFound = true;

        const sourceFile = project.addSourceFileAtPath(filePath);

        sourceFile.getInterfaces().forEach(iface => {
            const ifaceName = iface.getName();
            const typeProperty = iface.getProperty('type');

            let packetTitle = ifaceName;

            if (fileSpec.type === 'packet' && typeProperty) {
                packetTitle = typeProperty.getType().getText(typeProperty).replaceAll('"', '');
            }

            sectionOutput += `### \`${packetTitle}\`\n\n`;

            const packetSummary = processDescription(iface, true);

            let tableMarkdown = `| Key | Type | Values |\n`;
            tableMarkdown += `| :--- | :--- | :--- |\n`;
            let tableCount = 0;

            iface.getProperties().forEach(prop => {
                const propName = prop.getName();
                if (propName === 'type' && fileSpec.type === 'packet') return;

                const propType = escapePipes(prop.getType().getText(prop));
                const constraint = escapePipes(processDescription(prop, false));

                tableCount++;
                tableMarkdown += `| \`${propName}\` | \`${propType}\` | ${constraint} |\n`;
            });

            iface.getIndexSignatures().forEach(idx => {
                const keyName = idx.getKeyName();
                const keyType = idx.getKeyType().getText(idx);
                const returnType = escapePipes(idx.getReturnType().getText(idx));
                const constraint = escapePipes(processDescription(idx, false));

                tableCount++;
                tableMarkdown += `| \`[${keyName}: ${keyType}]\` | \`${returnType}\` | ${constraint} |\n`;
            });

            if (tableCount > 0) {
                sectionOutput += `${tableMarkdown}\n\n`;
            }
            if (packetSummary) {
                sectionOutput += `${packetSummary}\n\n`;
            }
            sectionOutput += `\n`;

            if (tableCount > 0 || packetSummary.length > 0) {
                itemCount++;
            }
        });

        sourceFile.getTypeAliases().forEach(alias => {
            const aliasName = alias.getName();
            const rawType = alias.getTypeNode()?.getText() || alias.getType().getText(alias);
            const cleanedRawType = rawType.replace(/^\s*\|\s*/, '').replace(/\s+/g, ' ').trim();
            const aliasType = escapePipes(cleanedRawType);
            const summary = processDescription(alias, true);

            sectionOutput += `### \`${aliasName}\`\n\n`;
            sectionOutput += `**Type:** \`${aliasType}\`\n\n`;
            if (summary) {
                sectionOutput += `${summary}\n\n`;
            }
            sectionOutput += `\n`;
            itemCount++;
        });
        if (itemCount > 0) {
            markdownOutput += sectionOutput;
        }
        project.removeSourceFile(sourceFile);
    });

    if (fileFound) {
        const outputFilename = path.join(process.cwd(), 'iface', version, 'README.md');
        const currentContent = fs.existsSync(outputFilename)
            ? fs.readFileSync(outputFilename, 'utf8')
            : null;

        if (currentContent !== markdownOutput) {
            fs.writeFileSync(outputFilename, markdownOutput, 'utf8');
            console.log(`Updated ${outputFilename}`);
        }
    }

});
