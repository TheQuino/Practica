package com.desotravel.Ejercicio8.controller;

import com.desotravel.Ejercicio8.dto.MultiplicationPairDto;
import com.desotravel.Ejercicio8.dto.MultiplicationRequestDto;
import com.desotravel.Ejercicio8.dto.MultiplicationResponseDto;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController //Le avisa a Spring Boot que esta clase atiende peticiones HTTP y que el valor que devuelven sus métodos va directo en el cuerpo (body) de la respuesta.
public class MathController 
{
    // Endpoint 1: GET /multiplicar/5/10
    @GetMapping("/multiplicar/{a}/{b}") //GetMapping define que este método atiende solicitudes GET a la ruta /multiplicar/{a}/{b}, donde {a} y {b} son valores dinámicos que se extraen con @PathVariable.
    public ResponseEntity<Integer> multiplicar(@PathVariable int a,@PathVariable int b) 
    {
        return ResponseEntity.ok(a * b);
    }

    // Endpoint 2: POST /multiplicar (recibe JSON en el body y devuelve JSON)

    /*
    Como acá los datos vienen adentro del cuerpo (body) de la petición en formato JSON, en lugar de GET con @PathVariable usamos POST con @RequestBody. Y para que Spring Boot (usando Jackson) convierta automáticamente ese JSON a objetos Java y viceversa, armamos tres clases DTO súper simples cuyos nombres de atributos coincidan exactamente con las claves del JSON (values, first, second, results).
    recibir un JSON con esta forma:
        {
            "values": [
            {
            "first": 5,
            "second": 10
            }
        ]
        }
    y devolver un JSON con esta forma:
        {
        "results": [
            50
        ]
        }   
    */
    @PostMapping("/multiplicar") //PostMapping define que este método atiende solicitudes POST a la ruta /multiplicar. PostMapping se usa para solicitudes que envían datos al servidor (en este caso, un JSON en el body).
    public ResponseEntity<MultiplicationResponseDto> multiplicarVarios(@RequestBody MultiplicationRequestDto request) 
    {
        List<Integer> results = new ArrayList<>();

        for (MultiplicationPairDto pair : request.getValues()) 
        {
            results.add(pair.getFirst() * pair.getSecond());
        }

        return ResponseEntity.ok(new MultiplicationResponseDto(results));
    }
}