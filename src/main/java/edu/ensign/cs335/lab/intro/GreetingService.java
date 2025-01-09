package edu.ensign.cs335.lab.intro;

/**
 * CS 335 - Intro Lab
 * Interface for functionality for a greeting service.
 */
public interface GreetingService {

    /**
     * Declares a method for generating greetings.
     * @param name the name of the user to greet
     * @return the greeting message
     * @throws IllegalArgumentException if the name is null or blank
     */
    String greet(String name);
}
