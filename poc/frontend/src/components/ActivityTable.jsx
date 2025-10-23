import { useEffect, useMemo, useRef, useState } from "react";
import { Table } from "react-bootstrap";
import { accessAuthToken } from "../AuthTokenGenerator";

const providerNameCache = new Map();

export default function ActivityTable({ data }) {
    const [providerMap, setProviderMap] = useState({});
    const inflight = useRef(new Set());

    const neededIds = useMemo(() => {
        const s = new Set();
        (data || []).forEach(row => {
            const id = row?.providerId;
            if (id !== undefined && id !== null && String(id).trim() !== "") {
                s.add(String(id));
            }
        });
        return Array.from(s);
    }, [data]);

    useEffect(() => {
        let cancelled = false;

        async function hydrateNames() {
            const cached = [];
            neededIds.forEach(id => {
                if (providerNameCache.has(id)) cached.push([id, providerNameCache.get(id)]);
            });
            if (!cancelled && cached.length) {
                setProviderMap(prev => ({ ...prev, ...Object.fromEntries(cached) }));
            }

            const missing = neededIds.filter(id => !providerNameCache.has(id) && !inflight.current.has(id));
            if (missing.length === 0) return;

            try {
                missing.forEach(id => inflight.current.add(id));
                const results = await Promise.all(
                    missing.map(async (id) => {
                        try {
                            const res = await accessAuthToken(`http://localhost:8080/provider/${encodeURIComponent(id)}/name`);
                            // const res = await accessAuthToken(`http://localhost:8080/provider/0c8a7c1a-15bc-4e31-a944-8778255f7859/name`);
                            if (!res.ok) throw new Error("failed");
                            const { name } = await res.json();
                            return [id, name || String(id)];
                        } catch {
                            return [id, String(id)];
                        }
                    })
                );
                results.forEach(([id, name]) => providerNameCache.set(id, name));
                if (!cancelled) {
                    setProviderMap(prev => ({ ...prev, ...Object.fromEntries(results) }));
                }
            } finally {
                missing.forEach(id => inflight.current.delete(id));
            }
        }

        if (neededIds.length > 0) hydrateNames();
        else setProviderMap({});

        return () => { cancelled = true; };
    }, [neededIds]);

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
                {(data || []).map((row) => {
                    const id = row?.providerId != null ? String(row.providerId) : "";
                    const display = (providerMap[id] ?? id) || "—";
                    return (
                        <tr key={(row.bookingId ?? row.id)}>
                            <td>{(row.bookingId ?? row.id)}</td>
                            <td>{row.serviceType}</td>
                            <td>{display}</td>
                            <td>{row.status}</td>
                            <td>{formatPrice(row.price)}</td>
                            <td>{formatDate(row.bookingDateTime)}</td>
                        </tr>
                    );
                })}
                </tbody>
            </Table>
        </>
    );
}
