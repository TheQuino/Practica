package domain;

import java.util.UUID;

public class Aircraft implements Identifiable
{
    private String name;

    private Double litersPerKm;

    private UUID id;

    public Aircraft(UUID id, String name, Double litersPerKm)
    {
        this.id = id;
        this.name = name;
        this.litersPerKm = litersPerKm;
    }

    @Override
    public UUID getId()
    {
        return this.id;
    }

    public String getName()
    {
        return name;
    }

    public void setName(String name)
    {
        this.name = name;
    }

    public Double getLitersPerKm()
    {
        return litersPerKm;
    }

    public void setLitersPerKm(Double litersPerKm)
    {
        this.litersPerKm = litersPerKm;
    }

    public void setId(UUID id)
    {
        this.id = id;
    }
}
