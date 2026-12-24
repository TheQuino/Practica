package DTOs;

import Ejercicio2.User;
import Ejercicio2.TouristService;
import java.time.Instant;

//De Main hacia ReservationService

public class ReservationRequestDto 
{
    private final User owner;
    
    private final TouristService service;
    
    private final Instant date;

    public ReservationRequestDto(User owner, TouristService service, Instant date) 
    {
        this.owner = owner;
    
        this.service = service;
    
        this.date = date;
    }

    public User getOwner() 
    { 
        return owner; 
    }
    public TouristService getService() 
    { 
        return service; 
    }
    public Instant getDate() 
    { 
        return date; 
    }
}