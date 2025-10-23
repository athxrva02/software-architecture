// Login.jsx
import { useState } from "react";
import { useNavigate } from "react-router-dom";
import { Form, Button, Container, Card, Alert, Navbar, Nav } from "react-bootstrap";

export default function Login() {
    const [emailAddress, setEmailAddress] = useState("");
    const [password, setPassword] = useState("");
    const [error, setError] = useState("");
    const navigate = useNavigate();

    const handleLogin = async (e) => {
        e.preventDefault();

        try {
            const response = await fetch("http://localhost:8080/auth/login", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify({ emailAddress, password }),
            });

            if (!response.ok) throw new Error("Invalid credentials");

            const data = await response.json();
            console.log(response);
            localStorage.setItem("token", data.token);
            localStorage.setItem("authenticated", "true");
            localStorage.setItem("username", data.email);
            localStorage.setItem("userId", String(data.userId));


            localStorage.setItem("userType", data.userType || data.role || "CUSTOMER");


            const role = (data.userType || data.role || "").toUpperCase();
            const isProvider = role === "PROVIDER" || role === "PROFESSIONAL";

            if (isProvider) {
                window.location.href = "/dashboard/provider";
            } else {
                window.location.href = "/home";
            }
        } catch (err) {
            setError("Invalid Email ID or password");
        }
    };
    return (
        <>
        {/* Navbar */}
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
        <Container className="d-flex justify-content-center align-items-center vh-100">
            <Card style={{ width: "25rem" }} className="p-4 shadow">
                <h2 className="text-center mb-4">Login</h2>
                {error && <Alert variant="danger">{error}</Alert>}
                <Form onSubmit={handleLogin}>
                    <Form.Group className="mb-3">
                        <Form.Label>Email Address</Form.Label>
                        <Form.Control
                            type="text"
                            placeholder="Enter email address"
                            value={emailAddress}
                            onChange={(e) => setEmailAddress(e.target.value)}
                            required
                        />
                    </Form.Group>
                    <Form.Group className="mb-3">
                        <Form.Label>Password</Form.Label>
                        <Form.Control
                            type="password"
                            placeholder="Enter password"
                            value={password}
                            onChange={(e) => setPassword(e.target.value)}
                            required
                        />
                    </Form.Group>
                    <Button variant="primary" type="submit" className="w-100">
                        Login
                    </Button>
                    <Button variant="primary" href="/user-register" className="w-100 mt-2">
                    Register
                  </Button>
                </Form>
            </Card>
        </Container>
        </>
    );
}
