package com.proyecto.api_restful.controllers;

import java.util.List;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.proyecto.api_restful.models.dto.LibroRequest;
import com.proyecto.api_restful.models.dto.LibroResponse;
import com.proyecto.api_restful.services.LibroService;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import jakarta.validation.constraints.Min;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RequestParam;


@Tag(name = "Libros", description = "Endpoint para gestionar los Libros de la Libreria")
@RequiredArgsConstructor
@RestController
@RequestMapping("api/libros")
public class LibroController {
    private final LibroService libroService;

     @Operation(summary = "Listar todos los libros", description = "Lista todos los libros que existen en el sistema. Incluye los libros Prestados y Disponibles.")
    @ApiResponse(responseCode = "200", description = "Lista de libros obtenida exitosamente", 
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = LibroResponse.class)))
    @GetMapping
    public List<LibroResponse> obtenerTodosLosLibros(){
        return libroService.getAll();
    }

    @Operation(summary = "Buscar libros por Titulo o Autor", description = "Busca libros que coincidan con el Titulo o Autor proporcionado")
    @ApiResponse(responseCode = "200", description = "Lista de libros encontrados", 
                content = @Content(mediaType = "application/json", 
                schema = @Schema(implementation = LibroResponse.class)))
    @GetMapping("buscar")
    public List<LibroResponse> obtenerLibroPorTituloOAutor(
        @Parameter(description = "Titulo del libro a buscar")
        @RequestParam(required = false) String titulo,
        @Parameter(description = "Autor del libro a buscar")
        @RequestParam(required = false) String autor) {
        return libroService.getByTituloOrAutor(titulo,autor);
    }

    @Operation(summary = "Crear nuevo libro", description = "Crea un nuevo libro en el sistema")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Libro creado exitosamente",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = LibroResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos del Libro inválidos")
    })
    @PostMapping
    public LibroResponse crearLibro(
        @Parameter(description = "Datos del libro a crear", required = true)     
        @Valid @RequestBody LibroRequest libro) {
        return libroService.create(libro);
    }

    @Operation(summary = "Actualizar libro existente", description = "Actualiza los datos de un libro existente basado en su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Libro actualizado exitosamente",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = LibroResponse.class))),
        @ApiResponse(responseCode = "400", description = "Datos del libro inválidos"),
        @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @PutMapping("{id}")
    public LibroResponse actualizarLibro( 
            @Parameter(description = "ID del libro a actualizar", required = true) 
            @Valid @Min(1) @PathVariable("id") Long id,
            @Parameter(description = "Nuevos datos del libro", required = true) 
            @Valid @RequestBody LibroRequest libro) {
        return libroService.update(id, libro);
    }

    @Operation(summary = "Eliminar libro", description = "Elimina un libro existente basado en su ID")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "204", description = "Libro eliminado exitosamente"),
        @ApiResponse(responseCode = "404", description = "Libro no encontrado")
    })
    @DeleteMapping("{id}")
    public void borrarLibro(
    @Parameter(description = "ID del libro a eliminar", required = true)     
    @PathVariable("id") Long id) {
        libroService.delete(id);
    }

    @Operation(summary = "Prestar un libro", description = "Cambia el estado de un libro a prestado")
    @ApiResponses(value = {
        @ApiResponse(responseCode = "200", description = "Libro prestado exitosamente",
                    content = @Content(mediaType = "application/json", 
                    schema = @Schema(implementation = LibroResponse.class))),
    })
    @PostMapping("/{id}/prestar")
    public LibroResponse prestarLibro(
    @Parameter(description = "Prestar libro", required = true)     
        @Valid @PathVariable Long id) {
    return libroService.marcarComoPrestado(id);
    }

}
