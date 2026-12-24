import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.time.Instant;
import java.util.Scanner;
import java.util.UUID;
import domain.Aircraft;
import domain.Flight;
import domain.Location;
import domain.Reservation;
import domain.TouristService;
import domain.User;
import exception.UserNotFoundException;


public class MainClase2 
{
    public static void main(String[] args) 
    {
        Aircraft aircraft = new Aircraft(UUID.randomUUID(), "737", 180.0);

        Location departureLocation = new Location(UUID.randomUUID(), "Buenos Aires", "Argentina", "Av. Corrientes 1234");

        Location arrivalLocation = new Location(UUID.randomUUID(), "Cordoba", "Argentina", "Av. 9 de Julio 5678");

        Flight flight = new Flight(UUID.randomUUID(), "WAT", "123", aircraft, departureLocation, arrivalLocation, 500.0);

        try
        {
            User user = loadUser();

            System.out.println("Que accion desea realizar? (1: Reservar, 2: Ver Reservas, 3: Salir)");

            Scanner scanner = new Scanner(System.in);

            String userDesition = scanner.nextLine();

            scanner.close(); // Cierra el objeto Scanner para liberar los recursos asociados con él. Esto es una buena práctica para evitar fugas de memoria y liberar recursos del sistema.
        

            if (userDesition.equals("1")) 
            {
                Reservation reservation = new Reservation();

                reservation.setId(UUID.randomUUID());

                reservation.setService(flight);
                
                reservation.setOwner(user);
                
                reservation.setDate(Instant.now());
                
                saveFlightReservation(reservation);
            }
            else if (userDesition.equals("2")) 
            {
                File file = new File("reservations.csv");

                try (BufferedReader reader = new BufferedReader(new FileReader(file))) 
                {
                    String line;

                    boolean foundAny = false;

                    System.out.println("\n--- Reservas asociadas al usuario: " + user.getUsername() + " ---");

                    while ((line = reader.readLine()) != null) 
                    {
                        String[] data = line.split(","); // Dividimos la línea en campos utilizando la coma como delimitador
                        // data[0] = reservationId, data[1] = serviceId, data[2] = ownerId, data[3] = date

                        // Verificamos que la línea tenga los 4 campos y que el ownerId (índice 2) coincida
                        if (data.length >= 4 && data[2].equals(user.getId().toString())) 
                        {
                            System.out.println("Reserva ID: " + data[0] + " | Servicio ID: " + data[1] + " | Fecha: " + data[3]);

                            foundAny = true;
                        }
                    }

                    if (!foundAny) 
                    {
                        System.out.println("No se encontraron reservas para este usuario.");
                    }

                } 
                catch (IOException e) 
                {
                    System.out.println("Error al leer el archivo de reservas: " + e.getMessage());
                }
            }
            else
            {
                return;
            }
        }
        catch (UserNotFoundException e) 
        {
            // Se ejecuta si el archivo existe pero el usuario ingresado no está registrado
            System.out.println("Usuario no encontrado en el sistema.");

        } 
        catch (IOException e) 
        {
            // Se ejecuta si 'users.txt' no existe o no se pudo leer del disco
            System.out.println("Error de archivo: No se encontró o no se pudo leer 'users.txt'.");

        } 
        catch (Exception e) 
        {
            // Red de seguridad para cualquier otro error inesperado
            System.out.println("Error no esperado en el sistema: " + e.getMessage());
        }

       /*
            6)
            1. Si el archivo users.txt no existe: ¿Qué bloque catch lo atrapa y por qué?

            Si el archivo users.txt no se encuentra en el disco:

            Se lanza la excepción: La instrucción new FileReader("users.txt") no puede abrir el archivo y lanza un FileNotFoundException.

            En el loadUser(), tenemos un bloque catch (FileNotFoundException e) dentro del propio método que atrapa el error y
            
            lanza inmediatamente un throw new RuntimeException("No se pudo leer el archivo de usuarios", e)

            Quién lo atrapa en el main:Esa RuntimeException "vuela" hacia el main.En el main, tenés dos bloques catch:catch (UserNotFoundException e) 
            
            No coincide, porque RuntimeException no hereda de UserNotFoundException.catch (Exception e) ¡Lo atrapa este bloque! 
            
            Como Exception es la clase padre de RuntimeException, por polimorfismo captura la excepción e imprime "Error en el sistema".

            ¿Qué pasa si NO querés capturar FileNotFoundException e IOException dentro de loadUser()?
            
            La alternativa consiste en propagar la excepción hacia arriba agregando IOException a la firma del método loadUser() mediante
            
            la palabra clave throws. De esta forma, le trasladás la responsabilidad de manejar los errores de archivo al main.
        */
    }  

