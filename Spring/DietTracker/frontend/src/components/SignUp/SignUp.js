import React, { useState } from "react";
import { Link } from "react-router-dom";
import ErrorDiv from "../Communication/ErrorDiv";
import { Redirect } from "react-router-dom";
import * as Constants from '../../Constants'

const BASE_URL=(typeof process.env.REACT_APP_HASH==="undefined")?Constants.BASE_URL_LOCAL:Constants.BASE_URL;
const url = BASE_URL+"/api/auth/signup";
const requestOptions = {
  method: "POST",
  headers: {
    "Content-Type": "application/json"
  },
};

const SignUp = () => {
  if (localStorage.getItem(Constants.IS_LOGGED_IN)==="true") {
    const location = {
      pathname: "/dashboard",
      state: {
        message: "Sign In Success",
      },
    };
    return <Redirect to={location} />;
  }
  const [username, setUsername] = useState("");
  const [emailId, setEmailId] = useState("");
  const [password, setPassword] = useState("");
  const [confirmPassword, setConfirmPassword] = useState("");
  const [isError, setIsError] = useState(false);
  const [errorContent, setErrorContent] = useState("");
  const [isSignUpSuccess, setIsSignUpSuccess] = useState(false);

  const doSignup = async (e) => {
    e.preventDefault();
    setIsError(false);
    setErrorContent("");
    var body = {
      password: password,
      confirmPassword: confirmPassword,
      emailId: emailId,
      username: username,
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
          setIsSignUpSuccess(true);
        } else {
          setIsError(true);
          setErrorContent(resp.message);
        }
      });
  };

  if (isSignUpSuccess) {
    const location = {
      pathname: "/signin",
      state: {
        message: "Sign Up Success",
      },
    };

    return <Redirect to={location} />;
  }
  return (
    <>
      <article className="container">
        <form className="form" onSubmit={doSignup}>
          <br></br>
          <h3>Sign Up </h3>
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
            <label htmlFor="emailId">Email</label>
            <input
              required
              type="email"
              id="emailId"
              name="emailId"
              value={emailId}
              onChange={(e) => setEmailId(e.target.value)}
            />
          </div>

          <br></br>
          <div className="form-control">
            <label htmlFor="password">Password</label>
            <input
              required
              minLength="6"
              type="password"
              id="password"
              name="password"
              value={password}
              onChange={(e) => setPassword(e.target.value)}
            />
          </div>
          <br></br>
          <div className="form-control">
            <label htmlFor="confirmPassword">Confirm Password</label>
            <input
              required
              minLength="6"
              type="password"
              id="confirmPassword"
              name="confirmPassword"
              value={confirmPassword}
              onChange={(e) => setConfirmPassword(e.target.value)}
            />
          </div>
          <div style={{ margin: "1rem", textAlign: "right" }}>
            <span style={{ color: "grey" }}>
              Have an account?{" "}
              <Link to="/signin" style={{ color: "#03A9F4" }}>
                Sign In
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
            Sign Up
          </button>
          <br></br>
          <br></br>
        </form>
      </article>
      {isError && <ErrorDiv errorText={errorContent} />}
    </>
  );
};

export default SignUp;
