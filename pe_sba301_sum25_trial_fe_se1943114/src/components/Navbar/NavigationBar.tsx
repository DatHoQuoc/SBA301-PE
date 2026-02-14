import { useState } from "react";
import { useAuth } from "../../contexts";
import { Button, Container, Nav, Navbar, NavDropdown } from "react-bootstrap";
import { Link } from "react-router-dom";
import { LoginnDialog } from "../Login";

export const NavigationBar: React.FC = () => {
    const [showLoginModal, setShowLoginModal] = useState(false);
    const { isAuthenticated, user, logout, isAdmin } = useAuth();

    return (
        <>
            <Navbar bg="dark" variant="dark" expand="lg">
                <Container>
                    <Navbar.Brand>Ho Quoc Dat SBA301 - PE Summer 25</Navbar.Brand>
                    <Navbar.Toggle aria-controls="basic-navbar-nav" />
                    <Navbar.Collapse id="basic-navbar-nav">
                        <Nav className="me-auto">
                            <Nav.Link as={Link} to="/">Home</Nav.Link>
                            <NavDropdown title="Blind Boxes Management" id="basic-nav-dropdown">
                                <NavDropdown.Item as={Link} to="/blindboxes">List all items</NavDropdown.Item>
                                {isAdmin && (
                                    <NavDropdown.Item as={Link} to="/blindboxes/create">Create a new blind box</NavDropdown.Item>
                                )}
                            </NavDropdown>
                        </Nav>
                        <Nav>
                            {isAuthenticated ? (
                                <>
                                    <Navbar.Text className="me-3">
                                        Welcome, {user?.username}
                                    </Navbar.Text>
                                    <Button variant="outline-light" onClick={logout}>
                                        Logout
                                    </Button>
                                </>
                            ) : (
                                <Button variant="outline-light" onClick={() => setShowLoginModal(true)}>
                                    Login
                                </Button>
                            )}
                        </Nav>
                    </Navbar.Collapse>
                </Container>
            </Navbar>

            <LoginnDialog show={showLoginModal} onHide={() => setShowLoginModal(false)} />
        </>
    )
}