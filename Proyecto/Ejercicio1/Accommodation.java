package Ejercicio1;

import java.util.UUID;

public class Accommodation extends TouristService
{
    private Double pricePerNiht;

    private Location location;

    private int guestCount;

    private int nightCount;

    public Accommodation(UUID id, String company, Double pricePerNiht, Location location, int guestCount, int nightCount) 
    {
        // se usa para invocar al constructor de la clase padre

        //  y delegarle la inicialización de los atributos heredados.

        super(id, company);
        
        this.pricePerNiht = pricePerNiht;
        
        this.location = location;
        
        this.guestCount = guestCount;
        
        this.nightCount = nightCount;
    }

    @Override 
    
    public double calculatePrice()
    {
        return this.pricePerNiht * (double) this.nightCount;
    }

    public Double getPricePerNiht() {
        return pricePerNiht;
    }

    public void setPricePerNiht(Double pricePerNiht) {
        this.pricePerNiht = pricePerNiht;
    }

    public Location getLocation() {
        return location;
    }

    public void setLocation(Location location) {
        this.location = location;
    }

    public int getGuestCount() {
        return guestCount;
    }

    public void setGuestCount(int guestCount) {
        this.guestCount = guestCount;
    }

    public int getNightCount() {
        return nightCount;
    }

    public void setNightCount(int nightCount) {
        this.nightCount = nightCount;
    }

    

    
}
