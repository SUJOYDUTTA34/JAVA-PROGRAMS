// Exercise 36. JavaScript back end for a notes page.
// Requires Node.js and a running MySQL server with the mysql command on PATH.
// Use a configured MySQL client account with permission to create the lab database.
// Optionally set MYSQL_CONFIG to the absolute path of a MySQL client option file.
// Run: node JavaScript/P36NotesServer.js
// GET /notes lists notes. POST /notes accepts JSON such as {"text":"Study Java"}.
const http = require("node:http");
const { execFile } = require("node:child_process");

function query(sql) {
    const options = ["--batch", "--raw", "--skip-column-names", "--default-character-set=utf8mb4"];
    if (process.env.MYSQL_CONFIG) {
        options.unshift("--defaults-file=" + process.env.MYSQL_CONFIG);
    }
    return new Promise((resolve, reject) => {
        const mysql = execFile("mysql", options, { windowsHide: true, timeout: 10000 },
            (error, output) => error ? reject(error) : resolve(output.trim()));
        mysql.stdin.on("error", reject);
        mysql.stdin.end(sql);
    });
}

function send(response, status, data) {
    response.writeHead(status, { "Content-Type": "application/json; charset=utf-8" });
    response.end(JSON.stringify(data));
}

async function handleRequest(request, response) {
    if (request.url !== "/notes") {
        return send(response, 404, { error: "Use /notes" });
    }
    try {
        if (request.method === "GET") {
            const rows = await query(`
                SELECT JSON_OBJECT('id', id, 'text', note_text)
                FROM lab36.notes ORDER BY id DESC LIMIT 100;
            `);
            const notes = rows ? rows.split(/\r?\n/).map(row => JSON.parse(row)) : [];
            return send(response, 200, notes);
        }

        if (request.method !== "POST") {
            response.setHeader("Allow", "GET, POST");
            return send(response, 405, { error: "Use GET or POST" });
        }
        if (request.headers["content-type"]?.split(";")[0] !== "application/json") {
            return send(response, 415, { error: "Send application/json" });
        }
        let body = "";
        request.setEncoding("utf8");
        for await (const chunk of request) {
            body += chunk;
            if (body.length > 4096) {
                return send(response, 413, { error: "Request too large" });
            }
        }
        let note;
        try {
            note = JSON.parse(body)?.text;
        } catch {
            return send(response, 400, { error: "Invalid JSON" });
        }
        if (typeof note !== "string" || !note.trim() || note.trim().length > 500) {
            return send(response, 400, { error: "Enter 1 to 500 characters" });
        }

        // Encode the text as a MySQL hex literal so it cannot change the SQL command.
        const hex = Buffer.from(note.trim(), "utf8").toString("hex");
        const id = await query(`
            INSERT INTO lab36.notes (note_text) VALUES (CONVERT(X'${hex}' USING utf8mb4));
            SELECT LAST_INSERT_ID();
        `);
        send(response, 201, { id: Number(id), text: note.trim() });
    } catch (error) {
        console.error(error.message);
        send(response, 500, { error: "Could not process the request" });
    }
}

async function start() {
    await query(`
        CREATE DATABASE IF NOT EXISTS lab36 CHARACTER SET utf8mb4;
        CREATE TABLE IF NOT EXISTS lab36.notes (
            id INT AUTO_INCREMENT PRIMARY KEY,
            note_text VARCHAR(500) NOT NULL
        ) CHARACTER SET utf8mb4;
    `);
    const server = http.createServer(handleRequest);
    server.on("error", error => {
        console.error(error.message);
        process.exitCode = 1;
    });
    server.listen(Number(process.env.PORT || 3036), "127.0.0.1", () => {
        console.log(`Notes API running at http://127.0.0.1:${server.address().port}/notes`);
    });
}

start().catch(error => {
    console.error("Check the MySQL server and client configuration.", error.message);
    process.exitCode = 1;
});
