package br.com.restaurante.frifasfood.services.interfaces;

import br.com.restaurante.frifasfood.models.User;
import br.com.restaurante.frifasfood.models.dto.CreateUserRequestDTO;
import br.com.restaurante.frifasfood.models.dto.UserResponseDTO;
import org.springframework.data.domain.*;

import java.util.List;

public interface IUsersService {
    User CreateUser (CreateUserRequestDTO createUserRequestDTO);
    Page<UserResponseDTO> listUsers (Pageable pageable);
    UserResponseDTO findByUsername(String username);
}
