import React, { useState } from "react";
import { Link } from "react-router-dom";
import ErrorDiv from "../Communication/ErrorDiv";
import MessageDiv from "../Communication/MessageDiv";
import { Redirect } from "react-router-dom";
import * as Constants from '../../Constants';
import './SignIn.css'


const BASE_URL=(typeof process.env.REACT_APP_HASH==="undefined")?Constants.BASE_URL_LOCAL:Constants.BASE_URL;
const url = BASE_URL+"/api/auth/signin";
const requestOptions = {
  method: "POST",
  headers: {
    "Content-Type": "application/json",
  },
};

const SignIn = (props) => {

  const messagePresent = typeof props.location.state !== "undefined";
  var messageText = "";
  if (messagePresent) {
    messageText = props.location.state.message;
  }

  const [username, setUsername] = useState("");
  const [password, setPassword] = useState("");
  const [message, setMessage] = useState(messageText);
  const [shouldShowMessage, setShouldShowMessage] = useState(messagePresent);
  const [error, setError] = useState("");
  const [isError, setIsError] = useState(false);
  const [isSignInSuccess,setIsSignUpSuccess] = useState(false);

  const handleLogin = async (e) => {
    e.preventDefault();
    setIsError(false);
    setShouldShowMessage(false);
    setError("");
    var body = {
      password: password,
      username: username
    };
    var req = { ...requestOptions, body: JSON.stringify(body) };
    var code = 200;
    fetch(url, req)
      .then((resp) => {
        code = resp.status;
        return resp.json();
      })
      .then((resp) => {
        if (code === 200) {
          localStorage.setItem(Constants.IS_ADMIN,resp.admin);
          localStorage.setItem(Constants.TOKEN,resp.token);
          localStorage.setItem(Constants.IS_LOGGED_IN,true);
          setIsSignUpSuccess(true);
        } else {
          setIsError(true);
          setError(resp.message);
        }
      });
  };

  if (isSignInSuccess) {
    const location = {
      pathname: "/dashboard",
      state: {
        message: "Sign In Success",
      },
    };
    return <Redirect to={location} />;
  }

  if (localStorage.getItem(Constants.IS_LOGGED_IN)==="true") {
    const location = {
      pathname: "/dashboard",
      state: {
        message: "Sign In Success",
      },
    };
    return <Redirect to={location} />;
  }

  return (
    <>
      <article className="container">
        <form className="form" onSubmit={handleLogin}>
          <br></br>
          <h3>Sign In </h3>
          <br></br>
          <div className="form-control">
            <label htmlFor="username" className="text">
              Username
            </label>
            <input
              required
              type="text"
              id="username"
              name="username"
              value={username}
              onChange={(e) => setUsername(e.target.value)}
            />
          </div>
          <br></br>
          <div className="form-control">
            <label htmlFor="password">Password</label>
            <input
              required
              type="password"
              id="password"
              name="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>
          <div style={{ margin: "1rem", textAlign: "right" }}>
            <span style={{ color: "grey" }}>
              Don't have an account?{" "}
              <Link to="/" style={{ color: "#03A9F4" }}>
                Sign Up
              </Link>
            </span>
          </div>
          <button
            type="submit"
            style={{
              padding: "0.5rem 1rem",
              fontSize: "0.9rem",
              background: "#000",
            }}
          >
            Sign In
          </button>
          <br></br>
          <br></br>
        </form>
      </article>
      {isError && <ErrorDiv errorText={error} />}
      {shouldShowMessage && <MessageDiv messageText={message} />}
    </>
  );
};

export default SignIn;
