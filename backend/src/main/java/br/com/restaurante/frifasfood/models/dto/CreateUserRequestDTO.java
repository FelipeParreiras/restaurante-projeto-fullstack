package br.com.restaurante.frifasfood.models.dto;

import jakarta.persistence.Column;

public record CreateUserRequestDTO(
        String username,
        String email,
        String password
) {
}
