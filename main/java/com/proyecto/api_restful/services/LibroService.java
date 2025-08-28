package com.proyecto.api_restful.services;

import java.util.List;

import com.proyecto.api_restful.models.dto.LibroRequest;
import com.proyecto.api_restful.models.dto.LibroResponse;

public interface LibroService {
    
    List<LibroResponse> getAll();

    LibroResponse getOne(Long id);

    LibroResponse create(LibroRequest libro);

    LibroResponse update(Long id, LibroRequest libro);

    void delete(Long id);
    
    List<LibroResponse> getByTituloOrAutor(String titulo,String autor);

    LibroResponse marcarComoPrestado(Long id);

}
