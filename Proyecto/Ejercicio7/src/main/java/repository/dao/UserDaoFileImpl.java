package repository.dao;
import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Optional;
import java.util.UUID;
import domain.User;
import exception.DataAccessException;

public class UserDaoFileImpl implements UserDao 
{
    //Patron SINGLETON
    private static UserDaoFileImpl instance; // Instancia única de la clase (Singleton)

    private UserDaoFileImpl() // Constructor privado para evitar instanciación externa
    {

    }

    public static synchronized UserDaoFileImpl getInstance() //sincronized para que sea seguro en entornos multihilo
    {
        if (instance == null) 
        {
            instance = new UserDaoFileImpl();
        }

        return instance;
    }/*
    ¿Qué ventajas brinda utilizar el patrón Singleton?

    Ahorro de recursos y memoria: Garantiza que exista una única instancia de cada DAO en toda la aplicación durante el ciclo de vida del programa.
    Evita estar creando y destruyendo objetos de acceso a datos innecesariamente a cada rato.
    Facilita acceder a la persistencia desde cualquier servicio sin instanciar múltiples manejadores de archivos.
    
    ¿Tiene alguna desventaja?

    Dificultad para pruebas unitarias (Testing): Al tener un estado global y privado, cuesta más reemplazar la instancia por un "mock" o 
    un objeto de prueba si no se utiliza inyección de dependencias.
    Acoplamiento global: Puede introducir estado global implícito si la clase mantiene variables que cambian con el tiempo. 
    */

    //Patron DAO
    private final File file = new File("users.txt");

   @Override
    public Optional<User> findByUsername(String username) 
    {
        // Leemos el archivo users.txt línea por línea
        try (BufferedReader reader = new BufferedReader(new FileReader(file))) 
        {
            String line;
            while ((line = reader.readLine()) != null) 
            {
                // Formato en users.txt: <id_uuid> <username> 

                String[] parts = line.trim().split("\\s+");// Dividimos la línea en partes usando espacio o tabulación como delimitador
                if (parts.length >= 2) 
                {
                    String idStr = parts[0]; 
                    String name = parts[1];

                    // Comparamos el nombre buscando coincidencia
                    if (name.equalsIgnoreCase(username)) 
                    {
                        UUID id = UUID.fromString(idStr);

                        User user = new User(id, name);

                        return Optional.of(user); // Retornamos envuelto en Optional
                    }
                    //Optional es una clase contenedora que puede contener un valor o estar vacío, lo que ayuda a evitar errores de referencia nula.
                }
            }
        } catch (IOException e) // Capturamos cualquier excepción de entrada/salida que pueda ocurrir al leer el archivo
        {
            // Requerimiento 2.b: wrappear en DataAccessException
            throw new DataAccessException("Error al buscar el usuario en el archivo de texto", e);
        }

        // Si recorrió todo el archivo y no lo encontró, se retorna un Optional vacío
        return Optional.empty();
    }
    
}
