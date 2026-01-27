package br.com.restaurante.frifasfood.controllers;

import br.com.restaurante.frifasfood.models.User;
import br.com.restaurante.frifasfood.models.dto.UserLoginRequestDTO;
import br.com.restaurante.frifasfood.models.dto.UserLoginResponseDTO;
import br.com.restaurante.frifasfood.services.AuthUserService;
import br.com.restaurante.frifasfood.services.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/authusers")
public class AuthUserController {

    private final AuthUserService authUserService;

    @PostMapping("/login")
    public UserLoginResponseDTO UserLogin(@RequestBody UserLoginRequestDTO userLoginRequestDTO){
        return authUserService.LoginUser(userLoginRequestDTO);
    }

}
