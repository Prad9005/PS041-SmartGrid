package com.gridpulse.auth;
import org.springframework.web.bind.annotation.*;
import java.util.Map;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.security.Keys;
import java.nio.charset.StandardCharsets;
import java.util.Date;
import javax.crypto.SecretKey;
@RestController @RequestMapping("/api/auth")
public class AuthController {
 private final SecretKey key=Keys.hmacShaKeyFor("GridPulse-PS041-Hackathon-Secret-Key-2026-At-Least-32-Bytes".getBytes(StandardCharsets.UTF_8));
 @PostMapping("/login") public Map<String,String> login(@RequestBody LoginRequest request){
  // Demo credentials for local hackathon testing. Replace with persisted users + password hashing before production.
  if(!((request.username().equals("admin") && request.password().equals("admin123")) || (request.username().equals("user") && request.password().equals("user123")))) throw new org.springframework.web.server.ResponseStatusException(org.springframework.http.HttpStatus.UNAUTHORIZED,"Invalid credentials");
  String role=request.username().equals("admin")?"ADMIN":"USER";
  String token=Jwts.builder().subject(request.username()).claim("role",role).issuedAt(new Date()).expiration(new Date(System.currentTimeMillis()+3600000)).signWith(key).compact();
  return Map.of("token",token,"tokenType","Bearer","role",role,"expiresIn","3600 seconds");
 }
 public record LoginRequest(String username,String password){}
}
