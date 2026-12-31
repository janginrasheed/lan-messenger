package at.fhtw.lanmessenger.client;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

class LoginValidationTest {
    @Test
    void acceptsValidDefaultInput() {
        LoginController.LoginRequest request = LoginController.validateInput("Jangin", "127.0.0.1", "8080");

        assertEquals("Jangin", request.username());
        assertEquals("127.0.0.1", request.host());
        assertEquals(8080, request.port());
    }

    @Test
    void trimsWhitespaceAndAcceptsBoundaryPorts() {
        LoginController.LoginRequest minPort = LoginController.validateInput("  Jörgen.1_a-b  ", "  localhost  ", " 1 ");
        LoginController.LoginRequest maxPort = LoginController.validateInput("Ümit_ß", "192.168.1.10", "65535");

        assertEquals("Jörgen.1_a-b", minPort.username());
        assertEquals("localhost", minPort.host());
        assertEquals(1, minPort.port());
        assertEquals("Ümit_ß", maxPort.username());
        assertEquals(65535, maxPort.port());
    }

    @Test
    void rejectsInvalidUsernames() {
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput(null, "127.0.0.1", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("", "127.0.0.1", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("   ", "127.0.0.1", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("a".repeat(31), "127.0.0.1", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("john doe", "127.0.0.1", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("john,doe", "127.0.0.1", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("john/doe", "127.0.0.1", "8080"));
    }

    @Test
    void rejectsInvalidHosts() {
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", null, "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "   ", "8080"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "192.168.1. 1", "8080"));
    }

    @Test
    void rejectsInvalidPorts() {
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "127.0.0.1", null));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "127.0.0.1", ""));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "127.0.0.1", "abc"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "127.0.0.1", "0"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "127.0.0.1", "-1"));
        assertThrows(IllegalArgumentException.class, () -> LoginController.validateInput("Jangin", "127.0.0.1", "65536"));
    }
}
