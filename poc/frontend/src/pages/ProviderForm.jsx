import { useState } from "react";

function RegisterForm() {
    const [form, setForm] = useState({
        name: "",
        email:"",
        password:"",
        phone: "",
        description:"",
        streetName:"",
        unitNo:"",
        city:"",
        postCode:"",
        legalIdentifier:"",
        iban:"",
        coc:"",
        serviceType:[],
        priceHour:[],
        
    });

    const handleChange = (e) => {
        if(e.target.type=="checkbox")
        {
            let val=[...form.serviceType]
            if (e.target.checked)
            {
                if(!val.includes(e.target.value))
                {
                    val.push(e.target.value);
                }
            }
            else
            {
                val = val.filter(v => v !== e.target.value);

            }
        
             setForm({ ...form, [e.target.name]: val });
            return;
        }
        if(e.target.name ==="phone")
        {
            e.target.value=e.target.value.replace(/\D/g,'').slice(0,10);
        }
        if(e.target.name=="description")
        {
            let e1=e.target;
            e1.style.height="auto";
            e1.style.height = e1.scrollHeight + "px"; 
        }

        setForm({ ...form, [e.target.name]: e.target.value });
        
    };

    const serviceTypeHelper=(e,service) => {
                            let updatedServices = [...form.serviceType];
                            let updatedPrices = [...form.priceHour];

                            if (e.target.checked) {
                            if (!updatedServices.includes(service)) {
                                updatedServices.push(service);
                            }
                            } else {
                            updatedServices = updatedServices.filter((s) => s !== service);
                            updatedPrices[serviceOptions.indexOf(service)] = "";
                            }

                            setForm({ ...form, serviceType: updatedServices, priceHour: updatedPrices });
                        };
    const priceHelper = (e,service) => {
                            const updatedPrices = [...form.priceHour];
                            updatedPrices[serviceOptions.indexOf(service)] = e.target.value.replace(/\D/g, '').slice(0, 5);
                            setForm({ ...form, priceHour: updatedPrices });
                        };

    const handleSubmit = async (e) => {
        e.preventDefault();

        try {
            const res = await fetch("http://localhost:8080/provider/details", {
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
    const serviceOptions = [
    "electrician",
    "plumber",
    "carpenter",
    "pest_control",
    "others"
    ];
    return (
        <div style={{
    maxWidth: "500px",
    margin: "4rem auto",
    padding: "1rem",
    fontFamily: "Arial, sans-serif",
    textAlign: "left",
    border: "1px solid #ccc",
    borderRadius: "8px",
    boxShadow: "0 2px 8px rgba(0, 0, 0, 0.1)"
}}>
        
        <h1>Provider Details</h1>
        <form onSubmit={handleSubmit} style={{ display: "flex", flexDirection: "column", gap: "1rem" }}>
            
            <input
                type="text"
                name="name"
                placeholder="Name"
                value={form.name}
                onChange={handleChange}
                required
            />

            <input
                type="text"
                name="email"
                placeholder="Email"
                value={form.email}
                onChange={handleChange}
                required
            />

            <input
                type="text"
                name="password"
                placeholder="Password"
                value={form.password}
                onChange={handleChange}
                required
            />

            <input
                type="text"
                inputMode="numeric"
                maxLength="10"
                name="phone"
                placeholder="Phone"
                value={form.phone}
                onChange={handleChange}
                required
            />

            <textarea
                name="description"
                placeholder="Description"
                value={form.description}
                onChange={handleChange}
                required
            />

            <input
                type="text"
                name="streetName"
                placeholder="Street Name"
                value={form.streetName}
                onChange={handleChange}
                required
            />

            <input
                type="text"
                name="unitNo"
                placeholder="House No"
                value={form.unitNo}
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
                type="text"
                name="postCode"
                placeholder="Post Code"
                value={form.postCode}
                onChange={handleChange}
                required
            />

            <input
                type="text"
                name="legalIdentifier"
                placeholder="Legal Identifier"
                value={form.legalIdentifier}
                onChange={handleChange}
                required
            />
            <input
                type="text"
                name="iban"
                placeholder="IBAN"
                value={form.iban}
                onChange={handleChange}
                required
            />
            <input
                type="text"
                name="coc"
                placeholder="Chamber of Commerce"
                value={form.coc}
                onChange={handleChange}
                required
            />
           {/* The following code basically maps all the service provider types to a checkbox and each check box when clicked*/}  
        <div style={{ display: "flex", flexDirection: "column", gap: "0.5rem", alignItems: "flex-start" }}>
            <label style={{ fontWeight: "bold" }}>Service Type</label>
                {serviceOptions.map((service, index) => (
                    <div key={service} style={{ display: "flex", alignItems: "flex-start", gap: "0.5rem", minWidth: "200px" }}>
                    <label style={{ display: "flex", alignItems: "flex-start", gap: "0.5rem", minWidth: "200px",whiteSpace: "nowrap", minWidth: "120px"}}>
                        <input
                        type="checkbox"
                        name="serviceType"
                        value={service}
                        checked={form.serviceType.includes(service)}
                        onChange={(e)=>serviceTypeHelper(e,service)}
                        />
                        {service.replace("_", " ").replace(/^\w/, (c) => c.toUpperCase())}
                    </label>

                    {form.serviceType.includes(service) && (
                        <input
                        type="text"
                        placeholder="Price/hr"
                        value={form.priceHour[serviceOptions.indexOf(service)] || ""}
                        onChange={(e)=>priceHelper(e,service)}
                        />
                    )}
                    </div>
                ))}
                </div>
            
            


            <button type="submit">Submit</button>
        </form>
        </div>
    );
}
export default RegisterForm;
