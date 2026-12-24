import domain.Accommodation;
import domain.Aircraft;
import domain.Flight;
import domain.Identifiable;
import domain.Location;
import domain.TouristService;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

public class Main 
{
    //static especifica que es un metodo de clase
    public static void sortByPrice(List<TouristService> lista)
    {
        // Compara los precios y los ordena de mayor a menor
        lista.sort((s1, s2) -> Double.compare(s2.calculatePrice(), s1.calculatePrice()));
    }
    public static void main(String[] args) 
    {
        // 1. Instancias individuales de cada objeto
        Location loc1 = new Location(UUID.randomUUID(), "Argentina", "Buenos Aires", "Av. Corrientes 1234");

        Location loc2 = new Location(UUID.randomUUID(), "Brasil", "Río de Janeiro", "Copacabana 4321");
        
        Aircraft avion = new Aircraft(UUID.randomUUID(), "Boeing 737", 2.5);

        Flight vuelo1 = new Flight(UUID.randomUUID(), "Aerolíneas", "AR1234", avion, loc1, loc2, 1150.0);
        
        Accommodation hotel1 = new Accommodation(UUID.randomUUID(), "Despegar", 150.0, loc1, 2, 5);

        domain.Car auto = new domain.Car(UUID.randomUUID(), "Toyota Corolla", "2023", 5.0);

        domain.CarRent alquilerAuto = new domain.CarRent(UUID.randomUUID(), "RentACar", 50.0, 3, auto);
        
        // 2. UNA SOLA lista polimórfica para guardar a todos
        List<Identifiable> listaPolimorfica = new ArrayList<>();

        // 3. Agregás las 4 instancias a la misma lista
        listaPolimorfica.add(hotel1);
        
        listaPolimorfica.add(vuelo1);
        
        listaPolimorfica.add(loc1);
        
        listaPolimorfica.add(loc2);

        for (int i = 0 ; i < listaPolimorfica.size() ; i++)
        {
           System.out.println("El id es: " + listaPolimorfica.get(i).getId());
        }

        List<TouristService> listaPolimorfica2 = new ArrayList<>();

        listaPolimorfica2.add(hotel1);

        listaPolimorfica2.add(alquilerAuto);

        listaPolimorfica2.add(vuelo1);

        sortByPrice(listaPolimorfica2);
        
        for (int i = 0 ; i < listaPolimorfica2.size() ; i++)
        {
           System.out.println("El id es: " + listaPolimorfica2.get(i).getId());

           System.out.println("El precio es: " + listaPolimorfica2.get(i).calculatePrice());
        }

        // --- PARTE A: Modificación y muestra desde la lista ordenada (listaPolimorfica2) ---
        for (int i = 0; i < listaPolimorfica2.size(); i++) 
        {
            if (listaPolimorfica2.get(i) instanceof Flight) 
            {
                // Casteamos el objeto a Flight para acceder a sus métodos propios
                Flight vuelo = (Flight) listaPolimorfica2.get(i);
        
                // Actualizamos la longitud con el setter
                vuelo.setLength(67.00);

                System.out.println("--- DATOS DESDE LISTA ORDENADA ---");
                
                System.out.println("El ID del vuelo es: " + vuelo.getId());
                
                System.out.println("El numero del vuelo es: " + vuelo.getNumber());
                
                System.out.println("El aircraft del vuelo es: " + vuelo.getAircraft());
                
                System.out.println("El departamento de info del vuelo es: " + vuelo.getDepartureInfo());
                
                System.out.println("La info de arribo del vuelo es: " + vuelo.getArrivalInfo());
                
                System.out.println("La distancia del vuelo es: " + vuelo.getLength());
            }
        }

        // --- PARTE B: Muestra desde la primera lista (listaPolimorfica) ---
        for (int i = 0; i < listaPolimorfica.size(); i++) 
        {
            if (listaPolimorfica.get(i) instanceof Flight) 
            {
                // Casteamos el objeto a Flight
                Flight vuelo = (Flight) listaPolimorfica.get(i);

                System.out.println("--- DATOS DESDE PRIMERA LISTA (IDENTIFIABLES) ---");
                
                System.out.println("El ID del vuelo es: " + vuelo.getId());
                
                System.out.println("El numero del vuelo es: " + vuelo.getNumber());
                
                System.out.println("El aircraft del vuelo es: " + vuelo.getAircraft());
                
                System.out.println("El departamento de info del vuelo es: " + vuelo.getDepartureInfo());
                
                System.out.println("La info de arribo del vuelo es: " + vuelo.getArrivalInfo());
                
                System.out.println("La distancia del vuelo es: " + vuelo.getLength());
            }
        }

        /*Obtuviste los mismos resultados porque en Java las listas no guardan los objetos físicamente dentro de sí mismas,
        
        sino que guardan referencias (punteros) a la ubicación de esos objetos en la memoria (Heap).

        Aunque una lista sea de tipo List<Identifiable> y la otra sea de tipo List<TouristService>:

        Las dos listas están apuntando exactamante a los mismos objetos reales en memoria. 
        
        Cuando agregás vuelo1 a listaPolimorfica y también a listaPolimorfica2, no estás duplicando el vuelo en la computadora.
        
        Ambas listas simplemente anotan la dirección de memoria de ese único objeto vuelo1.

        Los objetos son exactamente los mismos. Por eso, cuando modificaste la propiedad length del vuelo usando el setter desde una de las listas,
        
        la modificación ocurrió en el objeto real alojado en el Heap.

        Al consultar los datos desde la otra lista, estás leyendo ese mismo objeto ya modificado, y por ende, 
        
        el valor resultante que imprime en pantalla es idéntico.

        ¿Cuál es la única diferencia entre ambas listas entonces?

        La diferencia no está en los datos reales, sino en cómo los ve el compilador de Java:

        En List<Identifiable>: El compilador solo te permite llamar a los métodos definidos en la interfaz
        
        Identifiable (como .getId()). Si intentás hacer .calculatePrice() o .getLength() directamente sobre un elemento de esa lista,
        
        Java te da error a menos que hagas un casteo explícito (Flight) elemento.

        En List<TouristService>: El compilador sabe que todos los elementos son servicios turísticos, por lo que te deja invocar directamente
        
        .calculatePrice() sin necesidad de casteos. */
    }
}
