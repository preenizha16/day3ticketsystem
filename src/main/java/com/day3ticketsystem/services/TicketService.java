package com.day3ticketsystem.services;

import java.util.ArrayList;
import java.util.List;

import com.day3ticketsystem.models.Ticket;

public class TicketService {

    private List<Ticket> tickets = new ArrayList<>();

    public void addTicket(Ticket ticket) {
        tickets.add(ticket);
    }

    public void displayTickets() {

        if (tickets.isEmpty()) {
            System.out.println("No tickets available.");
            return;
        }

        for (Ticket ticket : tickets) {
            System.out.println(ticket);
        }
    }
}
