import domain.Flight;
import domain.User;
import dto.ReservationRequestDto;
import dto.ReservationResponseDto;
import exception.DataAccessException;
import exception.UserNotFoundException;
import repository.dao.FlightDao;
import repository.dao.FlightDaoJdbcImpl;
import repository.dao.ReservationDao;
import repository.dao.ReservationDaoJdbcImpl;
import repository.dao.UserDao;
import repository.dao.UserDaoJdbcImpl;
import service.ReservationService;
import service.UserService;

import java.time.Instant;
import java.util.List;
import java.util.Scanner;

public class MainClase7 {

    public static void main(String[] args) {
        try (Scanner teclado = new Scanner(System.in)) {
            // 1. Obtener instancias Singleton de los DAOs JDBC
            UserDao userDao = UserDaoJdbcImpl.getInstance();
            ReservationDao reservationDao = ReservationDaoJdbcImpl.getInstance();
            FlightDao flightDao = FlightDaoJdbcImpl.getInstance();

            // 2. Inyectar DAOs en los servicios
            UserService userService = new UserService(userDao);
            ReservationService reservationService = new ReservationService(reservationDao);

            // 3. Pedir e identificar al usuario
            System.out.println("Introduzca el nombre de usuario:");
            String username = teclado.nextLine();
            User owner = userService.getUserByUsername(username);
            System.out.println("Usuario encontrado: " + owner.getName());

            // 4. Elegir acción
            System.out.println("\n¿Qué acción desea realizar?");
            System.out.println("1 - Reservar un vuelo");
            System.out.println("2 - Ver reservas");
            String opcion = teclado.nextLine();

            if ("1".equals(opcion)) {
                System.out.println("Introduzca el número de vuelo a consultar:");
                String flightNumber = teclado.nextLine();

                Flight flight = flightDao.findByNumber(flightNumber)
                        .orElseThrow(() -> new RuntimeException("No se encontró el vuelo: " + flightNumber));

                System.out.println("Vuelo encontrado: " + flight.getNumber() + " - Compañía: " + flight.getCompany()
                        + (flight.getAircraft() != null ? " - Avión: " + flight.getAircraft().getName() : ""));

                System.out.println("¿Desea reservar el vuelo? (si/no)");
                String respuesta = teclado.nextLine();

                if ("si".equalsIgnoreCase(respuesta)) {
                    ReservationRequestDto requestDto = new ReservationRequestDto(
                            owner,
                            flight,
                            Instant.now().plusSeconds(3600)
                    );
                    ReservationResponseDto responseDto = reservationService.createReservation(requestDto);
                    System.out.println("Reserva guardada con éxito. ID: " + responseDto.getReservationId());
                } else {
                    System.out.println("Operación cancelada.");
                }

            } else if ("2".equals(opcion)) {
                List<ReservationResponseDto> reservas = reservationService.getReservationsByUser(owner);

                if (reservas.isEmpty()) {
                    System.out.println("El usuario no tiene reservas registradas.");
                } else {
                    System.out.println("\nReservas de " + owner.getName() + ":");
                    for (ReservationResponseDto dto : reservas) {
                        System.out.println("- Reserva ID: " + dto.getReservationId());
                    }
                }

            } else {
                System.out.println("Opción no válida.");
            }

        } catch (UserNotFoundException e) {
            System.out.println("Usuario no encontrado.");
        } catch (DataAccessException e) {
            System.out.println("Error en la base de datos: " + e.getMessage());
            e.printStackTrace();
        } catch (Exception e) {
            System.out.println("Error en el sistema: " + e.getMessage());
        }
    }
}
/*

5)
a. ¿Por qué no hubo que modificar el dominio ni los servicios al pasar de archivos a base de datos?
No fue necesario modificar las clases de dominio (User, Reservation, Flight), los DTOs ni la capa de servicios (UserService, ReservationService) gracias a la combinación de dos decisiones de diseño:

-Patrón DAO (Data Access Object): Encapsula y aísla toda la lógica de acceso a datos detrás de una interfaz común (UserDao, ReservationDao). Al resto del sistema no le importa si la persistencia ocurre en memoria, en un archivo CSV o en PostgreSQL.

-Inyección de Dependencias y Principio de Inversión de Dependencias (SOLID): Los servicios dependen de las abstracciones (las interfaces UserDao y ReservationDao) recibidas por constructor, y no de las implementaciones concretas (*FileImpl o *JdbcImpl). Por eso, migrar toda la persistencia del sistema implicó únicamente crear las nuevas clases *JdbcImpl y cambiar la instanciación en el Main (el punto de ensamblaje).


b. ¿Qué ocurre al reemplazar PreparedStatement por Statement concatenando ' OR '1'='1 (o 'x' OR 1=1) y por qué PreparedStatement lo evita?
Como la condición '1'='1' es siempre verdadera (TRUE), la cláusula WHERE deja de filtrar y la consulta devuelve todos los usuarios de la tabla en lugar de buscar uno específico. Al ejecutarse if (rs.next()), el método toma el primer registro de la tabla (que suele ser el administrador o el primer usuario registrado) y autentica al atacante sin conocer ningún nombre de usuario real.

Primero envía a PostgreSQL la plantilla fija (SELECT ... WHERE username = ?), y el motor compila el árbol sintáctico de la consulta antes de conocer el valor del parámetro.

Luego, al hacer stmt.setString(1, username), el driver JDBC envía el texto ingresado como un valor literal escapado, nunca como código SQL ejecutable. Para PostgreSQL, el sistema busca literalmente un usuario cuyo username sea la cadena "' OR '1'='1", no encuentra ninguno y devuelve Optional.empty().


c. ¿Qué sucede si se utiliza H2 en memoria, se realiza una reserva, se reinicia la aplicación y se vuelve a consultar?
Si se utiliza H2 en modo en memoria (jdbc:h2:mem:...), todos los datos —tanto las tablas creadas como la reserva insertada— viven exclusivamente dentro de la memoria RAM asignada al proceso de la máquina virtual de Java (JVM) mientras la aplicación está corriendo.
Al detener o reiniciar la aplicación, la JVM finaliza y libera toda su memoria RAM, por lo que la reserva se pierde por completo. Al volver a iniciar la aplicación, se crea una instancia de H2 en memoria vacía desde cero y la consulta no encontrará la reserva realizada antes del reinicio.
*/

