import type { IWSClientMsg } from "./model/interfaces.js";

let ws: WebSocket | null = null;
let messageQueue: any[] = [];

export const connectToWebSocket = () => {
    if(ws != null)
        return appendError("CLIENT: WS already connected");

    ws = new WebSocket("ws://localhost:3000/ws");

    ws.onopen = () => {
        for (const msg of messageQueue) {
            ws!.send(msg);
        }
        messageQueue = [];
    };

    ws.onmessage = (e) => {
        const serverMsg = JSON.parse(e.data.toString());

        switch (serverMsg.type) {
            case "REGISTERED": {
                return appendConsole(serverMsg.msg);
            }

            case "VERIFICATION": {
                return appendConsole(serverMsg.msg);
            }

            case "PONG": {
                return appendConsole(serverMsg.msg);
            }

            case "ERROR": {
                return appendError(serverMsg.msg);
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
        return appendError("CLIENT: No WS connection established yet");

    const registerMsg: IWSClientMsg = {
        type: "REGISTER",
        msg: clientId,
    };

    safeSend(registerMsg);
};

export const pingWs = (clientId: string) => {
    if (!ws)
        return appendError("CLIENT: No WS connection established yet");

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

export const appendError = (msg:string) =>{
    const errorTypo = document.getElementById("errorTypo");
    const errorEnd = document.getElementById("errorEnd");

    if (errorTypo) errorTypo.innerText += msg + "\n\n";
    if (errorEnd) errorEnd.scrollIntoView({ behavior: "smooth" });
}
export const appendConsole = (msg:string) =>{
    const consoleTypo = document.getElementById("consoleTypo");
    const consoleEnd = document.getElementById("consoleEnd");

    if (consoleTypo) consoleTypo.innerText += msg + "\n\n";
    if (consoleEnd) consoleEnd.scrollIntoView({ behavior: "smooth" });
}
