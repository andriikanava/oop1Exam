package com.nhlstenden.ontour;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class TourManager
{
    private String name;
    private int maxAmountOfArtists;
    private List<Artist> artists;
    private List<Venue> venues;
    private List<Concert> concerts;

    public TourManager(String name, int maxAmountOfArtists)
    {
        this.setName(name);
        this.setMaxAmountOfArtists(maxAmountOfArtists);
        this.setArtists(new ArrayList<>());
        this.setVenues(new ArrayList<>());
        this.setConcerts(new ArrayList<>());
    }

    public String getName()
    {
        return this.name;
    }

    public void setName(String name)
    {
        if (name == null || name.isBlank())
        {
            throw new IllegalArgumentException("name cannot be null or blank");
        }

        this.name = name;
    }

    public int getMaxAmountOfArtists()
    {
        return this.maxAmountOfArtists;
    }

    public void setMaxAmountOfArtists(int maxAmountOfArtists)
    {
        if (maxAmountOfArtists < 0)
        {
            throw new IllegalArgumentException("maxAmountOfArtists can not be less than zero");
        }

        this.maxAmountOfArtists = maxAmountOfArtists;
    }

    public List<Artist> getArtists()
    {
        return this.artists;
    }

    public void setArtists(List<Artist> artists)
    {
        for (Artist artist : artists)
        {
            if (artist == null)
            {
                throw new IllegalArgumentException("artists cannot be null");
            }
        }

        if (artists.size() > this.getMaxAmountOfArtists())
        {
            throw new IllegalArgumentException("tour manager reached max amount of artists");
        }

        this.artists = new ArrayList<>(artists);
    }

    public List<Venue> getVenues()
    {
        return this.venues;
    }

    public void setVenues(List<Venue> venues)
    {
        for (Venue venue : venues)
        {
            if (venue == null)
            {
                throw new IllegalArgumentException("venues cannot be null");
            }
        }

        this.venues = new ArrayList<>(venues);
    }

    public List<Concert> getConcerts()
    {
        return this.concerts;
    }

    public void setConcerts(List<Concert> concerts)
    {
        for (Concert concert : concerts)
        {
            if (concert == null)
            {
                throw new IllegalArgumentException("concerts cannot be null");
            }
        }

        this.concerts = new ArrayList<>(concerts);
    }

    public void addArtist(Artist artist)
    {
        if (artist == null)
        {
            throw new IllegalArgumentException("artist can not be null");
        }

        if (this.getArtists().size() >= this.getMaxAmountOfArtists())
        {
            throw new IllegalArgumentException("tour manager reached max amount of artists");
        }

        this.artists.add(artist);
    }

    public void addVenue(Venue venue)
    {
        if (venue == null)
        {
            throw new IllegalArgumentException("venue can not be null");
        }

        this.venues.add(venue);
    }

    public void addConcert(Concert concert)
    {
        if (concert == null)
        {
            throw new IllegalArgumentException("concert can not be null");
        }

        this.concerts.add(concert);
    }

    public void removeConcert(Concert concert)
    {
        if (!this.getConcerts().contains(concert))
        {
            throw new IllegalArgumentException("no such concert");
        }

        this.concerts.remove(concert);
    }

    public List<Concert> getConcertsByArtist(List<Concert> concerts, Artist artist)
    {
        List<Concert> filteredConcerts = new ArrayList<>();

        for (Concert concert : concerts)
        {
            if (concert.getArtist() == artist)
            {
                filteredConcerts.add(concert);
            }
        }

        return filteredConcerts;
    }

    private List<Concert> getConcertsByDate(List<Concert> concerts, LocalDate date)
    {
        List<Concert> filteredConcerts = new ArrayList<>();

        for (Concert concert : concerts)
        {
            if (concert.getDate().equals(date))
            {
                filteredConcerts.add(concert);
            }
        }

        return filteredConcerts;
    }

    private List<Concert> getConcertsByVenue(List<Concert> concerts, Venue venue)
    {
        List<Concert> filteredConcerts = new ArrayList<>();

        for (Concert concert : concerts)
        {
            if (concert.getVenue() == venue)
            {
                filteredConcerts.add(concert);
            }
        }

        return filteredConcerts;
    }

    public Artist getArtistByName(String name)
    {
        for (Artist artist : this.getArtists())
        {
            if (Objects.equals(artist.getName(), name))
            {
                return artist;
            }
        }

       throw new IllegalArgumentException("no such artist");
    }

    public Venue getVenueByName(String name)
    {
        for (Venue venue : this.getVenues())
        {
            if (Objects.equals(venue.getName(), name))
            {
                return venue;
            }
        }

       throw new IllegalArgumentException("no such venue");
    }

    public Concert getConcert(Artist artist, Venue venue, LocalDate date)
    {
        List<Concert> filteredList = new ArrayList<>();

        filteredList.addAll(getConcertsByArtist(this.getConcerts(), artist));
        filteredList.addAll(getConcertsByVenue(this.getConcerts(), venue));
        filteredList.addAll(getConcertsByDate(this.getConcerts(), date));

        if (filteredList.isEmpty())
        {
            return null;
        }

        return filteredList.getFirst();
    }

    public Concert getConcert(String artistName, String venueName, LocalDate date)
    {
        Artist artist = this.getArtistByName(artistName);
        Venue venue = this.getVenueByName(venueName);

        List<Concert> filteredByArtist = this.getConcertsByArtist(this.getConcerts(), artist);
        List<Concert> filteredByVenue = this.getConcertsByVenue(filteredByArtist, venue);
        List<Concert> filteredByDate = this.getConcertsByDate(filteredByVenue, date);

        if (filteredByDate.isEmpty())
        {
            return null;
        }

        return filteredByDate.getFirst();
    }

    public void scheduleConcert(String artistName, String venueName, LocalDate date)
    {
        Artist artist = this.getArtistByName(artistName);
        Venue venue = this.getVenueByName(venueName);
        Concert concert = new Concert(artist, venue, date);
        this.addConcert(concert);
    }

    private boolean hasShowOnDate(Artist artist, LocalDate date)
    {
        List<Concert> artistsConcerts = this.getConcertsByArtist(this.getConcerts(), artist);

        for (Concert concert : artistsConcerts)
        {
            if (concert.getDate().equals(date))
            {
                return true;
            }
        }

        return false;
    }

    private void removeCancelledConcerts()
    {
        List<Concert> concertsToRemove = this.getConcertsWithZeroTicketsSold(this.getConcerts());

        for (Concert concert : concertsToRemove)
        {
            this.removeConcert(concert);
        }
    }

    private List<Concert> getConcertsInFuture(List<Concert> concerts)
    {
        List<Concert> futureConcerts = new ArrayList<>();

        for (Concert concert : concerts)
        {
            if (!concert.hasOccured())
            {
                futureConcerts.add(concert);
            }
        }

        return futureConcerts;
    }

    private List<Concert> getConcertsWithZeroTicketsSold(List<Concert> concerts)
    {
        List<Concert> concertsWithZeroTicketsSold = new ArrayList<>();

        for (Concert concert : concerts)
        {
            if (concert.getAmountOfTicketsSold() == 0)
            {
                concertsWithZeroTicketsSold.add(concert);
            }
        }

        return concertsWithZeroTicketsSold;
    }

    public int getTotalRevenueInEuros(String artistName)
    {
        int totalRevenue = 0;
        Artist artist = this.getArtistByName(artistName);
        List<Concert> artistsConcerts = this.getConcertsByArtist(this.getConcerts(), artist);

        for (Concert concert : artistsConcerts)
        {
            totalRevenue += concert.getRevenueInEuro();
        }

        return totalRevenue;
    }
}
