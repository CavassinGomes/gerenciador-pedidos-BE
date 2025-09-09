package com.gicavassini.gerenciador_pedidos.controller;

import com.gicavassini.gerenciador_pedidos.dto.UserDto;
import com.gicavassini.gerenciador_pedidos.model.Role;
import com.gicavassini.gerenciador_pedidos.model.User;
import com.gicavassini.gerenciador_pedidos.service.AuthService;
import com.gicavassini.gerenciador_pedidos.service.UserService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Set;

@RestController
@RequestMapping("/api/users")
public class UserController {

    private final AuthService authService;
    private final UserService userService;

    public UserController(AuthService authService, UserService userService) {
        this.authService = authService;
        this.userService = userService;
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserDto> getById(@PathVariable Long id){
        return userService.findById(id)
                .map(user -> ResponseEntity.ok(new UserDto(user.getId(), user.getUserName(), user.getRoles())))
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping("/register")
    public ResponseEntity<UserDto> register(@RequestParam String userName,
                                            @RequestParam String password,
                                            @RequestParam(required = false) Set<Role> roles) {
        User user = authService.register(userName, password, roles);
        UserDto dto = new UserDto(user.getId(), user.getUserName(), user.getRoles());
        return ResponseEntity.ok(dto);
    }

    // POST /api/users/login - retorna JWT
    @PostMapping("/login")
    public ResponseEntity<String> login(@RequestParam String userName,
                                        @RequestParam String password) {
        String token = authService.login(userName, password);
        return ResponseEntity.ok(token);
    }
}
