import React, { useState, useEffect } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { Container, Form, Button, Card, Spinner, Alert, Row, Col } from "react-bootstrap";

export default function Payment() {
  const { state } = useLocation();
  const navigate = useNavigate();
  const provider = state?.provider;
  const booking = state?.booking;

  const [form, setForm] = useState({
    name: "John Doe",
    cardNumber: "4242 4242 4242 4242",
    expiry: "12/34",
    cvv: "123",
  });

  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState(false);
  const [error, setError] = useState("");

  const handleChange = (e) => {
    setForm({ ...form, [e.target.name]: e.target.value });
  };

  const handlePayment = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError("");

    const payload = {
      fromAccount: form.cardNumber.replace(/\s+/g, ""),
      toAccount: provider?.name || provider?.id || "provider-123",
      amount: Number(provider?.price || 0),
      provider: provider?.id || provider?.name || "unknown-provider",
    };

    try {
      const response = await fetch("http://localhost:8080/pay", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });

      const data = await response.json();

      if (data.status === "SUCCESS") {
        setSuccess(true);
      } else {
        setError(data.message || "Payment failed. Try again.");
      }
    } catch (err) {
      console.error("Payment error:", err);
      setError("Error connecting to payment service.");
    } finally {
      setLoading(false);
    }
  };

  // Redirect after 3 seconds if payment succeeded
  useEffect(() => {
    if (success) {
      const timer = setTimeout(() => navigate("/"), 3000);
      return () => clearTimeout(timer);
    }
  }, [success, navigate]);

  if (!provider) return <p>No provider data available.</p>;

  return (
    <Container
      fluid
      className="d-flex justify-content-center align-items-center vh-100 bg-dark text-light"
    >
      <Card
        className="p-4 shadow-lg"
        style={{
          width: "400px",
          borderRadius: "16px",
          background: "linear-gradient(145deg, #1f1f1f, #2c2c2c)",
          color: "white",
        }}
      >
        {!success ? (
          <>
            <h3 className="text-center mb-4 fw-bold">Secure Payment</h3>

            <div className="text-center mb-3">
              <h5>{provider.name}</h5>
              <p className="text-muted small mb-1">{provider.serviceType}</p>
              <h4 className="fw-bold">${provider.price.toFixed(2)}</h4>
            </div>

            {error && <Alert variant="danger">{error}</Alert>}

            <Form onSubmit={handlePayment}>
              <Form.Group className="mb-3">
                <Form.Label className="text-muted">Name on Card</Form.Label>
                <Form.Control
                  type="text"
                  name="name"
                  value={form.name}
                  onChange={handleChange}
                  placeholder="John Doe"
                  className="bg-dark text-light border-secondary"
                  required
                />
              </Form.Group>

              <Form.Group className="mb-3">
                <Form.Label className="text-muted">Card Number</Form.Label>
                <Form.Control
                  type="text"
                  name="cardNumber"
                  value={form.cardNumber}
                  onChange={handleChange}
                  placeholder="1234 5678 9012 3456"
                  maxLength={19}
                  className="bg-dark text-light border-secondary"
                  required
                />
              </Form.Group>

              <Row>
                <Col>
                  <Form.Group className="mb-3">
                    <Form.Label className="text-muted">Expiry</Form.Label>
                    <Form.Control
                      type="text"
                      name="expiry"
                      value={form.expiry}
                      onChange={handleChange}
                      placeholder="MM/YY"
                      className="bg-dark text-light border-secondary"
                      required
                    />
                  </Form.Group>
                </Col>
                <Col>
                  <Form.Group className="mb-3">
                    <Form.Label className="text-muted">CVV</Form.Label>
                    <Form.Control
                      type="password"
                      name="cvv"
                      value={form.cvv}
                      onChange={handleChange}
                      placeholder="***"
                      maxLength={3}
                      className="bg-dark text-light border-secondary"
                      required
                    />
                  </Form.Group>
                </Col>
              </Row>

              <Button
                type="submit"
                variant="light"
                className="w-100 fw-bold py-2"
                disabled={loading}
                style={{
                  borderRadius: "12px",
                  backgroundColor: "#f1f1f1",
                  color: "#000",
                }}
              >
                {loading ? <Spinner animation="border" size="sm" /> : <>Pay ${provider.price.toFixed(2)}</>}
              </Button>
            </Form>

            <p className="text-center text-muted mt-3 small">Your payment is processed securely 🔒</p>
          </>
        ) : (
          <div className="text-center">
            <h4 className="mt-3 fw-bold text-success">Payment Successful!</h4>
            <p className="text-muted">Redirecting to homepage...</p>
          </div>
        )}
      </Card>
    </Container>
  );
}
