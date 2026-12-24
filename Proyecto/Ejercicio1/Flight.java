package Ejercicio1;

import java.util.UUID;

public class Flight extends TouristService
{
    private String number;

    private Aircraft aircraft;

    private Location departureInfo;

    private Location arrivalInfo;

    private double length;

    public Flight(UUID id, String company, String number, Aircraft aircraft, Location departureInfo, Location arrivalInfo, double length) 
    {
        super(id, company);

        this.number = number;
        
        this.aircraft = aircraft;
        
        this.departureInfo = departureInfo;
        
        this.arrivalInfo = arrivalInfo;
        
        this.length = length;
    }

    @Override 

    public double calculatePrice()
    {
        return this.length;
    }

    public String getNumber() {
        return number;
    }

    public void setNumber(String number) {
        this.number = number;
    }

    public Aircraft getAircraft() {
        return aircraft;
    }

    public void setAircraft(Aircraft aircraft) {
        this.aircraft = aircraft;
    }

    public Location getDepartureInfo() {
        return departureInfo;
    }

    public void setDepartureInfo(Location departureInfo) {
        this.departureInfo = departureInfo;
    }

    public Location getArrivalInfo() {
        return arrivalInfo;
    }

    public void setArrivalInfo(Location arrivalInfo) {
        this.arrivalInfo = arrivalInfo;
    }

    public double getLength() {
        return length;
    }

    public void setLength(double length) {
        this.length = length;
    }

    
    
}