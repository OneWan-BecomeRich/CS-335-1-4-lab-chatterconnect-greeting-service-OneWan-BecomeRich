package edu.ensign.cs335.lab.intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * CS 335 - Intro Lab
 * Unit tests for testing the Spanish implementation of the GreetingService.
 */
public class SpanishGreetingServiceImplTest extends Assertions {

    private GreetingService spanishGreetingService;

    @BeforeEach
    public void setup() {
        this.spanishGreetingService = new SpanishGreetingServiceImpl();
    }

    @Test
    public void testNullNameArgument() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> this.spanishGreetingService.greet(null));
        assertEquals("El argumento del nombre no puede estar en blanco ni nulo.", e.getMessage());
    }

    @Test
    public void testBlankNameArgument() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> this.spanishGreetingService.greet(""));
        assertEquals("El argumento del nombre no puede estar en blanco ni nulo.", e.getMessage());
    }

    @Test
    public void testGreet() {

        String result = spanishGreetingService.greet("Juan");
        assertEquals("Hola, Juan", result);
    }
}