    public static void saveFlightReservation(Reservation reservation) 
    {
        File reservationFile = new File("reservations.csv"); 
        
        // BufferedWriter es una clase que permite escribir texto de manera eficiente en un flujo de salida, en este caso, en el archivo "reservations.csv".
        //  Se utiliza junto con FileWriter para escribir el contenido en el archivo. El segundo parámetro "true" indica que se debe agregar al final del archivo existente, en lugar de sobrescribirlo.
        //try-with-resources es una estructura que asegura que los recursos utilizados (en este caso, el BufferedWriter) se cierren automáticamente al finalizar el bloque try, incluso si ocurre una excepción. 
        // Esto ayuda a evitar fugas de recursos y garantiza que el archivo se cierre correctamente después de escribir en él.
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(reservationFile, true)))
        {
            String lineaNueva = reservation.getId() + "," + reservation.getService().getId() + "," + reservation.getOwner().getId() + "," + reservation.getDate();

            // Escribimos la línea y agregamos el salto de renglón

            //la varaible writer gestionar el envío de texto hacia el archivo en el disco. 

            writer.write(lineaNueva);

            writer.newLine();

            // Si llegó hasta acá sin errores, mostramos el mensaje de éxito

            System.out.println("Reserva guardada");
        }
        catch (IOException e) 
        {
            // Si algo falló (por ejemplo, disco lleno o problema de permisos) eso se generaria por el bufferedWriter o fileWriter, y se capturaria en el catch, y se mostraria el mensaje de error.

            System.out.println("No se pudo guardarla");
        }
    }

    public static User loadUser() throws UserNotFoundException, IOException
    {
        // lectura entrada pre java 25 con la clase Scanner, para leer el nombre de usuario a buscar en el archivo users.txt
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese nombre de usuario: ");
        // nextLine() lee la línea completa de entrada del usuario, incluyendo espacios en blanco, hasta que se presiona Enter. Esto permite capturar nombres de usuario que puedan contener espacios.
        String userToFind = scanner.nextLine();

        scanner.close(); // Cierra el objeto Scanner para liberar los recursos asociados con él. Esto es una buena práctica para evitar fugas de memoria y liberar recursos del sistema.
        
        File usersFile = new File("users.txt"); //File representa un archivo o directorio en el sistema de archivos. En este caso, se crea un objeto File que apunta al archivo "users.txt".

        // Se utiliza un bloque try-catch para manejar posibles excepciones que puedan ocurrir durante la lectura del archivo. Esto es importante para evitar que el programa se detenga abruptamente si ocurre un error, y permite manejar los errores de manera controlada.
        // si no captura nada los bloques catch no se ejecutan y el programa termina abruptamente con un error. Por eso es importante capturar las excepciones que puedan ocurrir durante la lectura del archivo.
        try
        {
            BufferedReader reader = new BufferedReader(new FileReader(usersFile));
            
            // BufferedReader es una clase que permite leer texto de manera eficiente desde un flujo de entrada,
            //  en este caso, desde el archivo "users.txt". Se utiliza junto con FileReader para leer el contenido del archivo línea por línea.

            String userLine = reader.readLine(); // readLine() lee una línea completa de texto desde el archivo y la devuelve como una cadena. Si se alcanza el final del archivo, devuelve null.

            UUID userId = null;

            while (userLine != null) 
            {
                String[] data = userLine.split(" ");// split(" ") divide la línea leída en partes utilizando el espacio como delimitador. Esto permite separar el ID del usuario y el nombre de usuario en un arreglo de cadenas.

                if (data.length > 1 && data[1].equalsIgnoreCase(userToFind)) // equalsIgnoreCase compara dos cadenas ignorando mayúsculas y minúsculas. Esto permite buscar el nombre de usuario sin importar cómo esté escrito en el archivo.
                {
                    userId = UUID.fromString(data[0]);
                }

                userLine = reader.readLine();// Lee la siguiente línea del archivo para continuar la búsqueda.
            }
        
            reader.close();
        
            if (userId == null) 
            {
                throw new UserNotFoundException(userToFind);
            }
            else
            {
                User user = new User();
            
                user.setId(userId);

                user.setUsername(userToFind);
            
                return user;
            }
        } 
        
        catch (FileNotFoundException e) //catch (FileNotFoundException e) captura la excepción que ocurre si el archivo "users.txt" no se encuentra en la ubicación especificada. En este caso, se lanza una RuntimeException con un mensaje de error indicando que no se pudo leer el archivo de usuarios,
        //  y se pasa la excepción original como causa para proporcionar más información sobre el error.
        {
            throw new RuntimeException("No se pudo leer el archivo de usuarios", e);
        } 
        
        catch (IOException e) //catch (IOException e) captura la excepción que ocurre si hay un error de entrada/salida al leer el archivo "users.txt". Esto puede suceder, por ejemplo, si hay un problema con el sistema de archivos o si el archivo está dañado. Al igual que en el caso anterior, 
        // se lanza una RuntimeException con un mensaje de error y se pasa la excepción original como causa.
        {
            throw new RuntimeException("Error al leer el archivo de usuarios", e);
        }
    }

    public static void saveTouristService(TouristService service) 
    {
    File file = new File("touristServices.csv");

    try (BufferedWriter writer = new BufferedWriter(new FileWriter(file, true))) 
    {
        String linea = "";

        // Verificamos qué implementación específica de TouristService es
        if (service instanceof Flight) 
        {
            Flight flight = (Flight) service;
            // Formato: FLIGHT,id,code,cost,aircraftId,departureLocationId,arrivalLocationId
            linea = String.format("FLIGHT,%s,%s,%.2f,%s,%s,%s",
                    flight.getId(),
                    flight.getNumber(),
                    flight.getLength(),
                    flight.getAircraft().getId(),
                    flight.getDepartureInfo().getId(),
                    flight.getArrivalInfo().getId()
            );
        } 
        /* En el futuro se pueden agregar fácilmente otros servicios:
        else if (service instanceof CarRent) {
            CarRent car = (CarRent) service;
            linea = String.format("CAR_RENT,%s,%.2f,...", car.getId(), car.getCost());
        }
        */
       

        if (!linea.isEmpty()) 
        {
            writer.write(linea);
            writer.newLine();
            System.out.println("Servicio turístico guardado con éxito.");
        }

    } 
    catch (IOException e) 
    {
        System.out.println("No se pudo guardar el servicio turístico: " + e.getMessage());
    }
}
}


