package edu.ensign.cs335.lab.intro;

/**
 * Name:
 * Class: CS335
 * Implementation of the GreetingService interface for the English language.
 */





public final class EnglishGreetingServiceImpl implements GreetingService {

    /**
     * Declares a method for generating greetings.
     * @param name the name of the user to greet
     * @return the greeting message
     * @throws IllegalArgumentException if the name is null or blank
     */


    @Override
    public String greet(final String name) {
        // TODO Implement this method
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("The name argument cannot be blank nor null.");
        }

        return "Hello, " + name;
    }
}
