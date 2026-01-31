export type GamePhase = "LOBBY"|"RUNNING"|"FINISHED";

export type GameWinner = "p1"|"p2"|"DRAW";

export type ClientMsgType = "REGISTER"|"MOVE";
export type ServerMsgType = "LOBBY_UPDATE"|"STATE_UPDATE"|"ERROR";