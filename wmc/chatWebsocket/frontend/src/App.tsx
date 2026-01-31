import { useState } from 'react'
import reactLogo from './assets/react.svg'
import viteLogo from '/vite.svg'
import './App.css'
import {Button} from "@mui/material";
import {connectToWebSocket} from "./ws.client.service.ts";

function App() {
  const [connected, setConnected] = useState(false);

  return (
    <div>
        <Button onClick={connectToWebSocket}>Start Chat</Button>
    </div>
  )
}

export default App
