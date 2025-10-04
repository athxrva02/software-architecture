import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import RegisterForm from "./RegisterForm.jsx";
import Home from "./Home.jsx";
import Login from "./Login.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';
import Search from "./pages/Search";
import 'bootstrap-icons/font/bootstrap-icons.css';


// Private Route wrapper
function PrivateRoute({ children }) {
    const isAuthenticated = sessionStorage.getItem("token");
    return isAuthenticated ? children : <Navigate to="/" />;
  }

function App() {
    return (
        <Router>
      <Routes>
        <Route path="/" element={<Home />} />
        <Route
          path="/login"
          element={
              <Login/>
          }
        />
        <Route
          path="/user-register"
          element={
            <PrivateRoute >
            <RegisterForm />
            </PrivateRoute>
          }
        />
        <Route path="/search" element={<Search/>} />
        <Route path="*" element={<Navigate to="/" />} />
      </Routes>
    </Router>
        
    );
}

export default App;
