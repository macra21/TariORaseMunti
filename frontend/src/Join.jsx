import {useState} from "react";

function Join({onJoinSuccess}) {
    const [username, setUsername] = useState("");
    const [age, setAge] = useState("");

    const handleJoin= async (e) => {
        e.preventDefault();
        try {
            const res = await fetch('http://localhost:8080/api/game/join', {
                method: 'POST',
                headers: { 'Content-Type': 'application/json' },
                body: JSON.stringify({ username, age: parseInt(age) })
            });

            if (res.ok) {
                onJoinSuccess(username);
            } else {
                alert("Error joining game");
            }
        } catch (err) {
            alert("Error joining game " + err);
        }
    };

    return (
        <form onSubmit={handleJoin}>
            <h2>Join the game!</h2>
            <input
                placeholder="Enter username"
                value={username}
                onChange={e => setUsername(e.target.value)}
                required
            />
            <br/>
            <input
                type="number"
                placeholder="Enter age"
                value={age}
                onChange={e => setAge(e.target.value)}
                required
            />
            <button type="submit">Join</button>
        </form>
    );
}

export default Join;