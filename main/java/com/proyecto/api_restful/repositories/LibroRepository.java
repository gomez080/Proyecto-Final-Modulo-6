package com.proyecto.api_restful.repositories;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;

import com.proyecto.api_restful.models.entities.Libro;

public interface LibroRepository extends JpaRepository<Libro, Long> {
    
    List<Libro> findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(String titulo,String autor);
}
