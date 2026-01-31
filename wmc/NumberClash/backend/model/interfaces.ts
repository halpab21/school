import {ClientMsgType, GamePhase, GameWinner, ServerMsgType} from "./types";

export interface Player {
    name: string;
}

export interface GameState {
    phase: GamePhase,
    players: Player[],
    userNumbers?: number[],
    turnsTaken: {p1: number, p2: number}
    currentTurn: Player|null,
    winner: GameWinner|null
}

export interface ClientMessage {
    type: ClientMsgType,
    payload: {
        clientId?: string
        name?: string
        number?: number
    }
}

export interface ServerMessage {
    type: ServerMsgType,
    msg: string,
    gameState?: GameState
}