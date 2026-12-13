import React from 'react';
import {
  render,
  cleanup,
  screen,
  waitFor,
  queryByAttribute,
  act,
  fireEvent,
  getByText,
} from '@testing-library/react';
import nock from 'nock';
import * as Constants from './src/Constants';
import 'regenerator-runtime/runtime';
import '@testing-library/jest-dom/extend-expect';
import userEvent from '@testing-library/user-event';
import FoodList from './src/components/DashBoard/pages/FoodList';
import CalorieLimit from './src/components/DashBoard/pages/CalorieLimit';
import Diet from './src/components/DashBoard/pages/Diet';

const BASE_URL =
  typeof process.env.REACT_APP_HASH === 'undefined'
    ? Constants.BASE_URL_LOCAL
    : Constants.BASE_URL;

afterEach(cleanup);

describe('global tests', () => {
  const foodItemList = [
    {
      id: 16,
      name: 'salad',
      calories: 40,
    },
    {
      id: 23,
      name: 'chips',
      calories: 150,
    },
  ];

  describe('food list tests', () => {
    test('items are displayed', async () => {
      nock(BASE_URL).get(`/api/v1/food`).reply(200, foodItemList);

      var dom;
      act(() => {
        dom = render(<FoodList />);
      });

      await waitFor(() => {
        expect(screen.getByText(/16/)).not.toBeNull();
        expect(screen.getByText(/salad/)).not.toBeNull();
        expect(screen.getByText(/40 Calories/)).not.toBeNull();
        expect(screen.getByText(/23/)).not.toBeNull();
        expect(screen.getByText(/chips/)).not.toBeNull();
        expect(screen.getByText(/150 Calories/)).not.toBeNull();
      });
    });
  });

  const limit = {
    id: 1,
    date: '2022-03-17',
    limit: 300,
  };

  describe('calorie limit tests', () => {
    test('limit for given date is found and displayed', async () => {
      nock(BASE_URL)
        .get(`/api/v1/limit`)
        .query({ date: limit.date })
        .reply(302, limit);
      nock(BASE_URL)
        .get(`/api/v1/limit`)
        .query({ date: '2022-02-14' })
        .reply(409, { message: 'Calorie limit for given date was not found' });

      var dom;
      act(() => {
        dom = render(<CalorieLimit />);
      });

      const getById = queryByAttribute.bind(null, 'id');
      const limitInput = getById(dom.container, 'limit');
      const dateInput = getById(dom.container, 'date');

      await waitFor(() => {
        expect(
          screen.getByText(/Calorie limit for given date was not found/)
        ).not.toBeNull();
      });

      act(() => {
        fireEvent.change(dateInput, { target: { value: limit.date } });
      });

      await waitFor(() => {
        expect(
          screen.getByText(/Calorie limit for given date found/)
        ).not.toBeNull();
      });

      await waitFor(() => {
        expect(limitInput.value).toBe('300');
      });
    });

    test('limit not found error message displayed', async () => {
      nock(BASE_URL)
        .get(`/api/v1/limit`)
        .query({ date: '2022-02-14' })
        .reply(409, { message: 'Calorie limit for given date was not found' });

      var dom;
      act(() => {
        dom = render(<CalorieLimit />);
      });

      await waitFor(() => {
        expect(
          screen.getByText(/Calorie limit for given date was not found/)
        ).not.toBeNull();
      });
    });
  });

  const diet = {
    calorieLimit: {
      limit: 1200,
    },
    items: [
      {
        food: {
          id: 24,
          name: 'banana',
          calories: 20,
        },
        quantity: 2,
      },
      {
        food: {
          id: 49,
          name: 'milkshake',
          calories: 130,
        },
        quantity: 1,
      },
    ],
    date: '2022-03-19',
    total: 170,
  };

  describe('Diet tests', () => {
    test('display diet details for given date', async () => {
      nock(BASE_URL)
        .get(`/api/v1/diet`)
        .query({ date: diet.date })
        .reply(302, diet);
      nock(BASE_URL)
        .get(`/api/v1/diet`)
        .query({ date: '2022-02-14' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL)
        .get(`/api/v1/diet/calculate`)
        .query({ date: '2022-02-14' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL)
        .get(`/api/v1/diet/calculate`)
        .query({ date: '2022-03-19' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL).get(`/api/v1/food`).reply(200, []);

      var dom;
      act(() => {
        dom = render(<Diet />);
      });

      await waitFor(() => {
        expect(
          screen.getByText(/Diet for given date was not found/)
        ).not.toBeNull();
      });

      const getById = queryByAttribute.bind(null, 'id');
      const dateInput = getById(dom.container, 'date');
      const limitEle = getById(dom.container, 'limit');

      act(() => {
        fireEvent.change(dateInput, { target: { value: diet.date } });
      });

      await waitFor(() => {
        expect(screen.getByText(/Diet for given date found/)).not.toBeNull();
      });

      await waitFor(() => {
        expect(screen.getByText(/24/)).not.toBeNull();
        expect(screen.getByText(/banana/)).not.toBeNull();
        expect(screen.getByText(/20 Calories/)).not.toBeNull();
        expect(screen.getByText(/2 no.s/)).not.toBeNull();

        expect(screen.getByText(/49/)).not.toBeNull();
        expect(screen.getByText(/milkshake/)).not.toBeNull();
        expect(screen.getByText(/130 Calories/)).not.toBeNull();
        expect(screen.getByText(/1 no.s/)).not.toBeNull();

        expect(limitEle.textContent).toBe(
          `Calorie limit: ${diet.calorieLimit.limit}`
        );
      });
    });

    test('display current total calories for given date', async () => {
      nock(BASE_URL)
        .get(`/api/v1/diet`)
        .query({ date: diet.date })
        .reply(302, diet);
      nock(BASE_URL)
        .get(`/api/v1/diet`)
        .query({ date: '2022-02-14' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL)
        .get(`/api/v1/diet/calculate`)
        .query({ date: '2022-02-14' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL)
        .get(`/api/v1/diet/calculate`)
        .query({ date: '2022-03-19' })
        .reply(302, { total: diet.total });
      nock(BASE_URL).get(`/api/v1/food`).reply(200, []);

      var dom;
      act(() => {
        dom = render(<Diet />);
      });

      await waitFor(() => {
        expect(
          screen.getByText(/Diet for given date was not found/)
        ).not.toBeNull();
      });

      const getById = queryByAttribute.bind(null, 'id');
      const dateInput = getById(dom.container, 'date');
      const totalEle = getById(dom.container, 'total');

      act(() => {
        fireEvent.change(dateInput, { target: { value: diet.date } });
      });

      await waitFor(() => {
        expect(screen.getByText(/Diet for given date found/)).not.toBeNull();
      });

      await waitFor(() => {
        expect(totalEle.textContent).toBe(`Current: ${diet.total}`);
      });
    });

    test('get list of food items from drop down', async () => {
      nock(BASE_URL)
        .get(`/api/v1/diet`)
        .query({ date: diet.date })
        .reply(302, diet);
      nock(BASE_URL)
        .get(`/api/v1/diet`)
        .query({ date: '2022-02-14' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL)
        .get(`/api/v1/diet/calculate`)
        .query({ date: '2022-02-14' })
        .reply(408, { message: 'Diet for given date was not found' });
      nock(BASE_URL)
        .get(`/api/v1/diet/calculate`)
        .query({ date: '2022-03-19' })
        .reply(302, { total: diet.total });
      nock(BASE_URL).get(`/api/v1/food`).reply(200, foodItemList);

      var dom;
      act(() => {
        dom = render(<Diet />);
      });

      await waitFor(() => {
        expect(
          screen.getByText(/Diet for given date was not found/)
        ).not.toBeNull();
      });

      const getById = queryByAttribute.bind(null, 'id');
      const dropdownInput = getById(dom.container, 'foodlist');

      await waitFor(() => {
        expect(dropdownInput.options.length).toBe(3);
      });
    });
  });
});
