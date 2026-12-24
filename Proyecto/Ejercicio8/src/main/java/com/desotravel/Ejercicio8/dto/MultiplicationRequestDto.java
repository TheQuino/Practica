package com.desotravel.Ejercicio8.dto;

import java.util.List;
//(representa todo el JSON de entrada
public class MultiplicationRequestDto 
{
    private List<MultiplicationPairDto> values;

    public List<MultiplicationPairDto> getValues() 
    { 
        return values; 
    }
    public void setValues(List<MultiplicationPairDto> values) 
    { 
        this.values = values; 
    }
}