package com.ladora.ladora.api.controller;
import com.ladora.ladora.api.dto.AuthRequestDTO;
import com.ladora.ladora.api.dto.AuthResponseDTO;
import com.ladora.ladora.api.dto.UsuarioRequest;
import com.ladora.ladora.api.dto.UsuarioResponse;
import com.ladora.ladora.api.model.Usuario;
import com.ladora.ladora.api.repository.UsuarioRepository;
import com.ladora.ladora.api.security.JwtUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/auth")
public class AuthController {
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final AuthenticationManager authenticationManager;
    private final UserDetailsService userDetailsService;
    private final JwtUtil jwtUtil;

    @Autowired
    public AuthController(
            UsuarioRepository usuarioRepository,
            PasswordEncoder passwordEncoder,
            AuthenticationManager authenticationManager,
            UserDetailsService userDetailsService,
            JwtUtil jwtUtil) {

        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.authenticationManager = authenticationManager;
        this.userDetailsService = userDetailsService;
        this.jwtUtil = jwtUtil;
    }

    //registrar usuario
    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody UsuarioRequest usuarioRequest){
        String correo = usuarioRequest.getCorreo().trim().toLowerCase();
        if (usuarioRepository.findByCorreoIgnoreCase(correo).isPresent()) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body("Este correo ya está registrado.");
        }
        Usuario usuario = usuarioRequest.toEntity();
        usuario.setCorreo(correo);
        usuario.setContrasenia(passwordEncoder.encode(usuarioRequest.getContrasenia()));
        Usuario guardado = usuarioRepository.save(usuario);
        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(UsuarioResponse.fromEntity(guardado));
    }

    //iniciar sesión
    @PostMapping("/login")
    public ResponseEntity<AuthResponseDTO> login(
            @RequestBody AuthRequestDTO authRequest) {
        String correo = authRequest.getCorreo().trim().toLowerCase();
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        correo,
                        authRequest.getContrasenia()));
        UserDetails userDetails = userDetailsService.loadUserByUsername(correo);
        String token = jwtUtil.generateToken(userDetails);
        return ResponseEntity.ok(new AuthResponseDTO(token));
    }
}