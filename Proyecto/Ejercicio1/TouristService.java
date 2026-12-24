package Ejercicio1;

import java.util.UUID;

public abstract class TouristService implements Identifiable
{
    private UUID id;

    private String company;

    public TouristService(UUID id, String company) 
    {
        this.id = id;

        this.company = company;
    }

    @Override
    public UUID getId() 
    {
        return this.id;
    }

    public abstract double calculatePrice();

    public void setId(UUID id) {
        this.id = id;
    }

    public String getCompany() {
        return company;
    }

    public void setCompany(String company) {
        this.company = company;
    }

    

}