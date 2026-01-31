import {useState} from "react";
import Button from "@mui/material/Button";
import TextField from "@mui/material/TextField";
import Card from "@mui/material/Card";
import CardContent from "@mui/material/CardContent";
import CardHeader from "@mui/material/CardHeader";
import Typography from "@mui/material/Typography";
import {connectToWebSocket, registerWs, pingWs, disconnectWebSocket} from "./ws.client.service";
import {Grid} from "@mui/material";

function App() {
    const [clientId, setClientId] = useState("");
    const [isConnected, setIsConnected] = useState(false);

    return (
        <div
            style={{
                display: "flex",
                flexDirection: "column",
                width: "100vw",
                height: "100vh",
                justifyContent: "center",
                alignItems: "center",
                gap: "1vw",
                padding: "2vw",
                boxSizing: "border-box",
                background: "radial-gradient(circle at top left, #ffffff, #aaaaaa 30%)",
            }}
        >

            <div style={{ background: "f4f4f4", borderRadius: 20, paddingRight: 30, display: "flex", flexDirection: "row", gap: 32, alignItems: "center"}}>
                <img src="/img.png" alt="Game Logo" width={92} height={92}/>
                <Typography variant="h3" fontWeight="bold" color="black" >Number clash!</Typography>
            </div>

            <Card
                sx={{
                    width: "50%",
                    height: "50%",
                    p: 3,
                    bgcolor: "#f4f4f4",
                    color: "black",
                    borderRadius: 2,
                }}
            >
                <CardContent
                    sx={{display: "flex", flexDirection: "column", gap: 2}}
                >
                    <Grid container spacing={2} alignItems="center">
                        <Grid size={4}>
                            <Button variant="contained" color="primary" fullWidth onClick={() => {
                                connectToWebSocket()
                                setIsConnected(true);
                            }} disabled={isConnected}
                            >
                                Connect
                            </Button>
                        </Grid>

                        <Grid size={4}>
                            <TextField
                                label="Client ID"
                                value={clientId}
                                onChange={(e) => setClientId(e.target.value)}
                                variant="outlined"
                                color="primary"
                                fullWidth
                                slotProps={{
                                    input: {sx: {color: "black"}},
                                    inputLabel: {sx: {color: "black"}},
                                }}
                            />
                        </Grid>

                        <Grid size={4}>
                            <Button variant="contained" color="primary" fullWidth onClick={() => {
                                disconnectWebSocket()
                                setIsConnected(false);
                            }} disabled={!isConnected}
                            >
                                Disconnect
                            </Button>
                        </Grid>

                    </Grid>

                    <Grid container spacing={2}>
                        <Grid size={6}>
                            <Button variant="contained" color="primary"
                                    fullWidth onClick={() => registerWs(clientId)}>
                                Register
                            </Button>
                        </Grid>

                        <Grid size={6}>
                            <Button variant="contained" color="primary"
                                    fullWidth onClick={() => pingWs(clientId)}>
                                Ping
                            </Button>
                        </Grid>

                    </Grid>

                </CardContent>
            </Card>

            <Card
                sx={{
                    width: "70%",
                    height: "100%",
                    p: 0,
                    bgcolor: "#f4f4f4",
                    color: "black",
                    borderRadius: 2,
                    display: "flex",
                    flexDirection: "column",
                }}
            >
                <CardHeader
                    title="Messages"
                    sx={{ color: "black", textAlign: "center" }}
                />

                <CardContent
                    id="consoleContainer"
                    sx={{
                        flexGrow: 1,
                        display: "flex",
                        flexDirection: "column",
                        gap: 2,
                        overflowY: "auto",
                        p: 3,
                    }}
                >
                    <Typography
                        id="consoleTypo"
                        variant="body2"
                        color="black"
                        sx={{ whiteSpace: "pre-wrap", fontFamily: '"JetBrains Mono", monospace' }}
                    />
                    <div id="consoleEnd"></div>
                </CardContent>
            </Card>

            <Card
                sx={{
                    width: "90%",
                    height: "100%",
                    p: 0,
                    bgcolor: "#f4f4f4",
                    color: "black",
                    borderRadius: 2,
                    display: "flex",
                    flexDirection: "column",
                }}
            >
                <CardHeader
                    title="Errors"
                    sx={{ color: "black", textAlign: "center" }}
                />

                <CardContent
                    id="errorContainer"
                    sx={{
                        flexGrow: 1,
                        display: "flex",
                        flexDirection: "column",
                        gap: 2,
                        overflowY: "auto",
                        p: 3,
                    }}
                >
                    <Typography
                        id="errorTypo"
                        variant="body2"
                        color="black"
                        sx={{ whiteSpace: "pre-wrap", fontFamily: '"JetBrains Mono", monospace' }}
                    />
                    <div id="errorEnd"></div>
                </CardContent>
            </Card>

        </div>
    );
}

export default App;
