
package org.example.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class AuthServiceTest {

    private final AuthService authService = new AuthService();

    @Test
    void registerRejectsEmptyEmail() {
        assertThrows(IllegalArgumentException.class,
                () -> authService.register("", "TestPassword"));
    }

    @Test
    void registerRejectsShortPassword() {
        assertThrows(IllegalArgumentException.class,
                () -> authService.register("test@test.com", "123"));
    }

    @Test
    void loginReturnsNullWhenCredentialsAreNull() {
        assertNull(authService.login(null, null));
    }
}
