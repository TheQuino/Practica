package repository.dao;

import java.util.List;

import domain.Reservation;
import domain.User;

public interface ReservationDao 
{
    void save(Reservation reservation); 

    List<Reservation> findByUser(User user);
}

// Recordemos que esta clase es la que se encarga de la persistencia de los datos, es decir, de guardar y recuperar las reservas de la base de datos.
// Cada clase DAO debe encargarse del almacenamiento y recuperación de un solo tipo de objeto.
