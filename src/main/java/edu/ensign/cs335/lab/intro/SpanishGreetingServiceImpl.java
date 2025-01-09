package edu.ensign.cs335.lab.intro;

/**
 * Name:
 * Class: CS335
 * Implementation of the GreetingService interface for the Spanish language.
 */
public class SpanishGreetingServiceImpl implements GreetingService {

    @Override
    public String greet(String name) {
        // TODO Implement this method
        if (name == null || name.trim().isEmpty()) {
            throw new IllegalArgumentException("El argumento del nombre no puede estar en blanco ni nulo.");
        }

        return "Hola, " + name;
    }
}