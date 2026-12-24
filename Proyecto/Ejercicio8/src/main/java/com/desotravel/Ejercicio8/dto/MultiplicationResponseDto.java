package com.desotravel.Ejercicio8.dto;

import java.util.List;

//(representa el JSON de salida
public class MultiplicationResponseDto 
{
    private List<Integer> results;

    public MultiplicationResponseDto(List<Integer> results) 
    {
        this.results = results;
    }

    public List<Integer> getResults() 
    { 
        return results; 
    }
}