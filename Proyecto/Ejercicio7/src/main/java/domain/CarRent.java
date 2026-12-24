package domain;

import java.util.UUID;

public class CarRent extends TouristService
{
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
        return priceDay * daysCount * car.getSeats();
    }

    public double getPriceDay()
    {
        return priceDay;
    }

    public void setPriceDay(double priceDay)
    {
        this.priceDay = priceDay;
    }

    public int getDaysCount()
    {
        return daysCount;
    }

    public void setDaysCount(int daysCount)
    {
        this.daysCount = daysCount;
    }

    public Car getCar()
    {
        return car;
    }

    public void setCar(Car car)
    {
        this.car = car;
    }
}
