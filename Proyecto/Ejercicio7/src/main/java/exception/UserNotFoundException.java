package exception;

public class UserNotFoundException extends Exception 
{
    public UserNotFoundException (String username)
    {
        super("Usuario no encontrado: " + username);
    }
}
