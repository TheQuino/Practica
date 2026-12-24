package com.desotravel.Ejercicio8.controller;

import com.desotravel.Ejercicio8.model.Book;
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

    // Base de datos simulada en memoria
    private final Map<Long, Book> books = new HashMap<>();
    private Long nextId = 1L;

    // 1. GET /books - Traer todos los libros
    @GetMapping
    public ResponseEntity<Collection<Book>> getAllBooks() 
    {
        return ResponseEntity.ok(books.values());
    }

    // 2. GET /books/{id} - Traer un libro por su ID
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) 
    {
        Book book = books.get(id);
        if (book == null) 
        {
            return ResponseEntity.notFound().build(); //.build(): Lo usás cuando NO vas a devolver ningún dato en el cuerpo (respuesta vacía), y querés "cerrar" y mandar solo el código de estado.
        }

        return ResponseEntity.ok(book);
    }

    // 3. POST /books - Crear un libro nuevo
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) 
    {
        book.setId(nextId++);
        books.put(book.getId(), book);
        return ResponseEntity.status(HttpStatus.CREATED).body(book); //.body(algo): Lo usás cuando SÍ querés devolver datos en el cuerpo de la respuesta (JSON).
    }

    // 4. PUT /books/{id} - Actualizar un libro existente (devuelve 201 como pide la guía)
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(@PathVariable Long id, @RequestBody Book updatedBook) 
    {
        if (!books.containsKey(id)) 
        {
            return ResponseEntity.notFound().build();
        }
        updatedBook.setId(id);
        books.put(id, updatedBook);
        return ResponseEntity.status(HttpStatus.CREATED).body(updatedBook);
    }

    // 5. DELETE /books/{id} - Borrar un libro por su ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteBook(@PathVariable Long id) 
    {
        if (books.remove(id) == null) 
        {
            return ResponseEntity.notFound().build();
        }

        return ResponseEntity.noContent().build();
    }
}