package edu.pitt.se;

public class PhysicianNotesStrategy implements DataProcessingStrategy {
    @Override
    public String process(String input) {
        String result = input;
        result = result.replace(" uhm", "");
        result = result.replace(" basically", "");
        result = result.replace("pt", "patient");
        result = result.replace("bp", "blood pressure");
        return "[NOTES] " + result;
    }
}
