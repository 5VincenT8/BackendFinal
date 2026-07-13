package com.example.almacen.infrastructure.in.controller;


import com.example.almacen.infrastructure.in.dto.Request.LoginRequest;
import com.example.almacen.infrastructure.in.dto.Response.AuthResponse;
import com.example.almacen.infrastructure.out.entity.UsuarioRoleJpaEntity;
import com.example.almacen.infrastructure.out.repository.UsuarioRoleJpaRepository;
import com.example.almacen.infrastructure.security.Service.BlacklistService;
import com.example.almacen.infrastructure.security.Service.JwtService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/almacen/auth")
public class AuthController {

    private final AuthenticationManager authenticationManager;
    private final JwtService jwtService;
    private final UserDetailsService userDetailsService;
    private final BlacklistService blacklistService;

    public AuthController(AuthenticationManager authenticationManager, JwtService jwtService,
                          UserDetailsService userDetailsService, BlacklistService blacklistService) {
        this.authenticationManager = authenticationManager;
        this.jwtService = jwtService;
        this.userDetailsService = userDetailsService;
        this.blacklistService = blacklistService;
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest request, HttpServletResponse response) {

        try {
            System.out.println("Intentando autenticar a: " + request.username());

            // 1. Validar credenciales
            authenticationManager.authenticate(
                    new UsernamePasswordAuthenticationToken(request.username(), request.password())
            );

            // 2. Cargar usuario
            UserDetails user = userDetailsService.loadUserByUsername(request.username());
            String role = user.getAuthorities().iterator().next().getAuthority();

            // 3. Generar Token
            String token = jwtService.generateToken(user.getUsername(), role);

            ResponseCookie cookie = ResponseCookie.from("authToken", token)
                    .httpOnly(true)
                    .secure(false) // Asegúrate de tener HTTPS o configurar 'secure(false)' en desarrollo local
                    .path("/")
                    .maxAge(14400) // 4 hora
                    .sameSite("None") //sameSite("Strict") esto es
                    .build();

            // 5. Enviar la cookie en la respuesta y devolver el rol (ya no hace falta el token en el body)
            return ResponseEntity.ok()
                    .header(HttpHeaders.SET_COOKIE, cookie.toString())
                    .body(new AuthResponse("Login exitoso", role));

//            return ResponseEntity.ok(new AuthResponse(token));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
        }
//        } catch (org.springframework.security.core.AuthenticationException e) {
//            System.out.println("ERROR DE AUTENTICACION: " + e.getMessage());
//            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Credenciales incorrectas");
//        } catch (Exception e) {
//            System.out.println("ERROR INESPERADO: " + e.getMessage());
//            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
//        }
    }


    @PostMapping("/logout")
    public ResponseEntity<String> logout(HttpServletRequest request, HttpServletResponse response) {
//        String authHeader = request.getHeader("Authorization");
//        if (authHeader != null && authHeader.startsWith("Bearer ")) {
//            String token = authHeader.substring(7);
//            blacklistService.blacklistToken(token);
//            return ResponseEntity.ok("Sesión cerrada y token invalidado");
//        }
//        return ResponseEntity.badRequest().body("No se encontró el token");
//    }
        if (request.getCookies() != null) {
            for (jakarta.servlet.http.Cookie cookie : request.getCookies()) {
                if ("authToken".equals(cookie.getName())) {
                    blacklistService.blacklistToken(cookie.getValue());
                    break;
                }
            }
        }

        // 2. Limpiar la cookie del navegador
        ResponseCookie cookie = ResponseCookie.from("authToken", null)
                .httpOnly(true)
                .secure(true)
                .path("/")
                .maxAge(0) // Expira inmediatamente
                .build();

        return ResponseEntity.ok()
                .header(HttpHeaders.SET_COOKIE, cookie.toString())
                .body("Sesión cerrada correctamente");
    }
}
