import { useState } from "react";
import { Table, Button } from "react-bootstrap";
import { accessAuthToken } from "../AuthTokenGenerator";

export default function JobsTable({ jobs, onRefresh }) {
    const [loadingJobs, setLoadingJobs] = useState({});
    const formatPrice = (val) =>
        val == null || isNaN(Number(val))
            ? (val ?? "")
            : new Intl.NumberFormat(undefined, { style: "currency", currency: "EUR" }).format(Number(val));

    const formatDate = (val) => {
        if (!val) return "";
        const d = new Date(val);
        return isNaN(d.getTime()) ? String(val) : d.toLocaleString();
    };

    const handleComplete = async (jobId) => {
        setLoadingJobs((prev) => ({ ...prev, [jobId]: true }));
        try {
            const response = await accessAuthToken(
                `http://localhost:8080/booking/confirm/${jobId}`,
                { method: "POST" }
            );
            if (!response.ok) {
                throw new Error("Failed to complete booking");
            }
            console.log(`Job ${jobId} completed successfully`);
            if (onRefresh) onRefresh();
        } catch (error) {
            console.error("Error completing job:", error);
            alert("Failed to complete the job. Please try again.");
        } finally {
            setLoadingJobs((prev) => ({ ...prev, [jobId]: false }));
        }
    };

    const handleCancel = async (jobId) => {
        setLoadingJobs((prev) => ({ ...prev, [jobId]: true }));
        try {
            const response = await accessAuthToken(
                `http://localhost:8080/booking/${jobId}`,
                { method: "DELETE" }
            );
            if (!response.ok) {
                throw new Error("Failed to cancel booking");
            }
            console.log(`Job ${jobId} cancelled successfully`);
            if (onRefresh) onRefresh();
        } catch (error) {
            console.error("Error cancelling job:", error);
            alert("Failed to cancel the job. Please try again.");
        } finally {
            setLoadingJobs((prev) => ({ ...prev, [jobId]: false }));
        }
    };

    const canComplete = (status) => {
        const s = String(status || "").toUpperCase();
        return s === "PENDING" || s === "CONFIRMED";
    };

    const canCancel = (status) => {
        const s = String(status || "").toUpperCase();
        return s !== "COMPLETED" && s !== "CANCELLED";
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
                    <th>Actions</th>
                </tr>
                </thead>
                <tbody>
                {(jobs || []).map((job) => {
                    const id = job.bookingId ?? job.id;
                    const customer =
                        job.customerName ?? job.userName ?? job.customer ?? job.userId ?? "—";
                    const service = job.serviceType ?? job.service ?? "—";
                    const status = job.status ?? "—";
                    const amount = job.price ?? job.amount ?? null;
                    const date = job.bookingDateTime ?? job.date ?? "";

                    const isLoading = loadingJobs[id];

                    return (
                        <tr key={id}>
                            <td>{id}</td>
                            <td>{customer}</td>
                            <td>{service}</td>
                            <td>{status}</td>
                            <td>{formatPrice(amount)}</td>
                            <td>{formatDate(date)}</td>
                            <td>
                                <div className="d-flex gap-2">
                                    {canComplete(status) && (
                                        <Button
                                            size="sm"
                                            variant="success"
                                            onClick={() => handleComplete(id)}
                                            disabled={isLoading}
                                        >
                                            {isLoading ? "..." : "Complete"}
                                        </Button>
                                    )}
                                    {canCancel(status) && (
                                        <Button
                                            size="sm"
                                            variant="danger"
                                            onClick={() => handleCancel(id)}
                                            disabled={isLoading}
                                        >
                                            {isLoading ? "..." : "Cancel"}
                                        </Button>
                                    )}
                                </div>
                            </td>
                        </tr>
                    );
                })}
                </tbody>
            </Table>
        </>
    );
}
