package at.fhtw.lanmessenger;

import at.fhtw.lanmessenger.network.NetworkException;
import at.fhtw.lanmessenger.utils.FileStorageException;
import org.junit.jupiter.api.Test;

import java.io.IOException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNull;
import static org.junit.jupiter.api.Assertions.assertSame;

class ExceptionTest {
    @Test
    void networkExceptionStoresMessage() {
        NetworkException exception = new NetworkException("Connection refused");

        assertEquals("Connection refused", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void networkExceptionStoresMessageAndCause() {
        IOException cause = new IOException("Socket closed");
        NetworkException exception = new NetworkException("Failed to send message", cause);

        assertEquals("Failed to send message", exception.getMessage());
        assertSame(cause, exception.getCause());
    }

    @Test
    void fileStorageExceptionStoresMessage() {
        FileStorageException exception = new FileStorageException("Cannot read chat log");

        assertEquals("Cannot read chat log", exception.getMessage());
        assertNull(exception.getCause());
    }

    @Test
    void fileStorageExceptionStoresMessageAndCause() {
        IOException cause = new IOException("Disk full");
        FileStorageException exception = new FileStorageException("Failed to save chat log", cause);

        assertEquals("Failed to save chat log", exception.getMessage());
        assertSame(cause, exception.getCause());
    }
}
