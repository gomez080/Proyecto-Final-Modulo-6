package com.proyecto.api_restful.Excepciones;

public class LibroNoFueEncontrado extends RuntimeException{
    public LibroNoFueEncontrado(String Mensaje){
        super(Mensaje);
    }
}
