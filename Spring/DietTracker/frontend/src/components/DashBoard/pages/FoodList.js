import React from 'react';
import { useState, useEffect } from 'react';
import ErrorDiv from '../../Communication/ErrorDiv';
import MessageDiv from '../../Communication/MessageDiv';
import * as Constants from '../../../Constants';
import Food from './Food';
const fetch = require('node-fetch');

const FoodList = () => {
  const BASE_URL =
    typeof process.env.REACT_APP_HASH === 'undefined'
      ? Constants.BASE_URL_LOCAL
      : Constants.BASE_URL;

  const token = localStorage.getItem(Constants.TOKEN);

  //Use the following request options to perform api calls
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

  //Url to access and submit food items
  const FOOD_URL = BASE_URL + '/api/v1/food';

  //These are the useStates that you must understand and use in your code.
  const [shouldRefresh, setShouldRefresh] = useState(0);
  const [foodItemList, setFoodItemList] = useState([]);
  const [foodName, setFoodName] = useState('');
  const [calories, setCalories] = useState(0);

  const [isError, setIsError] = useState(false);
  const [error, setError] = useState('');
  const [hasMessage, setHasMessage] = useState(false);
  const [message, setMessage] = useState('');

  /*
  You must fill the following useEffect to complete one task:
  1. Fetch the list of food items and populate the foodItemList

  Note:- Use fetch to perform the api calls.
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
      name: foodName,
      calories: calories,
    };
    var req = { ...requestPostOptions, body: JSON.stringify(body) };
    var code = 200;
    fetch(FOOD_URL, req)
      .then((resp) => {
        code = resp.status;
        return resp.json();
      })
      .then((resp) => {
        if (code === 200) {
          setShouldRefresh(1 - shouldRefresh);
          setHasMessage(true);
          setMessage('Food item submitted successfully');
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
            Food items
          </h4>
          <div
            style={{
              display: 'grid',
              background: '#90a4ae',
            }}
          >
            {foodItemList.map((foodItem) => {
              return (
                <Food key={foodItem.id} {...foodItem} columns="1fr 5fr 3fr" />
              );
            })}
          </div>
          {foodItemList.length === 0 ? (
            <MessageDiv messageText="There are no items in list" />
          ) : null}
          <h4 style={{ textAlign: 'left', textTransform: 'uppercase' }}>
            Add new food item
          </h4>
          <form className="dashboard-form" onSubmit={handleSubmit}>
            <br></br>
            <div className="dashboard-grid">
              <div className="form-control">
                <label
                  style={{ textAlign: 'left', marginLeft: '0.5rem' }}
                  htmlFor="name"
                  className="text"
                >
                  Name
                </label>
                <input
                  required
                  type="text"
                  id="name"
                  name="name"
                  value={foodName}
                  onChange={(e) => setFoodName(e.target.value)}
                />
              </div>
              <div className="form-control">
                <label
                  style={{ textAlign: 'left', marginLeft: '0.5rem' }}
                  htmlFor="name"
                  className="text"
                >
                  Calories
                </label>
                <input
                  required
                  type="number"
                  id="calories"
                  name="calories"
                  value={calories}
                  onChange={(e) => setCalories(e.target.value)}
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

export default FoodList;
