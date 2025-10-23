import { Navbar, Nav, Container } from "react-bootstrap";

export default function DashboardLayout({ title, children }) {
    const username = localStorage.getItem("username") || "User";

    const handleLogout = () => {
        localStorage.clear();
        window.location.href = "/login";
    };

    return (
        <div className="min-vh-100 bg-light">
            <Navbar bg="dark" variant="dark" expand="lg" className="px-4 shadow-sm">
                <Navbar.Brand href="/">HomeServices</Navbar.Brand>
                <Nav className="ms-auto">
                    <Nav.Link disabled>{username}</Nav.Link>
                    <Nav.Link onClick={handleLogout}>Logout</Nav.Link>
                </Nav>
            </Navbar>

            <Container fluid className="p-4">
                {title ? <h3 className="mb-4 fw-bold">{title}</h3> : null}
                {children}
            </Container>
        </div>
    );
}
