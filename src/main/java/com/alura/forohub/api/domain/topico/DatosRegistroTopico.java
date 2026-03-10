package com.alura.forohub.api.domain.topico;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

import java.time.LocalDate;

public record DatosRegistroTopico(
       @NotBlank String titulo,
       @NotBlank String mensaje,
       @NotNull LocalDate fechaCreacion,
       @NotNull Status status,
       @NotBlank String autor,
       @NotBlank String nombreCurso
) {
}
