package br.com.restaurante.frifasfood.models.dto;

import br.com.restaurante.frifasfood.models.enums.Role;
import jakarta.persistence.Column;

public record CreateUserRequestDTO(
        String username,
        String email,
        String password,
        Role role
) {
}
