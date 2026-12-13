import React from 'react';
import { useState, useEffect } from 'react';
import ErrorDiv from '../../Communication/ErrorDiv';
import MessageDiv from '../../Communication/MessageDiv';
import * as Constants from '../../../Constants';
import moment from 'moment';
import { TextField } from '@material-ui/core';
const fetch = require('node-fetch');

const CalorieLimit = () => {
  const BASE_URL =
    typeof process.env.REACT_APP_HASH === 'undefined'
      ? Constants.BASE_URL_LOCAL
      : Constants.BASE_URL;

  const token = localStorage.getItem(Constants.TOKEN);

  //Use the following request options to perform your api calls
  const requestGetOptions = {
    method: 'GET',
    headers: {
      'Content-Type': 'application/json',
      Authorization: `Bearer ${token}`,
    },
  };

  const requestPostOptions = {
    method: 'POST',
    headers: {
      'Content-Type': 'application/json',
      Authorization: `Bearer ${token}`,
    },
  };

  //Url to fetch and submit calorie limits
  const CALORIE_LIMIT_URL = BASE_URL + '/api/v1/limit';

  //These are the useStates that you must understand and use in your code. (Do not change the defaults)
  const [shouldRefresh, setShouldRefresh] = useState(0);
  const [limit, setLimit] = useState(0);
  const [date, setDate] = useState('2022-02-14');

  const [isError, setIsError] = useState(false);
  const [error, setError] = useState('');
  const [hasMessage, setHasMessage] = useState(false);
  const [message, setMessage] = useState('');

  /*
  You must fill the following useEffect to complete the tasks given below:
  1. Fetch the calorie limit for the entered date from the backend
  2. If status is found then update the state of limit field and display message 'Calorie limit for given date found'
  3. For not found status display error message 'Calorie limit for given date was not found'

  Note:- Use fetch to perform the api calls.
         Only state change is required for messages and errors 
   */
  useEffect(() => {
    
  }, []);

  //You must not change any part of the code below, but you can explore to better understand
  //the flow

  const handleSubmit = async (e) => {
    e.preventDefault();
    setIsError(false);
    setHasMessage(false);
    var body = {
      date: date,
      limit: limit,
    };
    var req = { ...requestPostOptions, body: JSON.stringify(body) };
    var code;
    fetch(CALORIE_LIMIT_URL, req)
      .then((resp) => {
        code = resp.status;
        return resp.json();
      })
      .then((resp) => {
        if (code === 200 || code === 201) {
          setShouldRefresh(1 - shouldRefresh);
          setHasMessage(true);
          setMessage('Calorie limit submitted successfully');
        } else {
          setIsError(true);
          setError(resp.message);
        }
      });
  };

  return (
    <>
      <article className="dashboard_container">
        <div className="dashboard-form">
          <h4 style={{ textAlign: 'left', textTransform: 'uppercase' }}>
            Calorie limit
          </h4>
          <form className="dashboard-form" onSubmit={handleSubmit}>
            <br />
            <div className="dashboard-grid">
              <div className="form-control">
                <label
                  style={{ textAlign: 'left', marginLeft: '0.5rem' }}
                  className="text"
                >
                  Date
                </label>
                <TextField
                  id="date"
                  type="date"
                  value={date}
                  onChange={(e) => {
                    setDate(e.target.value);
                  }}
                  InputLabelProps={{
                    shrink: true,
                  }}
                />
              </div>
              <div className="form-control">
                <label
                  style={{ textAlign: 'left', marginLeft: '0.5rem' }}
                  htmlFor="limit"
                  className="text"
                >
                  Calorie limit
                </label>
                <input
                  required
                  type="number"
                  id="limit"
                  name="limit"
                  value={limit}
                  onChange={(e) => setLimit(e.target.value)}
                />
              </div>
            </div>
            <br />
            <div className="grid-item">
              <button
                id="submit"
                style={{
                  marginTop: '10px',
                  padding: '0.5rem 1rem',
                  fontSize: '0.9rem',
                  textTransform: 'uppercase',
                  background: '#0175FA',
                }}
                type="submit"
              >
                Submit
              </button>
            </div>
          </form>
          {isError && <ErrorDiv errorText={error} />}
          {hasMessage && <MessageDiv messageText={message} />}
        </div>
      </article>
    </>
  );
};

export default CalorieLimit;
