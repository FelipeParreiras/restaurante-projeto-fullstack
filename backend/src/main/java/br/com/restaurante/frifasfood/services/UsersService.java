package br.com.restaurante.frifasfood.services;

import br.com.restaurante.frifasfood.models.User;
import br.com.restaurante.frifasfood.models.dto.CreateUserRequestDTO;
import br.com.restaurante.frifasfood.models.dto.UserResponseDTO;
import br.com.restaurante.frifasfood.models.enums.Role;
import br.com.restaurante.frifasfood.repositorys.UsersRepository;
import br.com.restaurante.frifasfood.services.interfaces.IUsersService;
import br.com.restaurante.frifasfood.utils.Validators;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.*;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class UsersService implements IUsersService {

    private final UsersRepository usersRepository;
    private final BCryptPasswordEncoder encoder = new BCryptPasswordEncoder();

    @Override
    public User CreateUser(CreateUserRequestDTO createUserRequestDTO) {
        try{
            String username = createUserRequestDTO.username().toLowerCase();
            String email = createUserRequestDTO.email();
            String password = createUserRequestDTO.password();
            Role role = createUserRequestDTO.role();
            if(usersRepository.existsByUsername(username)){
                throw new IllegalArgumentException("Username já cadastrado!!");
            }
            if(usersRepository.existsByEmail(email)){
                throw new IllegalArgumentException("E-mail já cadastrado!!");
            }
            if(!Validators.isEmailValid(email)){
                throw new IllegalArgumentException("E-mail inválido");
            }
            if(!Validators.isPasswordValid(password)){
                throw new IllegalArgumentException("Senha inválida");
            }
            User user = new User (username, email, encoder.encode(password), role);
            return usersRepository.save(user);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }


    @Override
    public Page<UserResponseDTO> listUsers(Pageable pageable) {
        return usersRepository.findAll(pageable)
                .map(user -> new UserResponseDTO(
                        user.getUsername(),
                        user.getEmail(),
                        user.getRole(),
                        user.getCreatedAt(),
                        user.isEnabled()
                ));
    }


    @Override
    public UserResponseDTO findByUsername(String username) {

        return usersRepository.findByUsername(username.toLowerCase())
                .map(user -> new UserResponseDTO(
                        user.getUsername(),
                        user.getEmail(),
                        user.getRole(),
                        user.getCreatedAt(),
                        user.isEnabled()
                ))
                .orElseThrow(() -> new IllegalArgumentException("Usuário não encontrado"));
    }

}
