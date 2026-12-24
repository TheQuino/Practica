package com.desotravel.Ejercicio8.controller;

import com.desotravel.Ejercicio8.model.Book;
import com.desotravel.Ejercicio8.repository.BookRepository;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.*;

@RestController
@RequestMapping("/books")
public class BookController 
{
    /*
    Una respuesta HTTP siempre tiene un código de estado (200, 201, 204, 404...) y opcionalmente un cuerpo (body) con datos (por ejemplo, el JSON del libro).
    */

    // Base de datos simulada en memoria que dejamos de usar porque usaremos JPA -->

    //private final Map<Long, Book> books = new HashMap<>();
    //private Long nextId = 1L;

    //hashMap para almacenar los libros en memoria, donde la clave es el ID del libro y el valor es el objeto Book (diccionario)
    

    private final BookRepository bookRepository;

    // Spring Boot inyecta automáticamente la implementación de BookRepository
    public BookController(BookRepository bookRepository) 
    {
        this.bookRepository = bookRepository;
    }

    //cambiamos los metodos para que usen bookRepository en lugar del HashMap, y así interactuar con la base de datos real a través de JPA con los metodos que nos provee JpaRepository (save, findAll, findById, deleteById, etc.)

    // 1. GET /books - Traer todos los libros
    @GetMapping
    public ResponseEntity<Collection<Book>> getAllBooks() 
    {
        return ResponseEntity.ok(bookRepository.findAll());
    }
    
    // 2. GET /books/{id} - Traer un libro por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) 
    {
        Optional<Book> book = bookRepository.findById(id);

        return book.map(ResponseEntity::ok).orElseGet(() -> ResponseEntity.notFound().build());

        //.build(): Lo usás cuando NO vas a devolver ningún dato en el cuerpo (respuesta vacía), y querés "cerrar" y mandar solo el código de estado.
    }

    // 3. POST /books - Crear un libro nuevo
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) 
    {
        book.setId(null); // Asegura que H2 genere un ID nuevo
        Book saved = bookRepository.save(book);
        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        //.body(algo): Lo usás cuando SÍ querés devolver datos en el cuerpo de la respuesta (JSON).
    }

    // 4. PUT /books/{id} - Actualizar un libro existente (devuelve 201 como pide la guía)
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book updatedBook) 
    {
        if (!bookRepository.existsById(id)) 
        {
            return ResponseEntity.notFound().build();
        }

        updatedBook.setId(id);

        Book saved = bookRepository.save(updatedBook);

        return ResponseEntity.status(HttpStatus.CREATED).body(saved);
    }

    // 5. DELETE /books/{id} - Borrar un libro por su ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) 
    {
        if (!bookRepository.existsById(id)) 
        {
            return ResponseEntity.notFound().build();
        }

        bookRepository.deleteById(id);
        
        return ResponseEntity.noContent().build();
    }
}