import React from "react";
import { useNavigate } from "react-router-dom";
import { Card, Button } from "react-bootstrap";

export default function ServiceCard({ provider }) {
  const navigate = useNavigate();
  const handleBooking = ()=>{
    navigate("/booking",{state:{provider}});  
  }
  return (
    <Card className="mb-3 shadow-sm">
      {provider.profilePicUrl && (
        <Card.Img variant="top" src={provider.profilePicUrl} />
      )}
      <Card.Body>
        <Card.Title>{provider.name}</Card.Title>
        <Card.Text>
          <strong>Service:</strong> {provider.serviceType} <br />
          <strong>City:</strong> {provider.city} <br />
          <strong>Price:</strong> ${provider.price.toFixed(2)}
        </Card.Text>
        <Button 
          variant="primary"
          onClick={handleBooking}
        >
          Book Now
        </Button>
      </Card.Body>
    </Card>
  );
}
