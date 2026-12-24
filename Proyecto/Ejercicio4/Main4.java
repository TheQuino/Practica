public class Main4
{
    public static void main(String[] args)
    {
        System.out.println("Hello GitHub!");

        //Para el paso 6

        //Cuando usas git add (o le das al botón + en VS Code), le tomas una "fotografía" al estado actual de ese archivo. 
        // Si después lo vuelves a editar sin volver a hacer git add, el mismo archivo quedará dividido en dos estados: 
        // una parte guardada en el Staging Area y otra con los cambios nuevos en el Working Directory (directorio de trabajo).

        System.out.println("Línea 1"); //haciendo +

        System.out.println("Línea 2");// solo haciendo control + s

        System.out.println("Línea 3");

        if (true) 
        {
            System.out.println("Línea 4");
        }

        /*
            - Stage (o Staging Area): Es el área de preparación o "zona de espera". 
            Es un estado intermedio entre el código que estás modificando en tu carpeta de trabajo y el historial definitivo de commits.

            - Stageados (o Staged): Significa que un archivo o conjunto de cambios ha
            sido agregado a esa zona de preparación (usando el comando git add o el botón + en VS Code).
        
        */

        //Para el paso 7

        /*
            Si miras el panel de Git en VS Code, verás que main.java aparece dos veces: 
            una arriba en la sección Staged Changes (con los cambios listos para commit) 
            y otra abajo en Changes (con la línea nueva que aún no preparaste).

            Si usas la terminal y escribes git status, verás el archivo main.java marcado en verde 
            (cambios stageados) y también en rojo (cambios no stageados).
        */

        // Una vez subido solo el primer cambio vemos que solo se subio al repo lo que estaba stageado (paso 9)

        //En el paso 10 hacemos el "Discard Changes" y vemos que el archivo main.java desaparece de la sección Changes (cambios no stageados) y vuelve a su estado original, sin la línea 2 y los cometarios.

        //Aun asi hago un commit mas y push para guardar el paso a paso 10 en el repo remoto y que quede registrado el paso a paso de la práctica.
    
        //Para la parte 2 vemos que al cambiar de rama y trabajar los cambios que subamos al repositorio quedaran no visibles en el main, y que tendremos que poner la otra rama para ver los cambios recientes.

        //Para fusionar la rama funcionalidad con la rama main, primero nos cambiamos a la rama main y luego hacemos un merge de la rama funcionalidad. Esto nos permite integrar los cambios de la rama funcionalidad en la rama main.
    
        //Como integramos los cambios la rama extra ya no es necesaria y la podemos eliminar (tanto de forma local como remota). Esto se hace para mantener el repositorio limpio y organizado, evitando ramas que ya no se utilizan.
    
        //Para el ultimo paso revertimos el merge que hicimos, deshaciendo todos los cambios que habiamos hecho y volviendo al estado original del proyecto.

        //Hago otra vez un paso extra para guardar esto ultimo.

        System.out.println("Gracias por llegar hasta aquí, espero que te haya servido Quino del pasado.");
    }
}