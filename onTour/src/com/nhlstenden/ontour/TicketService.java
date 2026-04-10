package com.nhlstenden.ontour;

import java.time.LocalDate;

public class TicketService
{
    private TourManager tourManager;

    public TicketService(TourManager tourManager)
    {
        this.setTourManager(tourManager);
    }

    public TourManager getTourManager()
    {
        return this.tourManager;
    }

    public void setTourManager(TourManager tourManager)
    {
        if (tourManager == null)
        {
            throw new IllegalArgumentException("tourManager can not be null");
        }

        this.tourManager = tourManager;
    }

    public void sellTickets(String artistName, String venueName, LocalDate date,  int amountOfTickets)
    {
        Concert concert = this.getTourManager().getConcert(artistName, venueName, date);

        if (!this.isExistingConcert(concert))
        {
            throw new IllegalArgumentException("concert does not exist");
        }

        if (concert.hasOccured())
        {
            throw new IllegalArgumentException("concert has already occurred");
        }

        if (this.isSoldOut(amountOfTickets, concert))
        {
            throw new IllegalArgumentException("amount of tickets is more than venue capacity");
        }

        reserveTickets(amountOfTickets, concert);
    }

    private boolean isExistingConcert(Concert concert)
    {
        return concert != null;
    }

    public boolean isSoldOut(int amountOfTickets, Concert concert)
    {
        return concert.getAmountOfTicketsSold() + amountOfTickets > concert.getVenue().getMaxCapacity();
    }

    private void reserveTickets(int amountOfTickets, Concert concert)
    {
        for (int i = 0; i < amountOfTickets; i++)
        {
            Ticket ticket = new Ticket(concert);
            concert.addTicket(ticket);
        }
    }

    public int getTotalRevenueInEuro(String artistName)
    {
        return this.getTourManager().getTotalRevenueInEuros(artistName);
    }
}
