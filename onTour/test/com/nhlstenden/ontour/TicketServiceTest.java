package com.nhlstenden.ontour;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;

class TicketServiceTest
{
    private TicketService ticketService;
    private TourManager tourManager;
    private Concert concert;
    private Concert concert1;

    @BeforeEach
    void setUp()
    {
        this.tourManager = new TourManager("Test", 5);
        this.ticketService = new TicketService(tourManager);
        Artist artist = new Artist("Artist", "Grange");
        this.tourManager.addArtist(artist);
        Venue venue = new Venue("Venue", "Odesa", 123);
        this.tourManager.addVenue(venue);
        this.concert = new Concert(artist, venue, LocalDate.now().plusMonths(1));
        this.concert1 = new Concert(artist, venue, LocalDate.now().plusMonths(3));
    }

    @Test
    void getTotalRevenueInEuro_artistDoesNotExist_IllegalArgumentException()
    {
        assertThrows(IllegalArgumentException.class, () -> {
            this.ticketService.getTotalRevenueInEuro("Non existing artist");
        });
    }

    @Test
    void getTotalRevenueInEuro_artistWithNoConcerts_zero()
    {
        assertEquals(0, this.ticketService.getTotalRevenueInEuro("Artist"));
    }

    @Test
    void getTotalRevenueInEuro_artistWithOneConcertNoTickets_zero()
    {
        this.tourManager.addConcert(this.concert);
        assertEquals(0, this.ticketService.getTotalRevenueInEuro("Artist"));
    }

    @Test
    void getTotalRevenueInEuro_artistWithOneConcertMultipleTickets_ticketPriceMultipliedByAmountOfTickets()
    {
        this.tourManager.addConcert(this.concert);
        this.ticketService.sellTickets("Artist", "Venue", LocalDate.now().plusMonths(1), 5);

        assertEquals(250, this.ticketService.getTotalRevenueInEuro("Artist"));
    }

    @Test
    void getTotalRevenueInEuro_artistWithMultipleConcertsMultipleTicketsSold_SumOfTicketPriceMultipliedByAmountOfTicketsForEachConcert()
    {
        this.tourManager.addConcert(this.concert);
        this.tourManager.addConcert(this.concert1);

        this.ticketService.sellTickets("Artist", "Venue", LocalDate.now().plusMonths(1), 5);
        this.ticketService.sellTickets("Artist", "Venue", LocalDate.now().plusMonths(3), 10);

        assertEquals(750, this.ticketService.getTotalRevenueInEuro("Artist"));
    }
}