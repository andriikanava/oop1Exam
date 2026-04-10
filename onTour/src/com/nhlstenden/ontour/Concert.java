package com.nhlstenden.ontour;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class Concert
{
    private final static int DEFAULT_TICKET_PRICE_IN_EUROS = 50;
    private final static int MINIMUM_PRICE = 1;
    private Artist artist;
    private Venue venue;
    private LocalDate date;
    private List<Ticket> soldTickets;
    private int priceInEuro;

    public Concert(Artist artist, Venue venue, LocalDate date)
    {
        this.setArtist(artist);
        this.setVenue(venue);
        this.setDate(date);
        this.setSoldTickets(new ArrayList<>());
        this.setPriceInEuro(DEFAULT_TICKET_PRICE_IN_EUROS);
    }

    public Artist getArtist()
    {
        return this.artist;
    }

    public void setArtist(Artist artist)
    {
        this.artist = artist;
    }

    public Venue getVenue()
    {
        return this.venue;
    }

    public void setVenue(Venue venue)
    {
        this.venue = venue;
    }

    public LocalDate getDate()
    {
        return this.date;
    }

    public void setDate(LocalDate date)
    {
        if (date == null)
        {
            throw new IllegalArgumentException("date cannot be null");
        }

        this.date = date;
    }

    public List<Ticket> getSoldTickets()
    {
        return this.soldTickets;
    }

    public void setSoldTickets(List<Ticket> soldTickets)
    {
        for (Ticket soldTicket : soldTickets)
        {
            if (soldTicket == null)
            {
                throw new IllegalArgumentException("soldTicket cannot be null");
            }
        }

        this.soldTickets = new ArrayList<>(soldTickets);
    }

    public int getPriceInEuro()
    {
        return this.priceInEuro;
    }

    public void setPriceInEuro(int priceInEuro)
    {
        if (priceInEuro <= 0)
        {
            throw new IllegalArgumentException("price must be grater than zero");
        }

        if (priceInEuro < MINIMUM_PRICE)
        {
            throw new IllegalArgumentException("price can not be less than minimum");
        }

        this.priceInEuro = priceInEuro;
    }

    public void addTicket(Ticket ticket)
    {
        if (ticket == null)
        {
            throw new IllegalArgumentException("ticket can not be null");
        }

        this.soldTickets.add(ticket);
    }

    public void removeTicket(Ticket ticket)
    {
        if (!this.getSoldTickets().contains(ticket))
        {
            throw new IllegalArgumentException("no such ticket to remove");
        }

        this.soldTickets.remove(ticket);
    }

    public boolean hasOccured()
    {
        return this.getDate().isBefore(LocalDate.now());
    }

    public int getAmountOfTicketsSold()
    {
        return this.getSoldTickets().size();
    }

    public int getRevenueInEuro()
    {
        return this.getAmountOfTicketsSold() * this.getPriceInEuro();
    }

    public boolean isSoldOut()
    {
        return this.getAmountOfTicketsSold() >= this.getVenue().getMaxCapacity();
    }
}
