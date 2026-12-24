package repository.dao;

import domain.Reservation;
import domain.User;

import java.util.ArrayList;
import java.util.List;

public class ReservationDaoMemoryImpl implements ReservationDao 
{
    
    // 1. Instancia única para el patrón Singleton
    private static ReservationDaoMemoryImpl instance;
    
    // 2. Estructura de datos en memoria para almacenar las reservas
    private final List<Reservation> reservations;

    // Constructor privado (Singleton)
    private ReservationDaoMemoryImpl() 
    {
        this.reservations = new ArrayList<>();
    }

    // Método global de acceso al Singleton
    public static synchronized ReservationDaoMemoryImpl getInstance() 
    {
        if (instance == null) 
        {
            instance = new ReservationDaoMemoryImpl();
        }
        return instance;
    }

    @Override
    public List<Reservation> findByUser(User user) 
    {
        return new ArrayList<>();
    }

    // 3. Implementación del método save de la interfaz ReservationDao
    @Override
    public void save(Reservation reservation) 
    {
        if (reservation == null) 
        {
            throw new IllegalArgumentException("La reserva no puede ser nula");
        }

        this.reservations.add(reservation);
        
        System.out.println("[MEMORIA] Reserva guardada con éxito en la lista. Total guardadas: " + reservations.size());
    }
}