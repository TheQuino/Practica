package com.desotravel.Ejercicio8;

import org.springframework.boot.SpringApplication; 
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Ejercicio8Application 
{
	public static void main(String[] args) 
	{
		SpringApplication.run(Ejercicio8Application.class, args);
	}

	/* 
	En una API REST, el verbo (método HTTP) dice qué acción querés hacer sobre un recurso:

	GET (Leer / Consultar): Pedís información al servidor sin modificar nada. Por ejemplo, traer la lista de libros o un libro en particular.

	POST (Crear): Le enviás datos nuevos al servidor en el body (en JSON) para que cree un recurso nuevo (por ejemplo, agregar un libro que todavía no existe y que el servidor le asigne un id).

	PUT (Actualizar / Reemplazar): Le enviás datos en el body para modificar un recurso que ya existe (por ejemplo, cambiarle el precio o el título al libro con id = 1).

	DELETE (Borrar): Le pedís al servidor que elimine un recurso existente.
	*/

}
