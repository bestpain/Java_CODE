import React from 'react';
import { BrowserRouter as Router, Switch, Route } from 'react-router-dom';
import SignUp from './components/SignUp/SignUp';
import SignIn from './components/SignIn/SignIn';
import DashBoard from './components/DashBoard/Dashboard';

function App() {
  return (
    <Router basename={`/${process.env.REACT_APP_HASH}/`}>
      <Switch>
        <Route exact path="/" component={SignUp} />
        <Route exact path="/signin" component={SignIn} />
        <Route path="/dashboard" component={DashBoard} />   
        {/* removed exact from dashboard, check how the nav buttons were working */}
      </Switch>
    </Router>
  );
}

export default App;
