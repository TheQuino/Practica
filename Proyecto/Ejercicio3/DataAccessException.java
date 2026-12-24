package Ejercicio3;

public class DataAccessException extends RuntimeException 
{
    public DataAccessException(String message, Throwable cause) 
    {
        super(message, cause);
    }
}

// hacemos una exepcion a nivel general para poder manejar los errores de acceso a datos,
//  ya que puede ser un error de lectura o escritura en el archivo, o un error de conexion a la base de datos 
// y no tener que hacer una por si mas adelante cambiar la forma de persistencia de datos, ya que si cambiamos de archivo a base de datos,
//  no tendriamos que cambiar el codigo de las clases que usan el DAO, solo tendriamos que cambiar la implementacion del DAO.
