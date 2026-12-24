package repository.dao;
import domain.Reservation;
import domain.User;
import exception.DataAccessException;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
public class ReservationDaoFileImpl implements ReservationDao
{
    //Patron SINGLETON
    private static ReservationDaoFileImpl instance; // Instancia única de la clase (Singleton)

    private ReservationDaoFileImpl() // Constructor privado para evitar instanciación externa
    {

    }

    // 2. Método global de acceso para obtener la instancia de la clase (Singleton)
    public static synchronized ReservationDaoFileImpl getInstance() 
    {
        if (instance == null) 
        {
            instance = new ReservationDaoFileImpl();
        }

        return instance;
    }

    //Patron DAO
    private final File file = new File("reservations.csv");

    //refenimos el metodo nuevo del 7 findbyusername

    @Override
    public List<Reservation> findByUser(User user) 
    {
        return new ArrayList<>();
    }
    
    @Override
    public void save(Reservation reservation)
     {
        // Modo append (true) para no pisar el archivo existente y sus datos 
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(file.getPath(), true))) 
        {
            String line = String.format("%s, %s, %s, %s", // mantener el mismo orden de los atributos que en el constructor de Reservation
                reservation.getId(),
                reservation.getService().getId(),
                reservation.getOwner().getId(),
                reservation.getDate()
            );
            writer.write(line);
            writer.newLine(); // Agregar una nueva línea después de cada reserva
        } catch (IOException e) 
        {
            throw new DataAccessException("Error al guardar la reserva en el archivo CSV", e);
        }
    }
}