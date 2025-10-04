import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import RegisterForm from "./RegisterForm.jsx";
import Home from "./Home.jsx";
import Login from "./Login.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';

// Private Route wrapper
function PrivateRoute({ children }) {
    const isAuthenticated = sessionStorage.getItem("token");
    return isAuthenticated ? children : <Navigate to="/" />;
  }

function App() {
    return (
        <Router>
      <Routes>
        <Route path="/" element={<Login />} />
        <Route
          path="/home"
          element={
            <PrivateRoute>
              <Home/>
            </PrivateRoute>
          }
        />
        <Route
          path="/user"
          element={
            <PrivateRoute >
            <RegisterForm />
            </PrivateRoute>
          }
        />
        <Route path="*" element={<Navigate to="/" />} />
      </Routes>
    </Router>
        
    );
}

export default App;
