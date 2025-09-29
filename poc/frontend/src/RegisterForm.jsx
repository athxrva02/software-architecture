import { useState } from "react";

function RegisterForm() {
    const [form, setForm] = useState({
        email: "",
        password: "",
        userType: "CUSTOMER",
    });

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const res = await fetch("http://localhost:8080/auth/register", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(form),
            });

            if (res.ok) {
                const text = await res.text();
                alert(text);
            } else {
                alert("Registration failed: " + res.status);
            }
        } catch (err) {
            console.error("Error registering user:", err);
            alert("Something went wrong!");
        }
    };

    return (
        <form onSubmit={handleSubmit} style={{ display: "flex", flexDirection: "column", gap: "1rem" }}>
            <input
                type="email"
                name="email"
                placeholder="Email"
                value={form.email}
                onChange={handleChange}
                required
            />
            <input
                type="password"
                name="password"
                placeholder="Password"
                value={form.password}
                onChange={handleChange}
                required
            />
            <select name="userType" value={form.userType} onChange={handleChange}>
                <option value="CUSTOMER">Customer</option>
                <option value="ADMIN">Admin</option>
                <option value="SERVICE_PROVIDER">Service Provider</option>
            </select>
            <button type="submit">Register</button>
        </form>
    );
}

export default RegisterForm;
