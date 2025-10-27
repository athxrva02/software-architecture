import { useState, useEffect } from "react";
import { useNavigate, useLocation, Link } from "react-router-dom";
import {
  Container, Row, Col, Form, Button, Carousel,
  Navbar, Nav, Dropdown, DropdownButton, InputGroup, Spinner
} from "react-bootstrap";
import cleaning from "../img/cleaningai.jpg";
import plumber from "../img/plumber ai.jpg";
import roof from "../img/roof guy ai.jpg";

export function getDashboardPath() {
    const token = localStorage.getItem("token");
    if (!token) return "/login";

    const type = (localStorage.getItem("userType") || "CUSTOMER").toUpperCase();
    return type === "PROVIDER" ? "/dashboard/provider" : "/dashboard/user";
}

export default function Home() {
  const navigate = useNavigate();
  const location = useLocation();

  const [authenticated, setAuthenticated] = useState(localStorage.getItem("authenticated") === "true");
  const [username, setUsername] = useState(localStorage.getItem("username") || "Guest");

  const [selectedCity, setSelectedCity] = useState("Select City");
  const [query, setQuery] = useState("");
  const [sortBy, setSortBy] = useState("");
  const [order, setOrder] = useState("");
  const [loading, setLoading] = useState(false);

  useEffect(() => {
    if (location.state?.showWelcome && username !== "Guest") {
      alert(`Welcome, ${username}!`);
      // Clear the flag so the alert only shows once
      navigate("/", { replace: true, state: {} });
    }
  }, [location.state, username, navigate]);

  const cities = [
    "New York","Los Angeles","Chicago","Houston","Miami","Delft",
    "Boston","San Francisco","Seattle","Denver","Atlanta"
  ];
  const sortOptions = ["price","rating"];
  const orderOptions = ["asc","desc"];

  const handleLogout = () => {
    localStorage.clear();
    setAuthenticated(false);
    setUsername("Guest");
    navigate("/");
  };

  const handleSearch = (e) => {
    e.preventDefault();
    if (selectedCity === "Select City") return;
    setLoading(true);

    setTimeout(() => {
      const params = new URLSearchParams();
      params.set("query", query);
      params.set("city", selectedCity);
      if (sortBy) params.set("sortBy", sortBy);
      if (order) params.set("order", order);
      navigate(`/search?${params.toString()}`);
    }, 500);
  };


    const handleDashboard = (e) => {
        navigate(getDashboardPath());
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
                <Nav.Link as={Link} to={getDashboardPath()}>Dashboard</Nav.Link>
            </Nav>
            <Nav>
              {authenticated ? (
                <Button variant="outline-light" onClick={handleLogout} className="me-2">
                  Logout
                </Button>
              ) : (
                <>
                  <Button variant="outline-light" href="/login" className="me-2">
                    Login
                  </Button>
                  <Button variant="primary" href="/user-register">
                    Register
                  </Button>
                </>
              )}
            </Nav>
          </Navbar.Collapse>
        </Container>
      </Navbar>

      {/* Search Section */}
      <Container className="mb-4">
        <Form onSubmit={handleSearch} className="d-flex mb-3">
          <InputGroup className="w-100">

            {/* City Dropdown */}
            <DropdownButton
              variant="outline-secondary"
              title={selectedCity}
              id="city-dropdown"
            >
              {cities.map(city => (
                <Dropdown.Item key={city} onClick={() => setSelectedCity(city)}>
                  {city}
                </Dropdown.Item>
              ))}
            </DropdownButton>

            {/* Search input */}
            <Form.Control
              type="text"
              placeholder="Search for services..."
              value={query}
              onChange={(e) => setQuery(e.target.value)}
            />

            {/* SortBy Dropdown */}
            <DropdownButton
              variant="outline-secondary"
              title={sortBy ? `Sort: ${sortBy}` : "Sort By"}
              id="sortby-dropdown"
            >
              {sortOptions.map(opt => (
                <Dropdown.Item key={opt} onClick={() => setSortBy(opt)}>
                  {opt}
                </Dropdown.Item>
              ))}
            </DropdownButton>

            {/* Order Dropdown */}
            <DropdownButton
              variant="outline-secondary"
              title={order ? `Order: ${order}` : "Order"}
              id="order-dropdown"
            >
              {orderOptions.map(opt => (
                <Dropdown.Item key={opt} onClick={() => setOrder(opt)}>
                  {opt}
                </Dropdown.Item>
              ))}
            </DropdownButton>

            <Button type="submit" variant="primary" className="ms-2" disabled={selectedCity === "Select City"}>
              Search
            </Button>
          </InputGroup>
        </Form>

        {loading && <Spinner animation="border" />}
      </Container>

      {/* Carousel */}
      <Container fluid className="p-0 mb-4">
        <Carousel fade indicators={false} controls={false} interval={2500}>
          {[cleaning, plumber, roof].map((img, index) => (
            <Carousel.Item key={index}>
              <div className="position-relative">
                <img
                  src={img}
                  alt={`Slide ${index + 1}`}
                  className="d-block w-100"
                  style={{ height: "85vh", objectFit: "cover", filter: "brightness(60%)" }}
                />
                <div
                  className="position-absolute top-50 start-50 translate-middle text-center text-white"
                  style={{ width: "100%" }}
                >
                  <h1 className="fw-bold display-3" style={{ textShadow: "0 3px 8px rgba(0,0,0,0.7)" }}>
                    Make Your Life Easier
                  </h1>
                </div>
              </div>
            </Carousel.Item>
          ))}
        </Carousel>
      </Container>

      {/* Features Section */}
      <Container className="mb-4">
        {[
          { title: "Fixed Prices", description: "Know exactly what you'll pay before the work begins, no surprises.", img: cleaning },
          { title: "Trusted Employees", description: "All our providers are verified and highly rated by users like you.", img: plumber },
          { title: "Fast & Reliable", description: "Get services when you need them, with guaranteed quality.", img: roof }
        ].map((feature, index) => (
          <Row key={index} className="align-items-center mb-5">
            {index % 2 === 0 ? (
              <>
                <Col md={6}><img src={feature.img} alt={feature.title} className="img-fluid rounded" /></Col>
                <Col md={6}><h2 className="fw-bold">{feature.title}</h2><p>{feature.description}</p></Col>
              </>
            ) : (
              <>
                <Col md={6} className="order-md-2"><img src={feature.img} alt={feature.title} className="img-fluid rounded" /></Col>
                <Col md={6} className="order-md-1"><h2 className="fw-bold">{feature.title}</h2><p>{feature.description}</p></Col>
              </>
            )}
          </Row>
        ))}
      </Container>

      {/* Footer */}
      <footer className="bg-dark text-white pt-5 pb-3 mt-5">
        <Container>
          <Row className="mb-4">
            <Col md={4}>
              <h5 className="fw-bold">HomeServices</h5>
              <p>Making your life easier with trusted home services at your fingertips.</p>
            </Col>
            <Col md={4}>
              <h5 className="fw-bold">Quick Links</h5>
              <ul className="list-unstyled">
                <li><a href="/find-services" className="text-white text-decoration-none">Find Services</a></li>
                <li><a href="/work-for-us" className="text-white text-decoration-none">Work For Us</a></li>
                <li><a href="/about-us" className="text-white text-decoration-none">About Us</a></li>
                <li><a href="/register-provider" className="text-white text-decoration-none">Register as Provider</a></li>
              </ul>
            </Col>
            <Col md={4}>
              <h5 className="fw-bold">Connect with Us</h5>
              <div className="d-flex gap-3 mb-2">
                <a href="https://www.linkedin.com/in/yourprofile" target="_blank" rel="noopener noreferrer" className="text-white fs-4"><i className="bi bi-linkedin"></i></a>
                <a href="https://www.instagram.com/yourprofile" target="_blank" rel="noopener noreferrer" className="text-white fs-4"><i className="bi bi-instagram"></i></a>
                <a href="https://www.facebook.com/yourprofile" target="_blank" rel="noopener noreferrer" className="text-white fs-4"><i className="bi bi-facebook"></i></a>
                <a href="mailto:support@homeservices.com" className="text-white fs-4"><i className="bi bi-envelope-fill"></i></a>
              </div>
              <p className="mb-0">support@homeservices.com</p>
              <p>+1 123 456 7890</p>
            </Col>
          </Row>
          <hr className="bg-light" />
          <Row>
            <Col className="text-center">
              <small>&copy; 2025 HomeServices. All rights reserved.</small>
            </Col>
          </Row>
        </Container>
      </footer>
    </>
  );
}
