package com.example.first_all.user;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
public class auth_service {

    private final UserRepo userRepo;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;

    public auth_service(
            UserRepo userRepo,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager
    ) {
        this.userRepo = userRepo;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
    }

    public user_response register(RegisterRequest request) {

        if (userRepo.existsByName(request.getUsername())) {
            throw new RuntimeException("Username already exists");
        }

        user user = new user();

        user.setName(request.getUsername());

        user.setPassword(
                passwordEncoder.encode(request.getPassword())
        );

        user savedUser = userRepo.save(user);

        return new user_response(
                savedUser.getId(),
                savedUser.getName()
        );
    }

    public String login(LoginRequest request) {

        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getUsername(),
                        request.getPassword()
                )
        );

        return "Login successful";
    }
}