import React from 'react';
import './Dashboard.css';
import Navbar from './Navbar';
import { BrowserRouter as Router, Switch, Route } from 'react-router-dom';
import App from '../../App';
import FoodList from './pages/FoodList';
import CalorieLimit from './pages/CalorieLimit';
import Diet from './pages/Diet';

function Dashboard() {
  return (
    <>
      <Router basename={`/${process.env.REACT_APP_HASH}/`}>
        <Navbar />
        <Switch>
          <Route exact path="/dashboard" exact component={Diet} />
          <Route exact path="/dashboard/food" exact component={FoodList} />
          <Route exact path="/dashboard/limit" exact component={CalorieLimit} />
        </Switch>

        <Route exact path="/" component={App} />
      </Router>
    </>
  );
}

export default Dashboard;
