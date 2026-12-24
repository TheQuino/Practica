package domain;

import java.util.UUID;

public class Car implements Identifiable
{
    private String name;
    private String year;
    private double seats;
    private UUID id;

    public Car(UUID id, String name, String year, double seats)
    {
        this.id = id;
        this.name = name;
        this.year = year;
        this.seats = seats;
    }

    @Override
    public UUID getId()
    {
        return id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public String getYear()
    {
        return year;
    }

    public void setYear(String year)
    {
        this.year = year;
    }

    public double getSeats()
    {
        return seats;
    }

    public void setSeats(double seats)
    {
        this.seats = seats;
    }

    public void setId(UUID id)
    {
        this.id = id;
    }
}
