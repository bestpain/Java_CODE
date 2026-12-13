import React from 'react';
import moment from 'moment';

const Food = (props) => {
  return (
    <>
      <div
        style={{
          display: 'grid',
          gridTemplateColumns: props.columns,
          background: '#90a4ae',
        }}
      >
        <div
          className="grid-item"
          style={{ background: 'white', margin: '1px' }}
        >
          {props.id}
        </div>
        <div
          className="grid-item"
          style={{ background: 'white', margin: '1px' }}
        >
          {props.name}
        </div>
        <div
          className="grid-item"
          style={{ background: 'white', margin: '1px' }}
        >
          {props.calories + ' Calories'}
        </div>
        {props.quantity !== undefined ? (
          <div
            className="grid-item"
            style={{ background: 'white', margin: '1px' }}
          >
            {props.quantity + ' no.s'}
          </div>
        ) : null}
      </div>
    </>
  );
};

export default Food;
