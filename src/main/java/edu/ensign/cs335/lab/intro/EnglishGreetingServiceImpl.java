package edu.ensign.cs335.lab.intro;

/**
 * Name:
 * Class: CS335
 * Implementation of the GreetingService interface for the English language.
 */
public class EnglishGreetingServiceImpl implements GreetingService {

    @Override
    public String greet(String name) {
        // TODO Implement this method
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The name argument cannot be blank nor null.");
        }

        return "Hello, " + name;
    }
}