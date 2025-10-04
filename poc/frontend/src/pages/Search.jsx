import { useState, useEffect } from "react";
import { useNavigate, useLocation, useSearchParams } from "react-router-dom";
import {
    Container,
    Row,
    Col,
    Form,
    Button,
    Navbar,
    Nav,
    Dropdown,
    DropdownButton,
    InputGroup,
    Spinner
} from "react-bootstrap";
import axios from "axios";
import ServiceCard from "../components/ServiceCard";

export default function Search() {
  const [searchParams] = useSearchParams();
  const navigate = useNavigate();
  const location = useLocation();
  const username = location.state?.username || "Guest";

  // Filters
  const [query, setQuery] = useState(searchParams.get("query") || "");
  const [selectedCity, setSelectedCity] = useState(searchParams.get("city") || "Select City");
  const [sortBy, setSortBy] = useState(searchParams.get("sortBy") || "");
  const [order, setOrder] = useState(searchParams.get("order") || "");

  // Data
  const [results, setResults] = useState([]);
  const [loading, setLoading] = useState(false);

  const cities = [
    "New York","Los Angeles","Chicago","Houston","Miami",
    "Boston","San Francisco","Seattle","Denver","Atlanta"
  ];
  const sortOptions = ["price","avgRating"];
  const orderOptions = ["asc","desc"];

  // Handle Search button click
  const handleSearch = (e) => {
    e.preventDefault();
    if (selectedCity === "Select City") return;

    const params = new URLSearchParams();
    params.set("query", query);
    params.set("city", selectedCity);
    if (sortBy) params.set("sortBy", sortBy);
    if (order) params.set("order", order);

    navigate(`/search?${params.toString()}`);
  };

  // Fetch providers whenever filters change
  useEffect(() => {
    if (selectedCity === "Select City") return;

    const fetchProviders = async () => {
      setLoading(true);
      try {
        const response = await axios.get("http://localhost:8080/providers/search", {
          params: {
            keyword: query,
            city: selectedCity,
            ...(sortBy && { sortBy }),
            ...(order && { order })
          }
        });
        setResults(response.data);
      } catch (err) {
        console.error("Error fetching providers:", err);
        setResults([]);
      } finally {
        setLoading(false);
      }
    };

    fetchProviders();
  }, [query, selectedCity, sortBy, order]);

  return (
    <>
      {/* Navbar */}
      <Navbar bg="dark" variant="dark" expand="lg" className="mb-4 shadow-sm">
        <Container>
          <Navbar.Brand href="/">HomeServices</Navbar.Brand>
          <Navbar.Toggle aria-controls="main-navbar-nav" />
          <Navbar.Collapse id="main-navbar-nav">
            <Nav className="me-auto">
              <Nav.Link href="/services">Find Services</Nav.Link>
              <Nav.Link href="/provider-registration">Work For Us</Nav.Link>
              <Nav.Link href="/about-us">About Us</Nav.Link>
            </Nav>
            <Nav>
              <Button variant="outline-light" href="/login" className="me-2">Login</Button>
              <Button variant="primary" href="/user-register">Register</Button>
            </Nav>
          </Navbar.Collapse>
        </Container>
      </Navbar>

      <Container className="mb-4">
        {/* Search Bar */}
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

            {/* Search Input */}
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

        {/* Loading Spinner */}
        {loading && <Spinner animation="border" />}

        {/* No Results Message */}
        {!loading && results.length === 0 && <p>No results found.</p>}

        {/* Service Results */}
        <Row>
          {results.map(provider => (
            <Col key={provider.providerID} sm={12} md={6} lg={4}>
              <ServiceCard provider={provider} />
            </Col>
          ))}
        </Row>
      </Container>
    </>
  );
}
