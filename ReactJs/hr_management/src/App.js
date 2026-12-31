import logo from './logo.svg';
import './App.css';
import UserManagerPage from './pages/UserManagerPage';
import users from './data/users.json';

function App() {

  return (
    <div className="App">
      <UserManagerPage users={users}></UserManagerPage>
    </div>
  );
}

export default App;
