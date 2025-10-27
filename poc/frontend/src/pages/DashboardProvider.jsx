import { useEffect, useState } from "react";
import { accessAuthToken } from "../AuthTokenGenerator";
import DashboardLayout from "../components/DashboardLayout";
import SummaryCard from "../components/SummaryCard";
import JobsTable from "../components/JobsTable";

export default function DashboardProvider() {
    const [jobs, setJobs] = useState([]);
    const [loading, setLoading] = useState(true);

    const fetchJobs = () => {
        const providerId = localStorage.getItem("userId");

        if (!providerId) {
            console.error("No provider ID found in localStorage");
            return;
        }

        setLoading(true);
        accessAuthToken(`http://localhost:8080/booking/provider/${providerId}`)
            .then((res) => {
                if (!res.ok) throw new Error("Failed to fetch provider jobs");
                return res.json();
            })
            .then((data) => setJobs(data))
            .catch((err) => console.error("Error fetching provider jobs:", err))
            .finally(() => setLoading(false));
    };

    useEffect(() => {
        fetchJobs();
    }, []);

    if (loading) {
        return (
            <DashboardLayout title="Provider Dashboard">
                <p>Loading provider data...</p>
            </DashboardLayout>
        );
    }

    const isCompleted = (s) => String(s || "").toLowerCase() === "completed";

    const active = (jobs || []).filter(j => !isCompleted(j.status)).length;
    const completed = (jobs || []).filter(j => isCompleted(j.status)).length;

    const earnings = (jobs || [])
        .filter(j => isCompleted(j.status))
        .reduce((sum, j) => sum + Number(j.price ?? j.amount ?? 0), 0);

    return (
        <DashboardLayout title="Provider Dashboard">
            <div className="d-flex gap-3 mb-4">
                <SummaryCard label="Active Jobs" value={active} />
                <SummaryCard label="Completed Jobs" value={completed} />
                <SummaryCard label="Earnings (This Month)" value={`€${earnings}`} />
            </div>
            <JobsTable jobs={jobs} onRefresh={fetchJobs} />
        </DashboardLayout>
    );
}