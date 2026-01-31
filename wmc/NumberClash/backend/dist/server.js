"use strict";
var __createBinding = (this && this.__createBinding) || (Object.create ? (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    var desc = Object.getOwnPropertyDescriptor(m, k);
    if (!desc || ("get" in desc ? !m.__esModule : desc.writable || desc.configurable)) {
      desc = { enumerable: true, get: function() { return m[k]; } };
    }
    Object.defineProperty(o, k2, desc);
}) : (function(o, m, k, k2) {
    if (k2 === undefined) k2 = k;
    o[k2] = m[k];
}));
var __setModuleDefault = (this && this.__setModuleDefault) || (Object.create ? (function(o, v) {
    Object.defineProperty(o, "default", { enumerable: true, value: v });
}) : function(o, v) {
    o["default"] = v;
});
var __importStar = (this && this.__importStar) || (function () {
    var ownKeys = function(o) {
        ownKeys = Object.getOwnPropertyNames || function (o) {
            var ar = [];
            for (var k in o) if (Object.prototype.hasOwnProperty.call(o, k)) ar[ar.length] = k;
            return ar;
        };
        return ownKeys(o);
    };
    return function (mod) {
        if (mod && mod.__esModule) return mod;
        var result = {};
        if (mod != null) for (var k = ownKeys(mod), i = 0; i < k.length; i++) if (k[i] !== "default") __createBinding(result, mod, k[i]);
        __setModuleDefault(result, mod);
        return result;
    };
})();
var __importDefault = (this && this.__importDefault) || function (mod) {
    return (mod && mod.__esModule) ? mod : { "default": mod };
};
Object.defineProperty(exports, "__esModule", { value: true });
exports.currentGame = exports.clients = void 0;
const express_1 = __importDefault(require("express"));
const ws_1 = require("ws");
const http = __importStar(require("node:http"));
const PORT_NUMBER = 3000;
const app = (0, express_1.default)();
app.use(express_1.default.json());
const server = http.createServer(app);
const wss = new ws_1.WebSocketServer({ server, path: "/ws" });
exports.clients = new Map;
exports.currentGame = {
    currentTurn: null,
    phase: "LOBBY",
    players: [],
    turnsTaken: { p1: 0, p2: 0 },
    userNumbers: [],
    winner: null,
};
wss.on('connection', (ws) => {
    ws.send("connected");
    ws.on('message', (data) => {
        const msg = JSON.parse(data.toString());
        switch (msg.type) {
            case "REGISTER":
                break;
            case "MOVE":
                break;
        }
    });
});
app.post("/api/lobby/join", (req, res) => {
    const clientId = req.body.clientId;
    const name = req.body.name;
    let role = 'p1';
    if (exports.clients.size === 2) {
        return res.status(409).send("Lobby already full");
    }
    if (exports.clients.size === 1) {
        role = 'p2';
    }
    return res.status(200).json({ success: true, role });
});
app.post("api/game/start", (req, res) => {
    if (exports.clients.size !== 2) {
        return res.status(409).send("Not enough players available to start");
    }
    const players = Array.from(exports.clients.keys());
    exports.currentGame.players = players;
    exports.currentGame.turnsTaken = { p1: 0, p2: 0 };
    exports.currentGame.phase = "RUNNING";
    exports.currentGame.currentTurn = players[0];
    res.status(200).json({ success: true });
});
server.listen(PORT_NUMBER, () => {
    console.log(`Listening on Port ${PORT_NUMBER}`);
});
