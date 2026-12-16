package org.example.securitydemo;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class SecurityDemoAppTest {
    @Test
    void servesSampleAndHealthRoutes() {
        assertEquals(200, SecurityDemoApp.statusFor("/"));
        assertEquals("Jenkins security automation sample", SecurityDemoApp.responseFor("/"));
        assertEquals(200, SecurityDemoApp.statusFor("/health"));
        assertEquals("ok", SecurityDemoApp.responseFor("/health"));
    }

    @Test
    void returnsNotFoundForUnknownRoutes() {
        assertEquals(404, SecurityDemoApp.statusFor("/missing"));
        assertEquals("not found", SecurityDemoApp.responseFor("/missing"));
    }
}
