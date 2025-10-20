import { Table } from "react-bootstrap";

export default function ActivityTable({ data }) {
    return (
        <>
            <h5 className="fw-bold mb-3">Recent Activity</h5>
            <Table striped bordered hover responsive>
                <thead>
                <tr>
                    <th>#</th>
                    <th>Service</th>
                    <th>Provider</th>
                    <th>Status</th>
                    <th>Amount (€)</th>
                    <th>Date</th>
                </tr>
                </thead>
                <tbody>
                {data.map(row => (
                    <tr key={row.id}>
                        <td>{row.id}</td>
                        <td>{row.service}</td>
                        <td>{row.provider}</td>
                        <td>{row.status}</td>
                        <td>{row.amount}</td>
                        <td>{row.date}</td>
                    </tr>
                ))}
                </tbody>
            </Table>
        </>
    );
}
