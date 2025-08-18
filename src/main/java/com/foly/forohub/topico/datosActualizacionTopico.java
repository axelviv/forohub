package com.foly.forohub.topico;

import jakarta.validation.constraints.NotBlank;

public record datosActualizacionTopico(
        String titulo,
        String mensaje,
        Boolean status,
        String autor,
        String curso) {
}
