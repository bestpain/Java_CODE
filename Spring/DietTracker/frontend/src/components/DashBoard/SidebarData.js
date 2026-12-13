import React from 'react';
import * as FaIcons from 'react-icons/fa';
import * as IoIcons from 'react-icons/io';
import {MdRestaurantMenu} from 'react-icons/md'

export const SidebarDataAdmin = [
  {
    title: 'Day diet',
    path: '/dashboard/',
    icon: <IoIcons.IoIosCreate />,
    cName: 'nav-text',
  },
  {
    title: 'Food items',
    path: '/dashboard/food',
    icon: <FaIcons.FaVideo />,
    cName: 'nav-text',
  },
  {
    title: 'Calorie limit',
    path: '/dashboard/limit',
    icon: <FaIcons.FaVideo />,
    cName: 'nav-text',
  },
];

export const SidebarDataUser = [
  {
    title: 'Day diet',
    path: '/dashboard/',
    icon: <IoIcons.IoIosCreate />,
    cName: 'nav-text',
  },
  {
    title: 'Calorie limit',
    path: '/dashboard/limit',
    icon: <FaIcons.FaTachometerAlt/>,
    cName: 'nav-text',
  },
  {
    title: 'Food items',
    path: '/dashboard/food',
    icon: <MdRestaurantMenu/>,
    cName: 'nav-text',
  },
];
