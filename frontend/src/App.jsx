import {useEffect, useState} from "react";
import {Client} from "@stomp/stompjs";

import Join from "./Join";
import GameBoard from "./GameBoard";

function App() {
  const [username, setUsername] = useState("");
  const [age, setAge] = useState(null);
  const [connected, setConnected] = useState(false);
  const [gameState, setGameState] = useState(null);
  const [letter, setLetter] = useState("");

  const [endStats, setEndStats] = useState(null);


  //Rest 1
  const [games, setGames] = useState(null);
  const [selectedGamePlayers, setSelectedGamePlayers] = useState(null);

  //Rest 2
  const [categoriesList, setCategoriesList] = useState(null);
  const [catId, setCatId] = useState("");
  const [newAnswer, setNewAnswer] = useState("");
  const [newPoints, setNewPoints] = useState("");

  useEffect(() => {
    if (!connected) return;

    const client = new Client({
      brokerURL: "ws://localhost:8080/ws",
      onConnect: () => {
        console.log("Connected to WebSocket broker");

        client.subscribe("/topic/game", (message) => {
          const state = JSON.parse(message.body);
          console.log("Received game state update:", state);
          setGameState(state);
        });

        client.subscribe("/topic/game-end", (message) => {
          const stats = JSON.parse(message.body);
          console.log("Received end game stats:", stats);
          setEndStats(stats);
        });

        fetch("http://localhost:8080/api/game/state", {
          method: "POST",
        })
          .then((res) => {
            if (res.ok) return res.json();
            throw new Error("Failed to fetch initial state");
          })
          .then((data) => {
            console.log("Initial state fetched:", data);
            setGameState(data);
          })
          .catch((err) => console.error("Error fetching state:", err));
      },
      onStompError: (frame) => {
        console.error("Broker reported error: " + frame.headers["message"]);
        console.error("Details: " + frame.body);
      },
      onDisconnect: () => {
        console.log("Disconnected from WebSocket");
      }
    });

    client.activate();

    return () => {
      client.deactivate();
    };
  }, [connected]);

  const handleJoinSuccess = (loggedInUser) => {
    setUsername(loggedInUser);
    setConnected(true);
  }

  const handleGetGames = async () => {
    try {
      const res = await fetch("http://localhost:8080/api/game/games", { method: "POST" });
      if (res.ok) {
        setGames(await res.json());
        setSelectedGamePlayers(null);
      }
    } catch (err) {
      alert("Network error: " + err);
    }
  };

  const handleGetRest1 = async (gameId) => {
    try {
      const res = await fetch(`http://localhost:8080/api/game/rest1?gameId=${gameId}`, { method: "POST" });
      if (res.ok) {
        setSelectedGamePlayers(await res.json());
      }
    } catch (err) {
      alert("Network error: " + err);
    }
  };

  const handleGetCategories = async () => {
    try {
      const res = await fetch("http://localhost:8080/api/game/categories", { method: "POST" });
      if (res.ok) {
        const data = await res.json();
        setCategoriesList(data);
        if (data.length > 0) setCatId(data[0].id); // Select first by default
      }
    } catch (err) {
      alert("Network error: " + err);
    }
  };

  const handleRest2 = async () => {
    try {
      const res = await fetch(`http://localhost:8080/api/game/answer?categoryId=${catId}&answer=${newAnswer}&points=${newPoints}`, {
        method: "POST"
      });
      if (res.ok) {
        alert(await res.text())
        setNewAnswer("");
        setNewPoints("");
      } else {
        alert("Error adding answer");
      }
    } catch (err) {
      alert("Network error: " + err);
    }
  };

  return(
      <div>
        <h1>Category word guesser</h1>
        {!connected && (
            <Join onJoinSuccess={handleJoinSuccess}/>

        )}
        {connected && (
            <div>
              {gameState !== null && (gameState.gameState === "idle" || gameState.gameState === "waiting") && (
                  <div>
                      <p>
                        Hello, {username}! Waiting for players... {gameState.lobby.length} / {gameState.maxPlayers}
                      </p>
                      {endStats && (
                          <div style={{border: "1px solid green", padding: "10px", marginTop: "10px"}}>
                              <h3>Game Over!</h3>
                              <p>Winner(s): {endStats.winners.join(", ")} with {endStats.maxScore} points!</p>
                              <h4>Won Rounds:</h4>
                              {Object.entries(endStats.playerWonRounds).map(([player, rounds]) => (
                                  <div key={player}>
                                      {player}: Round {rounds.join(", ")}
                                  </div>
                              ))}
                              <button 
                                  onClick={() => {
                                      setConnected(false);
                                      setEndStats(null);
                                      setGameState(null);
                                  }} 
                                  style={{marginTop: "15px", padding: "8px 16px", cursor: "pointer"}}
                              >Play Again</button>
                          </div>
                      )}
                  </div>
              )}

              {gameState !== null && gameState.gameState === "playing" && (
                  <GameBoard username={username} gameStateData={gameState} />
              )}

            </div>
        )}
        <div>
          <button onClick={handleGetGames}>Get All Games</button>

          {games && (
              <div>
                <h3>Select a game:</h3>
                {games.map(g => (
                    <button key={g.id} onClick={() => handleGetRest1(g.id)}>
                      Game #{g.id}
                    </button>
                ))}
              </div>
          )}

          {selectedGamePlayers && (
              <div>
                <h4>Expert Players:</h4>
                {selectedGamePlayers.length > 0 ? (
                    <ul>
                      {selectedGamePlayers.map(p => (
                          <li key={p.username}>{p.username}</li>
                      ))}
                    </ul>
                ) : (
                    <p>No players meet the condition.</p>
                )}
              </div>
          )}
        </div>
        <div>
          <br />
          <button onClick={handleGetCategories}>Load Categories To Add Answer</button>

          {categoriesList && (
              <div>
                <h3>Add a New Answer:</h3>

                <select value={catId} onChange={(e) => setCatId(e.target.value)}>
                  {categoriesList.map(c => (
                      <option key={c.id} value={c.id}>{c.name}</option>
                  ))}
                </select>

                <input
                    placeholder="Answer"
                    value={newAnswer}
                    onChange={(e) => setNewAnswer(e.target.value)}
                />

                <input
                    type="number"
                    placeholder="Points"
                    value={newPoints}
                    onChange={(e) => setNewPoints(e.target.value)}
                />

                <button onClick={handleRest2}>Save Answer</button>
              </div>
          )}
        </div>
      </div>
  );
}

export default App;