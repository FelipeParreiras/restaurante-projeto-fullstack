package br.com.restaurante.frifasfood.controllers;

import br.com.restaurante.frifasfood.models.User;
import br.com.restaurante.frifasfood.models.dto.CreateUserRequestDTO;
import br.com.restaurante.frifasfood.models.dto.UserResponseDTO;
import br.com.restaurante.frifasfood.models.enums.Role;
import br.com.restaurante.frifasfood.services.AuthUserService;
import br.com.restaurante.frifasfood.services.UsersService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/users")
public class UsersController {

    private final UsersService usersService;

    @PostMapping("/create-user")
    public User CreateUser(@RequestParam String username,
                           @RequestParam String email,
                           @RequestParam String password,
                           @RequestParam Role role) {
        CreateUserRequestDTO createUserRequestDTO = new CreateUserRequestDTO(username, email, password, role);
        return usersService.CreateUser(createUserRequestDTO);
    }

    @GetMapping("/list-all")
    public Page<UserResponseDTO> listUsers(Pageable pageable) {
        return usersService.listUsers(pageable);
    }

    @GetMapping("/findbyusername/{username}")
    public UserResponseDTO FindByUsername(@PathVariable String username) {
        return usersService.findByUsername(username);
    }

}
