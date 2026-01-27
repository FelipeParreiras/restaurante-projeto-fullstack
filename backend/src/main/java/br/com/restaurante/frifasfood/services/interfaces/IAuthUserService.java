package br.com.restaurante.frifasfood.services.interfaces;

import br.com.restaurante.frifasfood.models.User;
import br.com.restaurante.frifasfood.models.dto.CreateUserRequestDTO;
import br.com.restaurante.frifasfood.models.dto.UserLoginRequestDTO;
import br.com.restaurante.frifasfood.models.dto.UserLoginResponseDTO;

public interface IAuthUserService {

    UserLoginResponseDTO LoginUser (UserLoginRequestDTO userLoginRequestDTO);
}
