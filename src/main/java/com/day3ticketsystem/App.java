package com.day3ticketsystem;

import java.util.Scanner;

import com.day3ticketsystem.exceptions.InvalidAgeException;
import com.day3ticketsystem.exceptions.InvalidTitleException;
import com.day3ticketsystem.models.Ticket;
import com.day3ticketsystem.models.User;
import com.day3ticketsystem.services.LoggerService;
import com.day3ticketsystem.services.TicketService;

public class App {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);
        TicketService ticketService = new TicketService();

        int choice;

        do {

            System.out.println("\n===== Ticket Menu =====");
            System.out.println("1. Add Ticket");
            System.out.println("2. List Tickets");
            System.out.println("3. Exit");
            System.out.print("Enter choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:

                    try {

                        System.out.print("Enter Username: ");
                        String username = scanner.nextLine();

                        System.out.print("Enter Age: ");
                        int age = scanner.nextInt();
                        scanner.nextLine();

                        if (age < 18) {
                            throw new InvalidAgeException("Age must be 18 or above.");
                        }

                        System.out.print("Enter Ticket ID: ");
                        int ticketId = scanner.nextInt();
                        scanner.nextLine();

                        System.out.print("Enter Ticket Title: ");
                        String title = scanner.nextLine();

                        if (title == null || title.trim().isEmpty()) {
                            throw new InvalidTitleException("Ticket title cannot be empty.");
                        }

                        User user = new User(username, age);
                        Ticket ticket = new Ticket(ticketId, title, user);

                        ticketService.addTicket(ticket);

                        System.out.println("Ticket added successfully!");

                    } catch (InvalidAgeException | InvalidTitleException e) {

                        System.out.println("Error: " + e.getMessage());

                        LoggerService.logError(e.getMessage());

                    } catch (Exception e) {

                        System.out.println("Invalid input!");

                        LoggerService.logError(e.getMessage());

                        scanner.nextLine();
                    }

                    break;

                case 2:
                    ticketService.displayTickets();
                    break;

                case 3:
                    System.out.println("Exiting application...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }

        } while (choice != 3);

        scanner.close();
    }
}