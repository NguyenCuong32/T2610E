import logo from './logo.svg';
import './App.css';
import MyButton from './components/MyButton';
import AvataNew from './components/AvataNew';
import data from './data/users.json';
function App() {
  return (
    <div className="App">
      <div className="avata-list">
      //   {/* <AvataNew avata={{name:'Nguyen Van A', title:'Software Engineer', location:'Ho Chi Minh City'}}></AvataNew>
      //   <AvataNew avata={{name:'Nguyen Van B', title:'Software Engineer', location:'Ha Noi City'}}></AvataNew>
      //   <AvataNew avata={{name:'Nguyen Van C', title:'Software Engineer', location:'Da Nang City'}}></AvataNew> */
          // }
          data.map((item, index) => (
            <AvataNew key={index} avata={item}></AvataNew>
          ))
        }
      </div>
      <h1>My First React App</h1>
      <h2>My Button Component</h2>
      <MyButton></MyButton>
      <MyButton></MyButton>
      <MyButton></MyButton>
    </div>
  );
}

export default App;
