import React from 'react';
import { useState, useEffect } from 'react';
import ErrorDiv from '../../Communication/ErrorDiv';
import MessageDiv from '../../Communication/MessageDiv';
import * as Constants from '../../../Constants';
import moment from 'moment';
import { TextField } from '@material-ui/core';
import Food from './Food';
const fetch = require('node-fetch');

const Diet = () => {
  const BASE_URL =
    typeof process.env.REACT_APP_HASH === 'undefined'
      ? Constants.BASE_URL_LOCAL
      : Constants.BASE_URL;

  const token = localStorage.getItem(Constants.TOKEN);

  //Use the following request option to perform your api call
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

  //The urls to fetch dietList of accepted and pending meetings
  const DIET_URL = BASE_URL + '/api/v1/diet';
  const FOOD_URL = BASE_URL + '/api/v1/food';
  const CALCULATE_URL = BASE_URL + '/api/v1/diet/calculate';

  //These are the useStates that you must understand and use in your code. (Do not change the defaults)
  const [shouldRefresh, setShouldRefresh] = useState(0);
  const [dietList, setDietList] = useState([]);
  const [date, setDate] = useState('2022-02-14');
  const [limit, setLimit] = useState(0);
  const [total, setTotal] = useState(0);

  const [foodList, setFoodList] = useState([]);
  const [selected, setSelected] = useState(-1);
  const [quantity, setQuantity] = useState(1);

  const [isError, setIsError] = useState(false);
  const [hasMessage, setHasMessage] = useState(false);
  const [error, setError] = useState('');
  const [message, setMessage] = useState('');

  /*
  You must fill the following useEffect to complete the tasks given below:
  1. Fetch the diet for given date from the backend
  2. If status is found then update the state of dietList and limit fields and display message 'Diet for given date found'
  3. For not found status display error message 'Diet for given date was not found'

  Note:- Use fetch to perform the api calls.
         Only state change is required for messages and errors 
   */
  useEffect(() => {
    
  }, []);

  /*
You must fill the following useEffect to complete one task:
1. Get the current total Calories for the given date from the backend=
2. If status is found then update the state of the total field
  
  Note:-Use fetch to perform the api calls.
*/

  useEffect(() => {
    
  }, []);

  /*
You must fill the following useEffect to complete one task:
1. Get the list of food items from the api to populate the dropdown input for 'Add new item'

Note:- use fetch to perform the api calls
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
      items: dietList,
    };
    var req = { ...requestPostOptions, body: JSON.stringify(body) };
    var code;
    fetch(DIET_URL, req)
      .then((resp) => {
        code = resp.status;
        return resp.json();
      })
      .then((resp) => {
        if (code === 201 || code === 302) {
          setShouldRefresh(1 - shouldRefresh);
          setHasMessage(true);
          setMessage('Diet submitted successfully');
        } else {
          setIsError(true);
          setError(resp.message);
        }
      });
  };

  const addItem = () => {
    const food = foodList.filter((f) => f.id == selected);
    if (food.length === 0) {
      setError('Incorrect option selected');
    } else {
      setDietList([...dietList, { food: food[0], quantity: quantity }]);
      setError('Unsaved changes in list');
    }
    setIsError(true);
  };

  return (
    <>
      <article className="dashboard_container">
        <div className="dashboard-form">
          <br />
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
          <br />
          <h4 style={{ textAlign: 'left', textTransform: 'uppercase' }}>
            Food items consumed
          </h4>
          <div
            style={{
              display: 'grid',
              background: '#90a4ae',
            }}
          >
            {dietList.map((foodItem) => {
              return (
                <Food
                  key={foodItem.id}
                  {...foodItem.food}
                  quantity={foodItem.quantity}
                  columns="1fr 4fr 3fr 1fr"
                />
              );
            })}
          </div>
          {dietList.length === 0 ? (
            <MessageDiv messageText="There are no items in dietList" />
          ) : null}
          <br />
          <div className="dashboard-grid">
            <div
              style={{
                display: 'grid',
                gridTemplateColumns: '1fr 1fr',
                fontWeight: 'bold',
              }}
            >
              <div id="limit">Calorie limit: {limit}</div>
              <div id="total">Current: {total}</div>
            </div>
          </div>
          <form className="dashboard-form" onSubmit={handleSubmit}>
            <br />
            <div className="dashboard-grid">
              <div style={{ display: 'grid', gridTemplateColumns: '1fr 1fr' }}>
                {foodList.length !== 0 && (
                  <select
                    id="foodlist"
                    className="dashboard-dropdown"
                    value={selected}
                    onChange={(e) => {
                      setSelected(e.target.value);
                    }}
                  >
                    <option key={-1} value={-1}>
                      Select food item
                    </option>
                    {foodList.map((opt) => (
                      <option key={opt.id} value={opt.id}>
                        {opt.name + ' (' + opt.calories + ' Cals)'}
                      </option>
                    ))}
                  </select>
                )}
                <div className="form-control">
                  <label
                    style={{ textAlign: 'left', marginLeft: '0.5rem' }}
                    htmlFor="limit"
                    className="text"
                  >
                    Quantity
                  </label>
                  <input
                    required
                    type="number"
                    id="quantity"
                    name="quantity"
                    value={quantity}
                    onChange={(e) => setQuantity(e.target.value)}
                    min={1}
                  />
                </div>
              </div>
              <br />
            </div>

            <br />
            <div className="grid-item">
              <button
                id="add"
                type="button"
                style={{
                  marginTop: '10px',
                  padding: '0.5rem 1rem',
                  fontSize: '0.9rem',
                  textTransform: 'uppercase',
                  background: '#6c7d8c',
                  marginRight: '2rem',
                }}
                onClick={addItem}
              >
                Add item
              </button>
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

export default Diet;
