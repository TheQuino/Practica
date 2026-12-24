import domain.Aircraft;
import domain.Flight;
import domain.Location;
import domain.User;
import dto.ReservationRequestDto;
import dto.ReservationResponseDto;
import exception.UserNotFoundException;
import repository.dao.ReservationDao;
import repository.dao.ReservationDaoFileImpl;
import repository.dao.UserDao;
import repository.dao.UserDaoFileImpl;
import service.UserService;
import service.ReservationService;

import java.time.Instant;
import java.util.Scanner;
import java.util.UUID;

public class MainClase3 
{
    public static void main(String[] args) 
    {
        try {
            // 1. Obtener las instancias de los DAOs mediante Singleton (Punto 3)[cite: 2]
            UserDao userDao = UserDaoFileImpl.getInstance();

            ReservationDao reservationDao = ReservationDaoFileImpl.getInstance();

            // 2. Construir los servicios inyectando los DAOs (Punto 5)[cite: 2]
            UserService userService = new UserService(userDao);
            
            ReservationService reservationService = new ReservationService(reservationDao);

            // 3. Crear los objetos de prueba Flight y Aircraft (Punto 6.a)[cite: 2]
            Aircraft aircraft = new Aircraft(UUID.randomUUID(), "Boeing 747", 400.0);

            Location departureLocation = new Location(UUID.randomUUID(), "Argentina", "Buenos Aires", "Aeropuerto");
            Location arrivalLocation = new Location(UUID.randomUUID(), "Brasil", "Rio de Janeiro", "Aeropuerto");
            Flight flight = new Flight(UUID.randomUUID(), "Aerolíneas", "FL123", aircraft, departureLocation, arrivalLocation, 1150.0);

            Scanner teclado = new Scanner(System.in);

            // 4. Solicitar usuario por consola y buscarlo mediante UserService (Punto 6.b)[cite: 2]
            System.out.println("Introduzca el nombre del usuario:");

            String username = teclado.nextLine();

            // Si no existe, userService lanza UserNotFoundException (Punto 5.a)[cite: 2]
            User owner = userService.getUserByUsername(username);

            // 5. Consultar al usuario si desea reservar el vuelo (Punto 6.c)[cite: 2]
            System.out.println("¿Desea reservar el vuelo?");

            String respuesta = teclado.nextLine();

            if ("si".equalsIgnoreCase(respuesta)) 
            {
                // 1. Armamos el DTO de entrada con los datos del Main
                ReservationRequestDto requestDto = new ReservationRequestDto( owner, flight, Instant.now().plusSeconds(3600));

                // 2. Enviamos el DTO al servicio y recibimos la respuesta
                ReservationResponseDto responseDto = reservationService.createReservation(requestDto);

                // 3. Leemos el ID desde el DTO devuelto
                System.out.println("Reserva guardada con éxito. ID: " + responseDto.getReservationId());

                /*
                El enfoque del DTO tiene como ventaja:

                Seguridad y ocultamiento: Evitás exponer la estructura interna de las entidades de dominio hacia la interfaz de usuario.
                Encapsulamiento de parámetros: Si en el futuro una reserva necesita 5 datos más para crearse, solo agregás esos campos al ReservationRequestDto sin romper las firmas de los métodos del servicio.
                Optimización de transferencia: Solo se envían los atributos estrictamente necesarios en cada operación.
                
                */
            }
            else
            {
                System.out.println("Operación cancelada");
            }

            teclado.close();

        } 
        catch (UserNotFoundException e) 
        {
            // Requerimiento Punto 6: Imprimir si no encuentra el usuario[cite: 2]
            System.out.println("Usuario no encontrado");
        } 
        catch (Exception e) 
        {
            // Requerimiento Punto 6: Ante cualquier error inesperado[cite: 2]
            System.out.println("Error en el sistema: " + e.getMessage());
        }
    }

    /*
        7)
        a. Comparación de responsabilidades: MainClase2 vs. MainClase3

        En la MainClase2 (diseño anterior):La clase Main tenía demasiadas responsabilidades (God Class o clase Dios):
        abría y leía archivos directamente, parseaba strings, contenía las validaciones de negocio (fechas, usuario inexistente)
        y además interactuaba con el usuario por consola.   No existía encapsulamiento ni capas: cualquier cambio en el formato del archivo .csv
        rompía la lógica de la consola y la validación del negocio. 

        En la MainClase3 (diseño actual con patrones):Separación estricta de responsabilidades (SoC): 
        Cada componente hace una sola cosa bien.   Main: Solo lee la consola y muestra respuestas al usuario. 
        DTOs: Transportan los datos entre capas de forma segura sin exponer las entidades internas.
        Services: Aplican las reglas de negocio y validaciones.
        DAOs: Manejan la infraestructura de persistencia (archivos).   
        Encapsulamiento y límites claros: Las capas internas no saben cómo se ingresan los datos en la pantalla, 
        y la pantalla no sabe cómo ni dónde se guardan las reservas en el disco. 

        b. ¿Qué ventajas brinda esto si se quisiera pasar de un archivo CSV a una base de datos PostgreSQL/MySQL?
        Principio de Inversión de Dependencias (DIP - SOLID): El módulo de alto nivel (Service) no depende de los detalles
        de bajo nivel (archivos o SQL), sino de una abstracción (Interfaz DAO).   
        Impacto cero en el código de negocio: Si mañana querés guardar en una base de datos relational, 
        creás una nueva clase ReservationDaoDatabaseImpl implements ReservationDao.   
        Reusabilidad: No tenés que modificar una sola línea de código ni en ReservationService ni en UserService ni en MainClase3. 
        Solo le pasás al servicio la nueva implementación que habla con la base de datos.   

        c. ¿Qué ventaja aporta construir la clase Reservation con un Builder en lugar de un constructor con parámetros?

        Mayor legibilidad y expresividad (API Fluida):Al instanciar un objeto con un constructor convencional que recibe muchos parámetros
        (ej. new Reservation(id, owner, service, date)), es muy fácil equivocarse en el orden de los argumentos o confundir qué representa cada parámetro. 
        Con el Builder, el código queda explícito y autodocumentado:.setOwner(owner).setService(service).setDate(date).
        Validación de estado e inmutabilidad garantizada: El método build() del Builder valida que los atributos obligatorios (service, owner, date) 
        no sean nulos antes de instanciar el objeto real. Si falta algún dato obligatorio, lanza una excepción (IllegalStateException). Esto garantiza que
        nunca existirá en memoria una instancia de Reservation en un estado incompleto o inválido.
        Flexibilidad ante cambios en la firma de la clase: Si en el futuro la clase Reservation suma nuevos atributos opcionales o requeridos, no hace falta
        romper el código existente agregando o sobrecargando múltiples constructores (telescoping constructors). Solo se agregan los nuevos métodos encadenados en el Builder.
        Encapsulamiento del constructor: Al definir el constructor de Reservation como private, se restringe la instanciación directa desde el exterior, 
        obligando a todo el sistema a construir las reservas únicamente a través de las reglas seguras del Builder.

    */

    /*
        // 8) EN LUGAR DE USAR EL DAO DE ARCHIVOS:
        // ReservationDao reservationDao = ReservationDaoFileImpl.getInstance();

        // USÁS EL DAO EN MEMORIA:
        ReservationDao reservationDao = ReservationDaoMemoryImpl.getInstance();

        // El resto de la aplicación permanece EXACTAMENTE IGUAL:
        ReservationService reservationService = new ReservationService(reservationDao);
    
    */
}