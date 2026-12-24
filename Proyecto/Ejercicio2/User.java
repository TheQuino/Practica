package Ejercicio2;
import java.util.UUID;
import Ejercicio1.Identifiable;
import Ejercicio1.Location;

public class User implements Identifiable
{
    private UUID id;

    private String username;

    private String name;

    private Location address;

    @Override
    public UUID getId() 
    {
        return this.id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public String getUsername() {
        return username;
    }

    public void setUsername(String username) {
        this.username = username;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public Location getAddress() {
        return address;
    }

    public void setAddress(Location address) {
        this.address = address;
    }

    public User(UUID id, String username) {
        this.id = id;
        this.username = username;
    }
    
    public User() {
        // Constructor vacío para permitir la creación de instancias sin parámetros
    }
}