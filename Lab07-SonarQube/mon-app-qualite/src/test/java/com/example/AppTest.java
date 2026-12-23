package com.example;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class AppTest {
    @Test
    public void shouldSayHello() {
        assertTrue(true);
        assertEquals("Bonjour", App.getGreeting());
    }

    @Test
    public void shouldRunMainWithoutError() {
        App.main(new String[]{});
    }
}
