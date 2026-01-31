import express from "express"
import {WebSocketServer, WebSocket, RawData} from "ws";
import {Request, Response} from "express";
import * as http from "node:http";
import {ClientMessage, GameState, Player} from "../model/interfaces";

const PORT_NUMBER: number = 3000;

const app = express()
app.use(express.json())

const server = http.createServer(app)
const wss = new WebSocketServer({ server, path: "/ws" })
export const clients = new Map<Player, WebSocket>;
export const currentGame: GameState = {
    currentTurn: null,
    phase: "LOBBY",
    players: [],
    turnsTaken: { p1: 0, p2: 0 },
    userNumbers: [],
    winner: null,
};

wss.on('connection', (ws: WebSocket) => {
    ws.send("connected")

    ws.on('message', (data: RawData) => {
        const msg: ClientMessage = JSON.parse(data.toString());
        switch (msg.type) {
            case "REGISTER":

                break;
            case "MOVE":
                
                break;

        }

    })
});

app.post("/api/lobby/join", (req: Request, res: Response) => {
    const clientId: string = req.body.clientId;
    const name: string = req.body.name;
    let role: string = 'p1';

    if(clients.size === 2){
        return res.status(409).send("Lobby already full");
    }

    if(clients.size === 1){
        role = 'p2'
    }

    return res.status(200).json({ success: true, role })
});

app.post("api/game/start", (req: Request, res: Response) => {
    if(clients.size !== 2){
        return res.status(409).send("Not enough players available to start");
    }
    const players = Array.from(clients.keys());
    currentGame.players = players;
    currentGame.turnsTaken = { p1: 0, p2: 0 };
    currentGame.phase = "RUNNING";
    currentGame.currentTurn = players[0];

    res.status(200).json({ success: true });
})


server.listen(PORT_NUMBER, () => {
    console.log(`Listening on Port ${PORT_NUMBER}`)
});