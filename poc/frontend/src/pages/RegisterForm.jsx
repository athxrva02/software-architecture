import { useState } from "react";
import "../RegisterForm.css";
import bgImage from "../assets/cleaning_hand.png";

function RegisterForm() {
    const [form, setForm] = useState({
        fullName: "",
        email: "",
        phone: "",
        city: "",
        password: "",
        userType: "",
    });

    const [message, setMessage] = useState("");

    const handleChange = (e) => {
        setForm({ ...form, [e.target.name]: e.target.value });
    };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const response = await fetch("http://localhost:8080/auth/register", {
                method: "POST",
                headers: { "Content-Type": "application/json" },
                body: JSON.stringify(form),
            });

            if (response.ok) {
                const token = await response.text(); // backend returns token
                localStorage.setItem("token", token); // store token
                setMessage("Account created successfully!");

                const loginRes = await fetch("http://localhost:8080/auth/login", {
                    method: "POST",
                    headers: { "Content-Type": "application/json" },
                    body: JSON.stringify({
                        // backend expects 'emailAddress' in the login DTO
                        emailAddress: form.email,
                        password: form.password,
                    }),
                });

                if (!loginRes.ok) {
                    setMessage("Registered, but auto-login failed. Please log in manually.");
                    return;
                }

                const data = await loginRes.json();

                localStorage.setItem("token", data.token);
                localStorage.setItem("authenticated", "true");
                localStorage.setItem("username", data.email);
                localStorage.setItem("userId", String(data.userId));
                localStorage.setItem("userType", data.userType || data.role || "CUSTOMER");

                setMessage("Account created! Logging you in…");

                const role = (data.userType || data.role || "").toUpperCase();
                if (role === "PROFESSIONAL") {
                    window.location.href = "/dashboard/provider";
                } else {
                    window.location.href = "/home";
                }

            } else {
                setMessage("Registration failed. Please try again.");
            }
        } catch (error) {
            console.error("Error registering user:", error);
            setMessage("Something went wrong. Please try again.");
        }
    };


    return (
        <div className="register-page">
            <div
                className="register-left"
                style={{ backgroundImage: `url(${bgImage})` }}
            >
                <div className="overlay-text">
                    <h1>Your Home, Our Care</h1>
                    <p>Trusted professionals, one click away.</p>
                </div>
            </div>

            <div className="register-right">
                <form onSubmit={handleSubmit} className="register-form">
                    <h2>Create Account</h2>

                    <input
                        type="text"
                        name="fullName"
                        placeholder="Full Name"
                        value={form.fullName}
                        onChange={handleChange}
                        required
                    />

                    <input
                        type="email"
                        name="email"
                        placeholder="Email Address"
                        value={form.email}
                        onChange={handleChange}
                        required
                    />

                    <input
                        type="tel"
                        name="phone"
                        placeholder="Phone Number"
                        value={form.phone}
                        onChange={handleChange}
                        required
                    />

                    <input
                        type="text"
                        name="city"
                        placeholder="City"
                        value={form.city}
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

                    <select
                        name="userType"
                        value={form.userType}
                        onChange={handleChange}
                    >
                        <option value="CUSTOMER">Customer</option>
                        <option value="PROFESSIONAL">Service Provider</option>
                        <option value="ADMIN">Admin</option>
                    </select>

                    <button type="submit">Sign Up</button>

                    {message && <p className="message">{message}</p>}

                    <p className="signin-link">
                        Already have an account? <a href="/login">Sign in →</a>
                    </p>
                </form>
            </div>
        </div>
    );
}

export default RegisterForm;
