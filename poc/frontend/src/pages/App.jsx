import { BrowserRouter as Router, Routes, Route, Navigate } from "react-router-dom";
import RegisterForm from "./RegisterForm.jsx";
import Home from "./Home.jsx";
import Login from "./Login.jsx";
import Booking from "./Booking.jsx"
import ProviderFrom from "./ProviderForm.jsx"
import 'bootstrap/dist/css/bootstrap.min.css';
import Search from "./Search";
import 'bootstrap-icons/font/bootstrap-icons.css';
import Payment from "./Payment.jsx";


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
           
            <RegisterForm />
            
          }
        />
        <Route path="/search" element={<Search/>} />
        <Route path="/provider-registration" element={<ProviderFrom/>} />
        <Route path="/booking" element={<Booking/>} />
        <Route path="/payment" element={<Payment/>}/>
        <Route path="*" element={<Navigate to="/" />} />
      </Routes>
    </Router>
        
    );
}

export default App;
