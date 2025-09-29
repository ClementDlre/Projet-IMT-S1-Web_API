import './App.css'
import React from "react";
import { Link } from 'react-router-dom';

function App() {
    return (
            <div
                style={{
                    minHeight: "100vh",
                    maxHeight: "100vh",
                    width: "100vw",
                    display: "flex",
                    justifyContent: "center",
                    alignItems: "center",
                }}
            >
                <Link to="/login">
                    <div
                        className="w-40 h-16 bg-no-repeat bg-cover cursor-pointer"
                        style={{
                            backgroundImage:
                                "url('https://t4.ftcdn.net/jpg/05/34/41/39/360_F_534413913_QF8E2ELN3S9c8L16w1roKxhi87bQA89O.png')",
                        }}
                    />
                </Link>
            </div>
    );
}

export default App;
