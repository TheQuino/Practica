package Ejercicio1;

import java.util.UUID;

public class CarRent extends TouristService
{
    //Definicion de atributos
    
    private double priceDay;

    private int daysCount;

    private Car car;

    

    public CarRent(UUID id, String company, double priceDay, int daysCount, Car car) 
    {
        super(id, company);
        
        this.priceDay = priceDay;
        
        this.daysCount = daysCount;
        
        this.car = car;
    }



    @Override
    public double calculatePrice() 
    {
        return this.priceDay * this.daysCount * this.car.getSeats();
    }
}
