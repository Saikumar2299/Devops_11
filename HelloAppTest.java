
package com.example.app;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

public class HelloAppTest {
    @Test
    void greet_returns_expected_message() {
        String actual = HelloApp.greet("Sai");
        assertEquals("Hello, Sai! Welcome to Java + DevOps.", actual);
    }
}
