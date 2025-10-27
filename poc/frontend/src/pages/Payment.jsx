import React, { useState, useEffect } from "react";
import { useLocation, useNavigate } from "react-router-dom";
import { Container, Form, Button, Card, Spinner, Alert, Row, Col } from "react-bootstrap";

export default function Payment() {
  const { state } = useLocation();
  const navigate = useNavigate();
  const provider = state?.provider;   // has providerID, name, price, serviceType, city, email
  const booking = state?.booking;     // has { date, time }
  console.log("[Payment] provider:", provider);

  const [form, setForm] = useState({
    name: "John Doe",
    cardNumber: "4242 4242 4242 4242",
    expiry: "12/34",
    cvv: "123",
  });

  const [loading, setLoading] = useState(false);
  const [success, setSuccess] = useState(false);
  const [error, setError] = useState("");
  const [bookingInfo, setBookingInfo] = useState(null);

  const handleChange = (e) => setForm({ ...form, [e.target.name]: e.target.value });

  // "YYYY-MM-DDTHH:mm:ss"
  const toLocalDateTimeString = (date) => {
    const d = date instanceof Date ? date : new Date(date);
    const local = new Date(d.getTime() - d.getTimezoneOffset() * 60000);
    return local.toISOString().slice(0, 19);
  };

  // Build Date from separate date+time strings (adds seconds if needed)
  const makeDateFromInputs = (dateStr, timeStr) => {
    if (!dateStr) return null;
    const t = timeStr ? (timeStr.length === 5 ? `${timeStr}:00` : timeStr) : "00:00:00";
    const dt = new Date(`${dateStr}T${t}`);
    return isNaN(dt.getTime()) ? null : dt;
  };

  // For the /pay payload's "toAccount" we can use external providerID (UUID) or name
  const getExternalProviderRef = () =>
    provider?.providerID ?? provider?.name ?? "provider-unknown";

  const handlePayment = async (e) => {
    e.preventDefault();
    setLoading(true);
    setError("");
    setBookingInfo(null);

    const payload = {
      fromAccount: form.cardNumber.replace(/\s+/g, ""),
      toAccount: getExternalProviderRef(),
      amount: Number(provider?.price || 0),
      provider: getExternalProviderRef(),
    };

    try {
      // 1) Pay
      const payRes = await fetch("http://localhost:8080/pay", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify(payload),
      });
      const payData = await payRes.json();
      console.log("[Payment] pay response:", payData);

      if (payData.status !== "SUCCESS") {
        setError(payData.message || "Payment failed. Try again.");
        return;
      }

      // 2) Resolve numeric providerId by provider email
      if (!provider?.email) {
        setError("Payment succeeded, but provider email is missing. Please reselect the provider.");
        return;
      }

      const token = localStorage.getItem("token");
      const userId = Number(localStorage.getItem("userId"));

      const resolveRes = await fetch(
        `http://localhost:8080/auth/user-id?email=${encodeURIComponent(provider.email)}`,
        { headers: { ...(token ? { Authorization: `Bearer ${token}` } : {}) } }
      );

      if (!resolveRes.ok) {
        const t = await resolveRes.text().catch(() => "");
        setError(`Payment succeeded, but provider lookup failed${t ? `: ${t}` : ""}`);
        return;
      }

      const resolveJson = await resolveRes.json();
      const providerNumericId = resolveJson?.id;
      console.log("[Payment] resolved providerNumericId:", providerNumericId);

      if (providerNumericId === undefined || providerNumericId === null) {
        setError("Payment succeeded, but provider ID not found.");
        return;
      }

      // 3) Create booking with the resolved numeric providerId
      const selectedDate = makeDateFromInputs(booking?.date, booking?.time);
      const bookingDateTimeStr = toLocalDateTimeString(selectedDate || new Date());

      const bookingRequest = {
        userId: userId || undefined,
        providerId: providerNumericId, // <— numeric id from Users_Supabase
        price: Number(provider?.price || 0),
        bookingDateTime: bookingDateTimeStr,
        city: provider?.city || "Unknown",
        serviceType: provider?.serviceType || "GENERAL",
      };

      console.log("[Payment] bookingRequest:", bookingRequest);

      const bookingRes = await fetch("http://localhost:8080/booking", {
        method: "POST",
        headers: {
          "Content-Type": "application/json",
          ...(token ? { Authorization: `Bearer ${token}` } : {}),
        },
        body: JSON.stringify(bookingRequest),
      });

      if (!bookingRes.ok) {
        const errText = await bookingRes.text().catch(() => "");
        setError(`Payment succeeded, but booking failed${errText ? `: ${errText}` : "."}`);
        return;
      }

      const bookingData = await bookingRes.json();
      console.log("[Payment] booking response:", bookingData);
      setBookingInfo(bookingData);
      setSuccess(true);
    } catch (err) {
      console.error("Payment/Booking error:", err);
      setError("Error connecting to payment or booking service.");
    } finally {
      setLoading(false);
    }
  };

  useEffect(() => {
    if (success) {
      const timer = setTimeout(() => navigate("/"), 3000);
      return () => clearTimeout(timer);
    }
  }, [success, navigate]);

  if (!provider) return <p>No provider data available.</p>;

  return (
    <Container fluid className="d-flex justify-content-center align-items-center vh-100 bg-dark text-light">
      <Card
        className="p-4 shadow-lg"
        style={{ width: "400px", borderRadius: "16px", background: "linear-gradient(145deg, #1f1f1f, #2c2c2c)", color: "white" }}
      >
        {!success ? (
          <>
            <h3 className="text-center mb-4 fw-bold">Secure Payment</h3>
            <div className="text-center mb-3">
              <h5>{provider.name}</h5>
              <p className="text-muted small mb-1">{provider.serviceType}</p>
              <h4 className="fw-bold">${Number(provider.price || 0).toFixed(2)}</h4>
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
                style={{ borderRadius: "12px", backgroundColor: "#f1f1f1", color: "#000" }}
              >
                {loading ? <Spinner animation="border" size="sm" /> : <>Pay ${Number(provider.price || 0).toFixed(2)}</>}
              </Button>
            </Form>

            <p className="text-center text-muted mt-3 small">Your payment is processed securely 🔒</p>
          </>
        ) : (
          <div className="text-center">
            <h4 className="mt-3 fw-bold text-success">Payment Successful!</h4>
            {bookingInfo ? (
              <>
                <p className="text-muted mb-1">Your booking has been created.</p>
                <div className="text-start small mt-3 p-3 bg-dark rounded-3 border border-secondary">
                  {bookingInfo.id && <p className="mb-1"><strong>Booking ID:</strong> {bookingInfo.id}</p>}
                  <p className="mb-1"><strong>Provider:</strong> {provider.name}</p>
                  <p className="mb-1"><strong>Service:</strong> {bookingInfo.serviceType || provider.serviceType}</p>
                  <p className="mb-1"><strong>When:</strong> {bookingInfo.bookingDateTime || `${booking?.date || ""} ${booking?.time || ""}` || "Scheduled"}</p>
                  <p className="mb-0"><strong>City:</strong> {bookingInfo.city || provider?.city || "—"}</p>
                </div>
              </>
            ) : (
              <p className="text-muted">Redirecting to homepage...</p>
            )}
          </div>
        )}
      </Card>
    </Container>
  );
}
