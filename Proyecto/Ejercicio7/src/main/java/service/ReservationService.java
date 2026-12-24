package service;
import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

import domain.TouristService;
import domain.User;
import domain.Reservation;
import dto.ReservationRequestDto;
import dto.ReservationResponseDto;
import repository.dao.ReservationDao;

public class ReservationService 
{
    private final ReservationDao reservationDao;

    public ReservationService(ReservationDao reservationDao) 
    {
        this.reservationDao = reservationDao;
    }

    //Primer metodo donde tomamos toda la reservacion y la guardamos en el archivo CSV a través del DAO

    public Reservation createReservation(User owner, TouristService service, Instant date)
    {
        if (date.isBefore(Instant.now())) // Verificamos que la fecha de la reserva sea posterior a la fecha actual
        {
            throw new IllegalArgumentException("La fecha de reserva debe ser posterior a la fecha actual.");
        }

        Reservation reservation = new Reservation.Builder() //usamos el patrón Builder para crear la reserva
            .setId(UUID.randomUUID())
            .setOwner(owner)
            .setService(service)
            .setDate(date)
            .build();

        reservationDao.save(reservation); // Guardamos la reserva en el archivo CSV a través del DAO

        return reservation;
    }

    /* 1. Los Errores de Infraestructura (DAO) vs. Las Reglas de Negocio (Service)En la Capa DAO (Lo que hiciste antes):
    El DAO solo sabe hablar con el almacenamiento (el archivo .csv o .txt).   
    Sus errores son de Infraestructura / Persistencia: Si el archivo no existe, si no hay espacio en el disco o si falló la lectura/escritura física.
    Su respuesta: Cuando la infraestructura falla, el DAO captura esa IOException y lanza DataAccessException. El DAO no toma decisiones, solo avisa que la fuente de datos falló. 
    
    En la Capa Service (Punto 5):El Servicio no sabe cómo se guarda un archivo ni escribe código de discos. El Servicio es el cerebro que aplica las reglas del negocio de la empresa de turismo.
    Sus errores son Reglas del Negocio:"¿El usuario existe?" Si el DAO dice "no lo encontré", para el DAO no es un error (simplemente devolvió Optional.empty()).
    Pero para el negocio sí es un problema, por lo que el UserService decide lanzar UserNotFoundException.   
    "¿La fecha de reserva es válida?" Al DAO no le importa si querés reservar para el año pasado o para mañana; él solo guarda el texto. 
    Pero el ReservationService aplica la regla de negocio: valida que la fecha sea posterior a hoy.    
    */
    //En resumen: El DAO se encarga de GUARDAR/LEER los datos[cite: 1], mientras que el Service se encarga de VALIDAR Y APLICAR LAS REGLAS del negocio antes de guardar[cite: 2].


    //Ahora implementamos un método que recibe un DTO de solicitud y devuelve un DTO de respuesta, encapsulando la lógica de creación de reservas.
    
    // Cambiamos los parámetros por el Request DTO y el tipo de retorno por el Response DTO
    public ReservationResponseDto createReservation(ReservationRequestDto requestDto) 
    {
        // 1. Validamos usando los datos que vienen ADENTRO del DTO
        if (requestDto.getDate().isBefore(Instant.now())) 
        {
            throw new IllegalArgumentException("La fecha de reserva debe ser posterior a la fecha actual.");
        }

        // 2. Extraemos los campos del DTO para pasárselos al Builder
        Reservation reservation = new Reservation.Builder()
                .setId(UUID.randomUUID())
                .setOwner(requestDto.getOwner())
                .setService(requestDto.getService())
                .setDate(requestDto.getDate())
                .build();

        // 3. Persistimos la reserva mediante el DAO
        reservationDao.save(reservation);

        // 4. Devolvemos únicamente el DTO de respuesta con el ID generado
        return new ReservationResponseDto(reservation.getId());
    } 

    /* 
        El servicio:
        Recibe el ReservationRequestDto desde el Main. 
        Extrae la fecha para validar que sea futura. 
        Pasa los datos al Builder para instanciar la entidad real Reservation.
        Le pide al DAO que guarde la entidad en el archivo.   
        Empaqueta el ID en un ReservationResponseDto y se lo devuelve al Main.
    */

    public List<ReservationResponseDto> getReservationsByUser(User user) {
        List<Reservation> reservations = reservationDao.findByUser(user);
        List<ReservationResponseDto> responseList = new ArrayList<>();

        for (Reservation reservation : reservations) {
            responseList.add(new ReservationResponseDto(reservation.getId()));
        }

        return responseList;
    }
}
