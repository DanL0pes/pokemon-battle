package daniel.sousa.pokemon_battle.service;

import daniel.sousa.pokemon_battle.dto.LoginRequest;
import daniel.sousa.pokemon_battle.dto.LoginResponse;
import daniel.sousa.pokemon_battle.dto.UserRequest;
import daniel.sousa.pokemon_battle.dto.UserResponse;
import daniel.sousa.pokemon_battle.entity.User;
import daniel.sousa.pokemon_battle.exception.EmailAlreadyExistsException;
import daniel.sousa.pokemon_battle.exception.EntityNotFoundException;
import daniel.sousa.pokemon_battle.exception.InvalidPasswordException;
import daniel.sousa.pokemon_battle.mapper.UserMapper;
import daniel.sousa.pokemon_battle.repository.UserRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class AuthService {
    private final UserRepository repository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository repository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.repository = repository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    public UserResponse register(UserRequest userRequest) {
        if (repository.existsByEmail(userRequest.getEmail()))
            throw new EmailAlreadyExistsException(userRequest.getEmail());

        User mappedUser = UserMapper.toEntity(userRequest);
        mappedUser.setPassword(passwordEncoder.encode(userRequest.getPassword()));

        User registeredUser = repository.save(mappedUser);

        return UserMapper.toResponse(registeredUser);
    }

    public LoginResponse login(LoginRequest userRequest) {
        User user = repository.findByEmail(userRequest.getEmail())
                .orElseThrow(() -> new EntityNotFoundException("User", userRequest.getEmail()));

        if (!passwordEncoder.matches(userRequest.getPassword(), user.getPassword()))
            throw new InvalidPasswordException();

        LoginResponse tokenResponse = new LoginResponse();

        tokenResponse.setToken(jwtService.generateToken(user));
        return tokenResponse;
    }
}
