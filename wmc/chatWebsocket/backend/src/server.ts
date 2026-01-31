import express from "express";
import * as http from "node:http";
import {WebSocketServer, WebSocket, RawData} from "ws";
import {ChatMessage, ClientMsg} from "./model/interfaces";

const PORT_NUMBER: number = 3000;
const app = express();
app.use(express.json())

const server = http.createServer(app)
const wss = new WebSocketServer({ server, path: "/ws" })
const clients = new Set<WebSocket>

wss.on('connection', (ws: WebSocket) => {
    ws.send("connected")

    clients.add(ws);
    ws.send(JSON.stringify({type: "REGISTERED", msg: "Registered"}))

    ws.on('message', (data: RawData) => {
        const msg: ClientMsg = JSON.parse(data.toString());
        switch (msg.type) {
            default:{
                break;
            }
        }
    })
});

app.post("/chat", (req: Request, res: Response) => {
    const name: string = req.body.name;
    const chat: string = req.body.chat;

    if(!name){
        return res.status(403).json({msg: "name is missing"})
    }

    if(!chat){
        return res.status(403).json({msg: "chat is missing"})
    }

    const chatMessage: ChatMessage = {
        name: name,
        message: chat,
        timestamp: Date.now()
    }

    wss.clients.forEach((ws) => {
        ws.send(JSON.stringify({
            type: "CHAT",
            chat: chatMessage
        }))
    })

    return res.status(200).json({ msg: "Message sent to clients" })
});


server.listen(PORT_NUMBER, () => {
    console.log(`Listening on Port ${PORT_NUMBER}`)
});