package DTOs;

import java.util.UUID;

//De ReservationService hacia Main

public class ReservationResponseDto 
{
    private final UUID reservationId;

    public ReservationResponseDto(UUID reservationId) 
    {
        this.reservationId = reservationId;
    }

    public UUID getReservationId() 
    { 
        return reservationId; 
    }
}