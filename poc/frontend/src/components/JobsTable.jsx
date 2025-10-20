import { Table } from "react-bootstrap";

export default function JobsTable({ jobs }) {
    return (
        <>
            <h5 className="fw-bold mb-3">Jobs Overview</h5>
            <Table striped bordered hover responsive>
                <thead>
                <tr>
                    <th>#</th>
                    <th>Customer</th>
                    <th>Service</th>
                    <th>Status</th>
                    <th>Amount (€)</th>
                    <th>Date</th>
                </tr>
                </thead>
                <tbody>
                {jobs.map(job => (
                    <tr key={job.id}>
                        <td>{job.id}</td>
                        <td>{job.customer}</td>
                        <td>{job.service}</td>
                        <td>{job.status}</td>
                        <td>{job.amount}</td>
                        <td>{job.date}</td>
                    </tr>
                ))}
                </tbody>
            </Table>
        </>
    );
}
