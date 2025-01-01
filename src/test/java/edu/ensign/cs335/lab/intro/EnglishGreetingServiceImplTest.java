package edu.ensign.cs335.lab.intro;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

/**
 * CS 335 - Intro Lab
 * Unit tests for testing the English implementation of the GreetingService.
 */
public class EnglishGreetingServiceImplTest extends Assertions {

    private GreetingService englishGreetingService;

    @BeforeEach
    public void setup() {
        this.englishGreetingService = new EnglishGreetingServiceImpl();
    }

    @Test
    public void testNullNameArgument() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> this.englishGreetingService.greet(null));
        assertEquals("The name argument cannot be blank nor null.", e.getMessage());
    }

    @Test
    public void testBlankNameArgument() {
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> this.englishGreetingService.greet("  "));
        assertEquals("The name argument cannot be blank nor null.", e.getMessage());
    }

    @Test
    public void testGreet() {

        String result = englishGreetingService.greet("John");
        assertEquals("Hello, John", result);
    }
}