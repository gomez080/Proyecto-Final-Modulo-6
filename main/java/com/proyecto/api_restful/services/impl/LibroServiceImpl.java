package com.proyecto.api_restful.services.impl;

import java.util.List;



import org.springframework.stereotype.Service;

import com.proyecto.api_restful.Excepciones.LibroNoFueEncontrado;
import com.proyecto.api_restful.models.dto.LibroRequest;
import com.proyecto.api_restful.models.dto.LibroResponse;
import com.proyecto.api_restful.models.entities.Libro;
import com.proyecto.api_restful.models.recursos.EstadoLibro;
import com.proyecto.api_restful.repositories.LibroRepository;
import com.proyecto.api_restful.services.LibroService;

import lombok.RequiredArgsConstructor;

@RequiredArgsConstructor
@Service
public class LibroServiceImpl implements LibroService{

    private final LibroRepository libroRepository;

    
    @Override
    public List<LibroResponse> getAll() {
       return libroRepository.findAll().stream()
            .map(this::toResponse)
            .toList();
    }

    @Override
    public LibroResponse getOne(Long id) {
        return libroRepository.findById(id).map(this::toResponse)
        .orElseThrow(() -> new LibroNoFueEncontrado("No se ha encontrado un libro"));

    }
    
    @Override
   public List<LibroResponse> getByTituloOrAutor(String titulo, String autor) {
        return libroRepository.findByTituloContainingIgnoreCaseOrAutorContainingIgnoreCase(titulo, autor).stream()
                .map(this::toResponse)
                .toList();
   }

    @Override
    public LibroResponse create(LibroRequest libro) {
        var entity = toEntity(libro);

        var newLibro = libroRepository.save(entity);

        return toResponse(newLibro);
    }

    @Override
    public LibroResponse update(Long id, LibroRequest libro) {
        var entityOptional = libroRepository.findById(id);
        if (!entityOptional.isPresent()) {
            throw new LibroNoFueEncontrado("No se encontró el libro");
        }

        var entity = toEntity(libro);
        entity.setId(entityOptional.get().getId());

        var updatedEntity = libroRepository.save(entity);

        return toResponse(updatedEntity);
    }

    @Override
    public void delete(Long id) {
        libroRepository.deleteById(id);
    }

    public LibroResponse marcarComoPrestado(Long id) {
    var libro = libroRepository.findById(id)
        .orElseThrow(() -> new LibroNoFueEncontrado("No se encontró el libro"));
    libro.setEstado(EstadoLibro.Prestado);
    var actualizado = libroRepository.save(libro);
    return toResponse(actualizado);
    }

    private LibroResponse toResponse(Libro libro){
        var response = new LibroResponse();
        response.setLibroId(libro.getId());
        response.setTitulo(libro.getTitulo());
        response.setAutor(libro.getAutor());
        response.setGenero(libro.getGenero());
        response.setIsbn(libro.getIsbn());
        response.setAnioPublicacion(libro.getAnioPublicacion());
        response.setEstado(libro.getEstado());
        return response;
    }
    
   private Libro toEntity(LibroRequest libro){
    var entity = new Libro();
    entity.setAutor(libro.getAutor());
    entity.setTitulo(libro.getTitulo());
    entity.setGenero(libro.getGenero());
    entity.setIsbn(libro.getIsbn());
    entity.setAnioPublicacion(libro.getAnioPublicacion());
    entity.setEstado(libro.getEstado());

    return entity;
   }
    
}
