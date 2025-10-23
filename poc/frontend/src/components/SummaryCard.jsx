import { Card } from "react-bootstrap";

export default function SummaryCard({ label, value }) {
    return (
        <Card className="flex-fill text-center shadow-sm">
            <Card.Body>
                <Card.Title className="mb-1">{label}</Card.Title>
                <Card.Text className="fs-3 fw-bold text-primary">{value}</Card.Text>
            </Card.Body>
        </Card>
    );
}
