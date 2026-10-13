import { Project, SyntaxKind } from 'ts-morph';
import * as fs from 'fs';
import * as path from 'path';

const project = new Project();

const versions = ['v0', 'v1'];
const files = [
    { name: 'server_to_client.iface.ts', section: 'Server to Client Messages', type: "packet" },
    { name: 'client_to_server.iface.ts', section: 'Client to Server Messages', type: "packet" },
    { name: 'shared.iface.ts', section: 'Shared Objects', type: "shared" }
];

function processDescription(docs, text) {
    let cleanText = '';
    if (docs && docs.length > 0) {
        cleanText = docs.map(d => d.getDescription()).join(' ').replace(/\(\r\) ?\n/g, ' ').trim();
    } else if (text) {
        cleanText = text.replace(/\(\r\)?\n/g, ' ').trim();
    }
    return cleanText;
}

versions.forEach(version => {
    let markdownOutput = `# Rebuttal Protocol ${version}\n\n`;

    let fileFound = false;


    files.forEach(fileSpec => {
        const filePath = path.join(process.cwd(), 'iface', version, fileSpec.name);

        if (!fs.existsSync(filePath)) {
            return;
        }
        let interfacesOutput = "";
        let interfacesCount = 0;


        fileFound = true;
        interfacesOutput += `## ${fileSpec.section}\n\n`;

        const sourceFile = project.addSourceFileAtPath(filePath);
        const interfaces = sourceFile.getInterfaces();

        interfaces.forEach(iface => {
            const ifaceName = iface.getName();
            let packetTitle = '';

            const typeProperty = iface.getProperty('type');
            if (fileSpec.type == "packet") {
                packetTitle = typeProperty.getType().getText(typeProperty).replaceAll("\"", "");
            } else {
                packetTitle = ifaceName;

            }

            interfacesOutput += `### \`${packetTitle}\`\n\n`;

            const interfaceDocs = iface.getJsDocs();
            let packetSummary = '';
            if (interfaceDocs.length > 0) {
                packetSummary = interfaceDocs.map(d => d.getDescription()).join('\n\n').trim();
            }


            let tableMarkdown = "";
            let tableCount = 0;
            tableMarkdown += `| Key | Type | Values |\n`;
            tableMarkdown += `| :--- | :--- | :--- |\n`;

            iface.getProperties().forEach(prop => {
                const propName = prop.getName();
                if (propName === "type" && fileSpec.type == "packet") { return; }
                const propType = prop.getType().getText(prop);

                const propDocs = prop.getJsDocs();
                let descriptiveComment = '';

                const leadingCommentRanges = prop.getLeadingCommentRanges();
                if (leadingCommentRanges.length > 0) {
                    descriptiveComment = leadingCommentRanges.map(r => r.getText()).join(' ');
                    descriptiveComment = descriptiveComment.replace(/\/\/|\/\*|\*\//g, '').trim();
                }

                const finalConstraintColumn = processDescription(propDocs, descriptiveComment);
                tableCount++;
                tableMarkdown += `| \`${propName}\` | \`${propType}\` | ${finalConstraintColumn} |\n`;
            });
            if (tableCount > 0) {
                interfacesOutput += `${tableMarkdown}\n\n`;
            }
            if (packetSummary) {
                interfacesOutput += `${packetSummary}\n\n`;
            }
            interfacesOutput += `\n`;
            if (tableCount > 0 || packetSummary.length > 1) {
                interfacesCount++;
            }
        });
        if (interfacesCount > 0) {
            markdownOutput += interfacesOutput;
        }
        project.removeSourceFile(sourceFile);
    });

    if (fileFound) {
        const outputFilename = `iface/${version}/README.md`;
        fs.writeFileSync(outputFilename, markdownOutput, 'utf8');
    }
});