/*
6)
El problema de generar el id con Math.random()
Colisiones (duplicados): Como bien dijiste, Math.random() es pseudoaleatorio y no tiene memoria de los IDs que ya existen. Tarde o temprano va a repetir un número y PostgreSQL va a lanzar una SQLException por violación de clave primaria (duplicate key value violates unique constraint).
Falta de orden y legibilidad: Además de generar números largos y poco amigables para depurar, perder el orden secuencial impide saber qué reserva se creó antes que otra y degrada el rendimiento de los índices B-Tree en la base de datos.

a. Hacer que id sea autoincremental en PostgreSQL
autoincremental significa que la propia base de datos mantiene un contador interno (una secuencia) y le asigna automáticamente el siguiente número disponible (1, 2, 3...) a cada fila nueva.En PostgreSQL, la forma moderna y estándar de hacerlo es con GENERATED ... AS IDENTITY (que reemplaza al viejo SERIAL). Para eso ejecutamos en nuestra querry:ALTER TABLE reservations 
ALTER COLUMN id ADD GENERATED ALWAYS AS IDENTITY;

b. Actualice ReservationDaoJdbcImpl para que no envíe el id en el INSERT. ¿Qué ocurre
con las demás implementaciones de ReservationDao?
En tu código JDBC esto implica dos cambios:
 -Sacar id de la consulta SQL:JavaString sql = "INSERT INTO reservations (user_id, flight_id, reservation_date) VALUES (?, ?, ?)";
Recuperar el ID generado (buena práctica clave): Como el objeto Reservation en Java entra al método save() sin ID, después de ejecutar el executeUpdate() conviene pedirle a JDBC el ID que generó Postgres para asignárselo al objeto en memoria:Javatry (PreparedStatement stmt = conn.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS)) {
    // setear parámetros...
    stmt.executeUpdate();

    try (ResultSet generatedKeys = stmt.getGeneratedKeys()) {
        if (generatedKeys.next()) {
            reservation.setId(generatedKeys.getLong(1));
        }
    }
}
¿Qué ocurre con las demás implementaciones de ReservationDao?   Si antes el id se generaba con Math.random() en el constructor de Reservation o en la capa de Service, al quitarlo de ahí para que lo genere PostgreSQL, las demás implementaciones (por ejemplo, la que persiste en archivos CSV reservations.csv o en memoria) se quedan sin nadie que les genere el ID.   Si no hacés nada en ellas, todas las reservas guardadas en CSV van a quedar con id = 0 o id = null (rompiendo búsquedas o sobrescribiendo registros).Solución: Cada implementación de ReservationDao debe hacerse cargo de generar el ID según las capacidades de su medio de almacenamiento. Por ejemplo, una implementación en archivo/memoria tendría que leer el último ID guardado y sumarle 1 (simulando el autoincremental) o mantener su propia generación de IDs dentro de esa clase, dejando limpio el modelo Reservation y el Service. Ahí es donde se ve el verdadero sentido del patrón DAO: ocultar detrás de la misma interfaz cómo cada tecnología resuelve el almacenamiento y la identidad de los datos
*/

/*
7)
a.
Agregar las FOREIGN KEY en PostgreSQL
Como ya tenés creada la tabla reservations, ejecutá estas dos sentencias ALTER TABLE en tu pestaña SQL de VS Code sobre desotravel para crear las claves foráneas hacia users y flights:-- 1. Limpiar las reservas viejas de prueba que apuntan a IDs inexistentes
DELETE FROM reservations;

-- 2. Crear las claves foráneas hacia users y flights
ALTER TABLE reservations
    ADD CONSTRAINT fk_reservations_user
    FOREIGN KEY (user_id) REFERENCES users(id);

ALTER TABLE reservations
    ADD CONSTRAINT fk_reservations_flight
    FOREIGN KEY (service_id) REFERENCES flights(id);

b.Implementar findByUser con JOIN en ReservationDaoJdbcImpl.javaAl hacer el INNER JOIN entre reservations (r) y flights (f), cada fila del ResultSet trae tanto los datos de la reserva como los del vuelo y su avión en una única consulta. Con eso reconstruís en memoria Aircraft $\rightarrow$ Flight $\rightarrow$ Reservation.

c. modifimos el main para que funcione tood
*/