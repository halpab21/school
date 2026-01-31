import type {ClientMsgType, ServerMsgType} from "./types";

export interface ClientMsg {
    type: ClientMsgType,
    name?: string,
    msg: string,
}

export interface ServerMsg {
    type: ServerMsgType,
    chat?: ChatMessage,
    msg?: string,
}

export interface ChatMessage{
    name: string,
    message: string,
    timestamp: number
}