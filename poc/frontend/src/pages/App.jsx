import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import RegisterForm from "./RegisterForm.jsx";
import Home from "./Home.jsx";
import Login from "./Login.jsx";
import 'bootstrap/dist/css/bootstrap.min.css';

// Private Route wrapper
function PrivateRoute({ children }) {
    const isAuthenticated = sessionStorage.getItem("authenticated");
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
                <div style={{ maxWidth: "500px", margin: "2rem auto", fontFamily: "Arial, sans-serif" }}>
            <h1>User Registration</h1>
            <RegisterForm />
        </div>

            </PrivateRoute>
          }
        />
        <Route path="*" element={<Navigate to="/" />} />
      </Routes>
    </Router>
        
    );
}

export default App;
