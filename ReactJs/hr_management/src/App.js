import logo from './logo.svg';
import './App.css';
import UserManagerPage from './pages/UserManagerPage';
import users from './data/users.json';
import Header from './components/Header';
import Footer from './components/Footer';

function App() {

  return (
    <div className="App">
      <Header />
      <UserManagerPage users={users}></UserManagerPage>
      
      <Footer />
    </div>
  );
}

export default App;
