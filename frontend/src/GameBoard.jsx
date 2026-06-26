import {useState, useEffect} from 'react';

function GameBoard({username, gameStateData}) {
   const {
       round,
       lobby,
       numOfPlayerAnswers,
       categories,
       playerPoints
   } = gameStateData;

   const [answers, setAnswers] = useState({});
   const [localLetter, setLocalLetter] = useState("");
   const [submitted, setSubmitted] = useState(false);

   useEffect(() => {
       if (round?.letter){
           setLocalLetter(round?.letter);
       } else {
           setLocalLetter("");
       }

       setAnswers({});
       setSubmitted(false);
    }, [round?.number, round?.letter])
   const isMyTurnToGenerateLetter = lobby && round && lobby[round.number-1]?.username === username;

    const handleSelectLetter = async () => {
        try {
            const res = await fetch(`http://localhost:8080/api/game/letter/${username}`, {
                method: 'POST',
            });

            if (res.ok) {
                setLocalLetter(await res.text());
            } else {
                alert("Error: " + await res.text());
            }
        } catch (err) {
            alert("Error: " + err);
        }
    };

    const handleChange = (e) => {
        setAnswers({
            ...answers,
            [e.target.name]: e.target.value
        });
    };

    const handleMove = async (e) => {
        e.preventDefault();
        try {
            const res = await fetch(`http://localhost:8080/api/game/move`, {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({
                    username: username,
                    answers: answers
                })
            });

            if (res.ok) {
                setSubmitted(true);
            } else {
                alert("A apărut o eroare la trimiterea răspunsurilor!");
            }
        } catch (err) {
            alert("Eroare de rețea la trimiterea mutării: " + err);
        }
    };

    if (!gameStateData || !round)
        return (<p>Loading game data ...</p>);
    return (
        <div className="game-board" style={{border: '1px solid #121212'}}>

            <div style={{backgroundColor: '#5f5f5f'}}>
                <strong>Score: </strong>
                {Object.entries(playerPoints).map(([player, points]) => (
                    <div key={player}>
                        {player}: {points} pts
                    </div>
                ))}
            </div>

            <h2>Round {round?.number}</h2>

            <div className={"letter-section"}>
                <h3>
                    Current letter: <string>{localLetter ? localLetter.toUpperCase(): "?"}</string>
                </h3>
                {!localLetter && isMyTurnToGenerateLetter && (
                    <button onClick={handleSelectLetter}>Generate letter</button>
                )}
                {!localLetter && !isMyTurnToGenerateLetter && (
                    <p>
                        Waiting for {lobby[round.number - 1]?.username} to generate the letter...
                    </p>
                )}
            </div>

            {localLetter && !submitted && (
                <form onSubmit={handleMove}>
                    {categories?.map((cat) => (
                        <div key={cat.id}>
                            <label>{cat.name}</label>
                            <input
                                name={cat.name}
                                value={answers[cat.name] || ""}
                                onChange={handleChange}
                                placeholder={`Write a word that starts with letter ${localLetter.toUpperCase()}`}
                                required
                            />

                        </div>
                    ))}
                    <button type="submit">Submit answers</button>
                </form>
            )}
            {submitted && (
                <p>Answers sent! Waiting for other players to send their answers</p>
            )}
        </div>
    );
}

export default GameBoard;