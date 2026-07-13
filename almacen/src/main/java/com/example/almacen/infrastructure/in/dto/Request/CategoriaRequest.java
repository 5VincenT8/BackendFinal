package com.example.almacen.infrastructure.in.dto.Request;

//import jakarta.validation.constraints.NotBlank;
//import jakarta.validation.constraints.Size;

import com.fasterxml.jackson.annotation.JsonProperty;

public record CategoriaRequest(

//        @NotBlank(message = "El nombre de la categoría no puede estar vacío")
//        @Size(max = 255, message = "El nombre es demasiado largo")
        @JsonProperty("nombreCategoria")  String nombreCategoria
)
{}
