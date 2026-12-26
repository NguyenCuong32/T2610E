import logo from './logo.svg';
import './App.css';
import MyButton from './components/MyButton';
import Avata from './components/Avata';
function App() {
  return (
    <div className="App">
      <div className="avata-list">
        <Avata></Avata>
        <Avata></Avata>
        <Avata></Avata>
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
