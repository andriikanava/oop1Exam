package com.nhlstenden.ontour;

public class Ticket
{
    private String code;

    public Ticket(Concert concert)
    {
        this.code = concert.getArtist().getName() + " - " + concert.getVenue().getName() + " - " + concert.getDate().toString();
    }

    public String getCode()
    {
        return this.code;
    }
}
