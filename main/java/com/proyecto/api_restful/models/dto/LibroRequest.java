package com.proyecto.api_restful.models.dto;


import com.proyecto.api_restful.models.recursos.EstadoLibro;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

@Data
@Schema(description = "DTO para la creación y actualización de libros")
public class LibroRequest {
   
     @Schema(
        description = "Titulo del libro",
        example = "Cien años de soledad",
        required = true
    )
    @NotBlank(message = "El campo 'titulo' es obligatorio")
    @Size(min = 3, message = "El campo titulo debe tener minimo 3 caracteres")
    private String titulo;

    @Schema(
        description = "Nombre del autor",
        example = "Gabriel García Márquez",
        required = true
    )
    @NotBlank(message = "El campo 'autor' es obligatorio")
    @Size(min = 3, message = "El campo autor debe tener minimo 3 caracteres")
    private String autor;

     @Schema(
        description = "Isbn del libro",
        example = "9780307474728",
        required = true
    )
    @NotBlank(message = "El campo 'isbn' es obligatorio")
    @Size(min = 9, message = "El campo isbn debe tener minimo 9 caracteres")
    private String isbn;

     @Schema(
        description = "Año de publicacion del libro",
        example = "1967",
        required = true
    )
    @NotNull(message = "El campo 'anioPublicacion' es obligatorio")
    private Integer anioPublicacion;

     @Schema(
        description = "Genero del libro",
        example = "Novela",
        required = false
    )
    private String genero;

     @Schema(
        description = "Estado del libro",
        example = "Prestado",
        required = true
    )
    @NotNull(message = "El campo 'estado' es obligatorio")
    private EstadoLibro estado;
}
