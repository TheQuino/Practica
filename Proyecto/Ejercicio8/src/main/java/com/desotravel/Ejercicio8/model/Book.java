package com.desotravel.Ejercicio8.model;

import jakarta.persistence.Entity; // Marca a la clase como una entidad que tendrá su propia tabla en la base de datos
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType; 
import jakarta.persistence.Id; 

@Entity // Marca a la clase como una entidad que tendrá su propia tabla en la base de datos
public class Book 
{
    @Id // Define la clave primaria (PRIMARY KEY) y cómo se genera su valor (por ejemplo, GenerationType.IDENTITY)
    @GeneratedValue(strategy = GenerationType.IDENTITY) // Define la estrategia de generación de valores para la clave primaria (en este caso, se genera automáticamente un valor único para cada libro)
    private Long id;
    private String title;
    private String author;
    private double price;

    public Book() 
    {

    }

    public Book(Long id, String title, String author, double price) 
    {
        this.id = id;
        this.title = title;
        this.author = author;
        this.price = price;
    }

    public Long getId() 
    {
        return id; 
    }

    public void setId(Long id) 
    { 
        this.id = id; 
    }

    public String getTitle() 
    { 
        return title; 
    }
    
    public void setTitle(String title) 
    { 
        this.title = title; 
    }

    public String getAuthor() 
    { 
        return author; 
    }
    
    public void setAuthor(String author) 
    { 
        this.author = author; 
    }

    public double getPrice() 
    { 
        return price; 
    }
    
    public void setPrice(double price) 
    { 
        this.price = price; 
    }
}