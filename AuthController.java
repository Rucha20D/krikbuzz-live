package com.krikbuzz.controller;
import com.krikbuzz.model.AppUser; import com.krikbuzz.repository.UserRepository; import com.krikbuzz.security.JwtService; import jakarta.validation.Valid; import jakarta.validation.constraints.*; import org.springframework.http.*; import org.springframework.security.crypto.password.PasswordEncoder; import org.springframework.web.bind.annotation.*; import java.util.Map;
@RestController @RequestMapping("/api/auth") public class AuthController {
 public record Signup(@Email @NotBlank String email,@Size(min=8) String password,@NotBlank String name){} public record Login(@Email String email,@NotBlank String password){}
 private final UserRepository users;private final PasswordEncoder encoder;private final JwtService jwt;
 public AuthController(UserRepository u,PasswordEncoder e,JwtService j){users=u;encoder=e;jwt=j;}
 @PostMapping("/signup") public ResponseEntity<?> signup(@Valid @RequestBody Signup x){if(users.findByEmail(x.email()).isPresent())return ResponseEntity.status(409).body(Map.of("error","Email already registered"));AppUser u=users.save(new AppUser(x.email(),encoder.encode(x.password()),x.name(),"FAN"));return ResponseEntity.ok(Map.of("token",jwt.issue(u.email,u.role),"user",Map.of("id",u.id,"email",u.email,"name",u.name,"role",u.role)));}
 @PostMapping("/login") public ResponseEntity<?> login(@Valid @RequestBody Login x){AppUser u=users.findByEmail(x.email()).orElse(null);if(u==null||!encoder.matches(x.password(),u.passwordHash))return ResponseEntity.status(401).body(Map.of("error","Invalid credentials"));return ResponseEntity.ok(Map.of("token",jwt.issue(u.email,u.role),"user",Map.of("id",u.id,"email",u.email,"name",u.name,"role",u.role)));}
}
