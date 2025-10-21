import { Table } from "react-bootstrap";

export default function JobsTable({ jobs }) {
    const formatPrice = (val) =>
        val == null || isNaN(Number(val))
            ? (val ?? "")
            : new Intl.NumberFormat(undefined, { style: "currency", currency: "EUR" }).format(Number(val));

    const formatDate = (val) => {
        if (!val) return "";
        const d = new Date(val);
        return isNaN(d.getTime()) ? String(val) : d.toLocaleString();
    };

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
                {(jobs || []).map((job) => {
                    // Robust field mapping (supports BookingResponse-style objects)
                    const id = job.bookingId ?? job.id;
                    const customer =
                        job.customerName ?? job.userName ?? job.customer ?? job.userId ?? "—";
                    const service = job.serviceType ?? job.service ?? "—";
                    const status = job.status ?? "—";
                    const amount = job.price ?? job.amount ?? null;
                    const date = job.bookingDateTime ?? job.date ?? "";

                    return (
                        <tr key={id}>
                            <td>{id}</td>
                            <td>{customer}</td>
                            <td>{service}</td>
                            <td>{status}</td>
                            <td>{formatPrice(amount)}</td>
                            <td>{formatDate(date)}</td>
                        </tr>
                    );
                })}
                </tbody>
            </Table>
        </>
    );
}
