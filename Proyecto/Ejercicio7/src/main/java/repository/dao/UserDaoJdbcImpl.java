package repository.dao;

import config.DatabaseConnection;
import domain.User;
import exception.DataAccessException;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Optional;
import java.util.UUID;

public class UserDaoJdbcImpl implements UserDao 
{

    // 1. Patrón Singleton
    private static UserDaoJdbcImpl instance;

    private UserDaoJdbcImpl() 
    {
    }

    public static UserDaoJdbcImpl getInstance() 
    {
        if (instance == null) 
        {
            instance = new UserDaoJdbcImpl();
        }
        return instance; 
    }

    @Override
    public Optional<User> findByUsername(String username) 
    {
        // LOWER() hace que la comparación sea case-insensitive en PostgreSQL 
        String sql = "SELECT id, username, name FROM users WHERE LOWER(username) = LOWER(?)";

        // 2. try-with-resources: cierra automáticamente Connection y PreparedStatement
        //preparedStatement es un objeto que representa una consulta SQL precompilada, lo que permite ejecutar la misma consulta varias veces con diferentes parámetros de manera eficiente y segura.
        try (Connection conn = DatabaseConnection.getConnection(); PreparedStatement stmt = conn.prepareStatement(sql)) 
        {
            // Reemplazamos el primer '?' de la consulta por el parámetro recibido
            stmt.setString(1, username);

            // Ejecutamos el SELECT y cerramos automáticamente el ResultSet al salir
            try (ResultSet rs = stmt.executeQuery()) 
            {
                //// rs es un objeto que representa el conjunto de resultados devuelto por la ejecución de una consulta SQL, permitiendo iterar sobre las filas y acceder a los datos de cada columna.
                /// 
                if (rs.next()) //next() mueve el cursor a la siguiente fila del ResultSet y devuelve true si hay una fila disponible, o false si no hay más filas.
                {
                    User user = new User();
                    // En la tabla users el id es VARCHAR(36), lo convertimos de vuelta a UUID
                    user.setId(UUID.fromString(rs.getString("id")));
                    user.setUsername(rs.getString("username"));
                    user.setName(rs.getString("name"));
                    return Optional.of(user);
                    // este if verifica si el ResultSet tiene al menos una fila (es decir, si se encontró un usuario con el nombre de usuario dado). Si es así, crea un objeto User con los datos obtenidos y lo devuelve envuelto en un Optional. Si no se encuentra ningún usuario, se devuelve un Optional vacío.
                }
                return Optional.empty();
            }

        } catch (SQLException e) 
        {
            // 3. Envolvemos cualquier error técnico de SQL en nuestra DataAccessException
            throw new DataAccessException("Error al buscar el usuario por username: " + username, e);
        }
    }
}