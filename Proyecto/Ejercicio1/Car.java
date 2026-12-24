package Ejercicio1;

import java.util.UUID;

public class Car 
{
    //Definicion de atributos

    private String name;

    private String year;

    private double seats;

    private UUID id;

    //Definicion de constructor

    public Car (UUID id, String name, String year, double seats)
    {
        this.name = name;

        this.year = year;

        this.seats = seats;
    }

    //Definicion de metodos

    public double getSeats()
    {
        return this.seats;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public void setSeats(double seats) {
        this.seats = seats;
    }

    public UUID getId() {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    
    
}
