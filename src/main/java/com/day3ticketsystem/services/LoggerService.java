package com.day3ticketsystem.services;



import java.io.FileWriter;
import java.io.IOException;

public class LoggerService {

    public static void logError(String message) {

        try (FileWriter writer = new FileWriter("error.log", true)) {

            writer.write(message + System.lineSeparator());

        } catch (IOException e) {
            System.out.println("Failed to write log.");
        }
    }
}