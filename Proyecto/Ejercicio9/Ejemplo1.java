package com.desotravel.demo.controller;

import org.springframework.http.ResponseEntity; // Importa la clase ResponseEntity para manejar las respuestas HTTP
import org.springframework.web.bind.annotation.GetMapping;// Importa la anotación GetMapping para mapear solicitudes GET
import org.springframework.web.bind.annotation.PathVariable;// Importa la anotación PathVariable para extraer variables de la ruta
import org.springframework.web.bind.annotation.RestController;// Importa la anotación RestController para definir un controlador REST

@RestController //Le avisa a Spring Boot que esta clase atiende peticiones HTTP y que el valor que devuelven sus métodos va directo en el cuerpo (body) de la respuesta.
public class MathController 
{
    // La ruta define dos placeholders entre llaves: {a} y {b}
    @GetMapping("/multiplicar/{a}/{b}") 
    public ResponseEntity<Integer> multiplicar(@PathVariable int a, @PathVariable int b) 
    {
        int resultado = a * b;

        return ResponseEntity.ok(resultado); // Devuelve HTTP 200 OK con el número en el body
    }
}