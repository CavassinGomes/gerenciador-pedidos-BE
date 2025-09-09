package com.gicavassini.gerenciador_pedidos.service;

import com.gicavassini.gerenciador_pedidos.exception.InvalidCredentialException;
import com.gicavassini.gerenciador_pedidos.exception.UserAlreadyExistsException;
import com.gicavassini.gerenciador_pedidos.model.Role;
import com.gicavassini.gerenciador_pedidos.model.User;
import com.gicavassini.gerenciador_pedidos.repository.UserRepository;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Date;
import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

@Service
public class AuthService {
    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${jwt.secret}")
    private String jwtSecret;
    private Key key;

    @Value("${jwt.expiration-ms}")
    private long jwtExpirationMs;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder) {
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @PostConstruct
    public void init(){
        this.key = Keys.hmacShaKeyFor(jwtSecret.getBytes(StandardCharsets.UTF_8));
    }

    public User register(String userName, String password, Set<Role> roles){
      if(userRepository.findByUserName(userName).isPresent()){
        throw new UserAlreadyExistsException();
      }

      User user = new User();
      user.setUserName(userName);
      user.setPassword(passwordEncoder.encode(password));
      user.setRoles(roles != null ? roles : new HashSet<>(Set.of(Role.ROLE_SELLER)));

      return userRepository.save(user);
    }

    public String login (String userName, String password){
        Optional<User> userOpt = userRepository.findByUserName(userName);
        if(userOpt.isEmpty() || !passwordEncoder.matches(password, userOpt.get().getPassword())){
            throw new InvalidCredentialException();
        }

        User user = userOpt.get();
        return generateToken(user);
    }

    private String generateToken(User user) {
        return Jwts.builder()
                .setSubject(user.getUserName())
                .claim("roles", user.getRoles())
                .setIssuedAt(new Date())
                .setExpiration(new Date(System.currentTimeMillis() + jwtExpirationMs))
                .signWith(key, SignatureAlgorithm.HS512)
                .compact();
    }
}
