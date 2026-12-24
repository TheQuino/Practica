package repository.dao;
import java.util.Optional;

import domain.User;

public interface UserDao 
{
    Optional<User> findByUsername(String username);
}