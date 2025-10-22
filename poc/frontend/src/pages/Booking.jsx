import React, { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import {
  Container,
  Navbar, Nav,
} from "react-bootstrap"
export default function Booking() {
  const { state } = useLocation();
  const navigate = useNavigate();
  const provider = state?.provider;
  const [date, setDate] = useState("");
  const [time, setTime] = useState("");

  if (!provider) {
    return <p>No provider data chosen.</p>;
  }

  const handlePayNow = () => {
     const token = sessionStorage.getItem("token");
     const isAuthenticated = sessionStorage.getItem("authenticated");

  if (!token || isAuthenticated !== "true") {
    navigate("/login");
    return;
  }
    const booking = {date,time};
    navigate("/payment",{state:{provider,booking}});
  };

  return (
    <>
    <Navbar bg="dark" variant="dark" expand="lg" className="mb-4 shadow-sm">
        <Container>
          <Navbar.Brand href="/">HomeServices</Navbar.Brand>
          <Navbar.Toggle aria-controls="main-navbar-nav" />
          <Navbar.Collapse id="main-navbar-nav">
            <Nav className="me-auto">
              <Nav.Link href="/search">Find Services</Nav.Link>
              <Nav.Link href="/provider-registration">Work For Us</Nav.Link>
              <Nav.Link href="/about-us">About Us</Nav.Link>
            </Nav>
          </Navbar.Collapse>
        </Container>
      </Navbar>
     <div
      style={{
        display: "flex",
        justifyContent: "center",
        alignItems: "center",
        height: "100vh",
        backgroundColor: "#f0f0f0",
      }}
    >
      <div
        style={{
          backgroundColor: "white",
          padding: "20px",
          borderRadius: "8px",
          border: "1px solid #ccc",
          width: "100%",
          maxWidth: "400px",
          boxShadow: "0 2px 10px rgba(0, 0, 0, 0.1)",
        }}
      >
        <h2>Booking for {provider.name}</h2>
        <p>
          <strong>Service:</strong> {provider.serviceType} <br />
          <strong>City:</strong> {provider.city} <br />
          <strong>Price:</strong> ${provider.price.toFixed(2)}
        </p>

        <form
          style={{
            display: "flex",
            flexDirection: "column",
            gap: "15px",
          }}
        >
          <label>Select Date:</label>
          <input
            type="date"
            value={date}
            onChange={(e) => setDate(e.target.value)}
            style={{
              padding: "8px",
              fontSize: "14px",
              border: "1px solid #ddd",
              borderRadius: "4px",
            }}
          />
          <label>Select Time:</label>
          <input
            type="time"
            value={time}
            onChange={(e) => setTime(e.target.value)}
            style={{
              padding: "8px",
              fontSize: "14px",
              border: "1px solid #ddd",
              borderRadius: "4px",
            }}
          />
          <button
            type="button"
            onClick={handlePayNow}
            disabled={!date || !time}
            style={{
              padding: "10px",
              backgroundColor: "#28a745",
              color: "white",
              border: "none",
              borderRadius: "4px",
              cursor: "pointer",
            }}
          >
            Pay Now
          </button>
        </form>
      </div>
    </div>
  </>);
}