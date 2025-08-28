package com.proyecto.api_restful.models.dto;

import com.proyecto.api_restful.models.recursos.EstadoLibro;

import io.swagger.v3.oas.annotations.media.Schema;
import lombok.Data;
@Data
@Schema(description = "Respuesta de la informacion completa de los Libros")
public class LibroResponse {
    @Schema(description = "Identificador unico del libro", example = "1")
    private Long libroId;

    @Schema(description = "Titulo del libro", example = "Cien años de soledad")
    private String titulo;

    @Schema(description = "Autor del libro", example = "Gabriel Garcia Marquez")
    private String autor;

    @Schema(description = "Identificador unico del libro", example = "123456789")
    private String isbn;

    @Schema(description = "Año de publicacion del libro", example = "1967")
    private Integer anioPublicacion;

    @Schema(description = "Genero del libro", example = "Novela")
    private String genero;

    @Schema(description = "Estado del libro", example = "Disponible o Prestado")
    private EstadoLibro estado;
}
