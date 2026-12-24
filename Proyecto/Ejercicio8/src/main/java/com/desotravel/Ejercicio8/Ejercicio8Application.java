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

	/*
	Los conceptos más importantes de esa parte son estos:

	-Spring Data y JPA (ORM):

	Spring Data es el módulo del ecosistema Spring que simplifica el acceso a bases de datos y reduce muchísimo el código repetitivo (CRUD).

	JPA (Java Persistence API) es la especificación que mapea automáticamente tus clases Java (objetos) a tablas de la base de datos (filas), y viceversa.

	-Anotaciones para definir Entidades:
	
	@Entity: marca a una clase Java como una entidad que tendrá su propia tabla.
	
	@Id y @GeneratedValue: definen la clave primaria (PRIMARY KEY) y cómo se genera su valor (por ejemplo, GenerationType.IDENTITY).

	@Table y @Column: permiten personalizar el nombre de la tabla o de las columnas.

	Relaciones: @OneToMany, @ManyToOne, @ManyToMany, @JoinColumn y @JoinTable (por ejemplo, un Book tiene @ManyToOne hacia Publisher).
	
	-JpaRepository (reemplaza a tus DAOs):En lugar de crear una interfaz DAO y una clase ...DaoJdbcImpl con PreparedStatement, solo creás una interfaz que extiende de JpaRepository<Book, Long>.Ya te regala métodos listos para usar: save(), findById(), findAll(), deleteById(), delete() y count().
	
	-Consultas derivadas (Query Methods):Podés declarar métodos en el repositorio sin implementarlos siguiendo las palabras clave de Spring Data (ej. findByTitle(String title), findByAuthorAndPublisherName(...), findTop3ByOrderByIdDesc()). Spring arma la consulta SQL por detrás leyendo el nombre del método.
	
	-JPQL (@Query):Cuando una consulta es muy compleja para escribirla en el nombre del método, usás @Query con JPQL (Java Persistence Query Language).La diferencia clave con SQL es que JPQL consulta Entidades y atributos de Java, no tablas ni columnas de la base de datos (ej. SELECT b FROM Book b WHERE b.author = :author).  
	
	(En la última diapositiva también te dejan como lecturas extra temas muy útiles para el TP: @ControllerAdvice para manejo global de errores, validaciones con anotaciones y @Transactional).
	*/

}
