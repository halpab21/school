import type {ClientMsg, ServerMsg, ChatMessage} from "./model/interfaces.js";

let ws: WebSocket | null = null;
let messageQueue: string[] = [];

export const chats: ChatMessage[] = [];

export const connectToWebSocket = () => {
    if(ws != null)
        return console.error("CLIENT: WS already connected");

    ws = new WebSocket("ws://localhost:3000/ws");

    ws.onopen = () => {
        for (const msg of messageQueue) {
            ws!.send(msg);
        }
        messageQueue = [];
    };

    ws.onmessage = (e) => {
        const serverMsg:ServerMsg = JSON.parse(e.data.toString());

        switch (serverMsg.type) {
            case "REGISTERED": {
                if(serverMsg.msg){
                    console.log(serverMsg.msg);
                    return;
                }
                return;
            }
            case "CHAT": {
                if(serverMsg.chat){
                    chats.push(serverMsg.chat);
                }
                break;
            }
        }
    };
};

export const disconnectWebSocket = () => {
    if (ws) {
        ws.close();
        ws = null;
    }
}

export const registerWs = (clientId: string) => {
    if (!ws)
        return console.error("CLIENT: No WS connection established yet");

    const registerMsg: ClientMsg = {
        type: "REGISTER",
        msg: clientId,
    };

    safeSend(registerMsg);
};

export const pingWs = (clientId: string) => {
    if (!ws)
        return console.error("CLIENT: No WS connection established yet");

    safeSend({ type: "PING", msg: clientId });
};

export const safeSend = (data: any) => {
    const json = JSON.stringify(data);
    if (ws?.readyState === WebSocket.OPEN) {
        ws.send(json);
    } else {
        messageQueue.push(json);
    }
};
