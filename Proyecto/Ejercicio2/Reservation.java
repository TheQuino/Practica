package Ejercicio2;
import java.util.UUID;
import Ejercicio1.Identifiable;
import Ejercicio1.TouristService;
import java.time.Instant;

public class Reservation implements Identifiable
{
    private UUID id;

    private TouristService service;

    private User owner;

    private Instant date;

    public Reservation(UUID id, TouristService service, User owner, Instant date) 
    {
        this.id = id;

        this.service = service;

        this.owner = owner;

        this.date = date;
    }

    public Reservation() 
    {
        this.id = UUID.randomUUID();

        this.service = null;

        this.owner = null;

        this.date = Instant.now();
    }

    public double calculatePrice() 
    {
        return service.calculatePrice();
    }

    @Override
    public UUID getId()
    {
        return id;
    }

    public void setId(UUID id) {
        this.id = id;
    }

    public TouristService getService() {
        return service;
    }

    public void setService(TouristService service) {
        this.service = service;
    }

    public User getOwner() {
        return owner;
    }

    public void setOwner(User owner) {
        this.owner = owner;
    }

    public Instant getDate() {
        return date;
    }

    public void setDate(Instant date) 
    {
        this.date = date;
    }

    //Patron BUILDER

    /* El Builder se coloca como una clase estática interna dentro de la misma clase Reservation. 
    Se usa para resolver la creación segura de un objeto en particular, evitando los problemas de
    tener muchos atributos en el constructor.
    nos aporta tres ventajas principales:
    1-En lugar de llamar a un constructor tradicional donde te podés confundir el orden de los parámetros
    2-Validaciones centralizadas antes de crear el objeto, Esto garantiza que nunca existirá en memoria un objeto Reservation incompleto o inválido.
    3-Al hacer el constructor de Reservation private, obligamos a que la única forma de instanciar reservas sea a través de su Builder. 
    Además, la clase Reservation solo expone sus getters (sin setters), haciendo que el objeto sea inmutable una vez creado.
    */

    public static class Builder 
    {
        private UUID id;

        private TouristService service;

        private User owner;

        private Instant date;

        public Builder setId(UUID id) 
        {
            this.id = id;
            return this;
        }

        public Builder setService(TouristService service) 
        {
            this.service = service;
            return this;
        }

        public Builder setOwner(User owner) 
        {
            this.owner = owner;
            return this;
        }

        public Builder setDate(Instant date) 
        {
            this.date = date;
            return this;
        }

       public Reservation build() // Método que construye y retorna la instancia de Reservation
       {
            if (this.service == null) 
            {
                throw new IllegalStateException("El servicio no puede ser nulo");
            }
            if (this.owner == null) 
            {
                throw new IllegalStateException("El dueño no puede ser nulo");
            }
            if (this.date == null) 
            {
                throw new IllegalStateException("La fecha no puede ser nula");
            }

           // 2. Creación y asignación
            Reservation reservation = new Reservation();

            reservation.id = this.id;
            
            reservation.date = this.date;
            
            reservation.service = this.service;
            
            reservation.owner = this.owner;

            return reservation;
        }
    }
}
