package br.com.restaurante.frifasfood.models.dto;

import br.com.restaurante.frifasfood.models.enums.Role;

import java.time.Instant;

public record UserResponseDTO(
        String username,
        String email,
        Role role,
        Instant createdAt,
        boolean enabled
) {
}
