package com.desotravel.Ejercicio8.repository;

import com.desotravel.Ejercicio8.model.Book;
import org.springframework.data.jpa.repository.JpaRepository; // JpaRepository es la interfaz que reemplaza a tus DAOs y te regala métodos listos para usar: save(), findById(), findAll(), deleteById(), delete() y count()
import org.springframework.stereotype.Repository; // Marca a la interfaz como un componente de Spring que se encarga de acceder a la base de datos (DAO)

@Repository
public interface BookRepository extends JpaRepository<Book, Long>
{
    // No hace falta escribir código acá: JpaRepository ya te regala
    // save(), findAll(), findById(), existsById(), deleteById(), etc.
}