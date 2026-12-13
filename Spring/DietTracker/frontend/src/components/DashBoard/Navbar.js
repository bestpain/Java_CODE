import React, { useState } from 'react';
import * as FaIcons from 'react-icons/fa';
import * as AiIcons from 'react-icons/ai';
import { Link } from 'react-router-dom';
import * as Constants from '../../Constants';
import { SidebarDataUser } from './SidebarData';
import { SidebarDataAdmin } from './SidebarData';
import { Redirect } from "react-router-dom";
import './Navbar.css';

function Navbar() {
  const admin = localStorage.getItem(Constants.IS_ADMIN);
  const SidebarData = admin === 'true' ? SidebarDataAdmin : SidebarDataUser;
  const [sidebar, setSidebar] = useState(false);
  const [isLoggedOut,setIsLoggedOut]=useState(false);

  const showSidebar = () => setSidebar(!sidebar);

  const onLogoutClick=()=>{
    setIsLoggedOut(true);
  }

  if(isLoggedOut)
  {
    localStorage.setItem(Constants.IS_ADMIN,'');
    localStorage.setItem(Constants.IS_LOGGED_IN,'');
    localStorage.setItem(Constants.TOKEN,'');
    const location = {
      pathname: "/"
    };
    return <Redirect to={location} />;
  }

  return (
    <>
      <div className="container2">
        <Link to="#" className="items">
          <FaIcons.FaBars style={{ color: '#000' }} onClick={showSidebar} />
        </Link>
        <div className="items" style={{ textTransform: 'uppercase' }}>
          Dashboard
        </div>
        <div className="items">
        <FaIcons.FaPowerOff
    onClick={onLogoutClick}
    size={15}
    />
        </div>
        
        <div onClick={onLogoutClick} className="logout" style={{ fontWeight: 'bold', fontSize: '1em' }}>
          LOGOUT
        </div>
      </div>
      <nav className={sidebar ? 'nav-menu active' : 'nav-menu'}>
        <ul className="nav-menu-items" onClick={showSidebar}>
          <li className="navbar-toggle">
            <Link to="#" className="menu-bars" style={{ color: '#000' }}>
              <AiIcons.AiOutlineClose />
            </Link>
          </li>
          {SidebarData.map((item, index) => {
            return (
              <li key={index} className={item.cName}>
                <Link to={item.path}>
                  {item.icon}
                  <span>{item.title}</span>
                </Link>
              </li>
            );
          })}
        </ul>
      </nav>
    </>
  );
}

export default Navbar;
