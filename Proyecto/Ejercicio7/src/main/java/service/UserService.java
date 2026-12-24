package service;
import domain.User;
import exception.UserNotFoundException;
import repository.dao.UserDao;

public class UserService 
{
    private UserDao userDao;

    public UserService(UserDao userDao) 
    {
        this.userDao = userDao;
    }

    public User getUserByUsername(String username) throws UserNotFoundException // Método para obtener un usuario por su nombre de usuario 
    {
        return userDao.findByUsername(username).orElseThrow(() -> new UserNotFoundException("Usuario no encontrado: " + username));

        // El método findByUsername devuelve un Optional<User>, que puede contener un usuario o estar vacío.
        // Si el Optional está vacío, se lanza una excepción UserNotFoundException con un mensaje que indica que el usuario no fue encontrado.
    }
    
}
