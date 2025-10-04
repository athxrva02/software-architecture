import React from "react";
import { Card, Button } from "react-bootstrap";

export default function ServiceCard({ provider }) {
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
          onClick={() => alert(`Booking ${provider.name} for ${provider.serviceType}`)}
        >
          Book Now
        </Button>
      </Card.Body>
    </Card>
  );
}
