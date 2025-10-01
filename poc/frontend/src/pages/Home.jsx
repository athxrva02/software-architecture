import { useState } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import {
  Container,
  Row,
  Col,
  Form,
  Button,
  Card,
  Spinner,
  Carousel,
  Navbar,
  Nav,
} from "react-bootstrap";
import cleaning from "../img/cleaningai.jpg"
import plumber from "../img/plumber ai.jpg"
import roof from "../img/roof guy ai.jpg"

export default function Home() {
  const [query, setQuery] = useState("");
  const [loading, setLoading] = useState(false);
  const [results, setResults] = useState([]);
  const navigate = useNavigate();
  const location = useLocation();
  const username = location.state?.username || "Guest";

  // Mock search function
  const handleSearch = (e) => {
    e.preventDefault();
    setLoading(true);
    setResults([]);
    setTimeout(() => {
      setResults([
        { id: 1, title: "Item 1", description: "Description 1" },
        { id: 2, title: "Item 2", description: "Description 2" },
        { id: 3, title: "Item 3", description: "Description 3" },
      ]);
      setLoading(false);
    }, 1500);
  };

  const handleLogout = () => {
    sessionStorage.removeItem("authenticated");
    navigate("/");
  };

  return (
    <>
      {/* Navbar */}
      <Navbar bg="dark" variant="dark" expand="lg" className="mb-4">
        <Container>
          <Navbar.Brand href="#">HomeServices</Navbar.Brand>
          <Nav className="ml-auto">
            <Nav.Link onClick={handleLogout}>Logout</Nav.Link>
          </Nav>
        </Container>
      </Navbar>

      {/* Greeting */}
      <Container className="mb-4">
        <h2>Welcome, {username}!</h2>
        <p>Search for items below:</p>
      </Container>

      {/* Search Section */}
      <Container className="mb-4">
        <Form onSubmit={handleSearch} className="d-flex mb-3">
          <Form.Control
            type="text"
            placeholder="Search..."
            value={query}
            onChange={(e) => setQuery(e.target.value)}
          />
          <Button type="submit" variant="primary" className="ms-2">
            Search
          </Button>
        </Form>
        {loading && <Spinner animation="border" />}
      </Container>

      {/* Info Cards */}
      <Container className="mb-4">
        <Row>
          {results.map((item) => (
            <Col key={item.id} sm={12} md={4} className="mb-3">
              <Card>
                <Card.Body>
                  <Card.Title>{item.title}</Card.Title>
                  <Card.Text>{item.description}</Card.Text>
                </Card.Body>
              </Card>
            </Col>
          ))}
        </Row>
      </Container>

      {/* Carousel */}
      <Container className="mb-4">
  <Carousel fade>
    {[cleaning, plumber, roof].map((img, index) => (
      <Carousel.Item key={index} interval={2500}>
        <div className="d-flex justify-content-center">
          <img
            src={img}
            alt={`Slide ${index + 1}`}
            className="img-fluid rounded"
            style={{ maxHeight: "300px", objectFit: "cover"}}
          />
        </div>
        <Carousel.Caption>
          <h3>{["Cleaning", "Plumber", "Roof"][index]}</h3>
        </Carousel.Caption>
      </Carousel.Item>
    ))}
  </Carousel>
</Container>


      {/* Footer */}
      <footer className="bg-dark text-white text-center py-3">
        &copy; 2025 HomeServices. All rights reserved.
      </footer>
    </>
  );
}
