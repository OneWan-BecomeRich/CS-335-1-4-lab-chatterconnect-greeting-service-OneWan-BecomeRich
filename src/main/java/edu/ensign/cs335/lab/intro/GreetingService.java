package edu.ensign.cs335.lab.intro;

/**
 * CS 335 - Intro Lab
 * Interface for functionality for a greeting service.
 */
public interface GreetingService {

    /**
     * Declares a method for generating greetings.
     * @param name
     * @return
     */
    String greet(String name);
}