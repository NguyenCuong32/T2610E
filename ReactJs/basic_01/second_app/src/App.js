import logo from './logo.svg';
import './App.css';
import MyButton from './components/MyButton';
import Product from './components/Product';

function App() {
  return (
    <div className="App">
      <h1>My First React App</h1>
      <MyButton></MyButton>
      <MyButton></MyButton>
      <MyButton></MyButton>
      <MyButton></MyButton>

      <p>Product List</p>
      <div className="product-list">
        <Product></Product>
        <Product></Product>
        <Product></Product>
      </div>

    </div>
  );
}

export default App;
