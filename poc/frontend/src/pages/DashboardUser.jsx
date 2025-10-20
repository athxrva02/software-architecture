import { useEffect, useState } from "react";
import { accessAuthToken } from "../AuthTokenGenerator";
import DashboardLayout from "../components/DashboardLayout";
import SummaryCard from "../components/SummaryCard";
import ActivityTable from "../components/ActivityTable";

export default function DashboardUser() {
    const [bookings, setBookings] = useState([]);
    const [loading, setLoading] = useState(true);

    useEffect(() => {
        const userId = localStorage.getItem("userId"); // you store email here

        if (!userId) {
            console.error("No user ID found in localStorage");
            return;
        }

        accessAuthToken(`http://localhost:8080/booking/user/${userId}`)
            .then((res) => {
                if (!res.ok) throw new Error("Failed to fetch bookings");
                return res.json();
            })
            .then((data) => setBookings(data))
            .catch((err) => console.error("Error fetching user bookings:", err))
            .finally(() => setLoading(false));
    }, []);

    if (loading) {
        return (
            <DashboardLayout title="My Dashboard">
                <p>Loading your bookings...</p>
            </DashboardLayout>
        );
    }

    const totalBookings = bookings.length;
    const totalPayments = bookings.reduce((sum, b) => sum + (b.amount || 0), 0);

    return (
        <DashboardLayout title="My Dashboard">
            <div className="d-flex gap-3 mb-4">
                <SummaryCard label="Total Bookings" value={totalBookings} />
                <SummaryCard label="Total Payments" value={`€${totalPayments}`} />
            </div>
            <ActivityTable data={bookings} />
        </DashboardLayout>
    );
}
