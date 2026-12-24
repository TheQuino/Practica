package Ejercicio3;
import java.util.Optional;

import Ejercicio2.User;

public interface UserDao 
{
    Optional<User> findByUsername(String username);
}