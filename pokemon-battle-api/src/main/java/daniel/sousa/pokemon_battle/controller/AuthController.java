package daniel.sousa.pokemon_battle.controller;

import daniel.sousa.pokemon_battle.dto.LoginRequest;
import daniel.sousa.pokemon_battle.dto.LoginResponse;
import daniel.sousa.pokemon_battle.dto.UserRequest;
import daniel.sousa.pokemon_battle.dto.UserResponse;
import daniel.sousa.pokemon_battle.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/auth")
public class AuthController {
    private final AuthService service;

    public AuthController(AuthService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<UserResponse> register(
            @RequestBody @Valid UserRequest userRequest
    ) {
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(service.register(userRequest));
    }

    @PostMapping("/login")
    public ResponseEntity<LoginResponse> login(
            @RequestBody @Valid LoginRequest loginRequest
    ) {
        return ResponseEntity.ok(service.login(loginRequest));
    }
}
