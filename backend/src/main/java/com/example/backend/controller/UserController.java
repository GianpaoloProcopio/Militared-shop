package com.example.backend.controller;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.example.backend.entity.UserEntity;
import com.example.backend.security.JwtUtil;
import com.example.backend.service.JwtService;
import com.example.backend.service.UserService;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseAuthException;
import com.google.firebase.auth.FirebaseToken;
import java.util.Map;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseCookie;
import java.time.Duration;
import com.example.backend.dto.UserDto;

@RestController
@RequestMapping("/api/users")
@CrossOrigin(origins = "http://localhost:4200", allowCredentials = "true")
public class UserController {
    
    @Autowired
    private UserService userService;

    @Autowired
    private JwtUtil jwtUtil;

    @Autowired
    private JwtService jwtService;

    private ResponseEntity<UserDto> createToken(UserEntity user){
        String jwt = jwtUtil.generateToken(user.getUid());

        ResponseCookie cookie = ResponseCookie.from("jwt", jwt)
            .httpOnly(true)            
            .secure(true)          
            .path("/")
            .maxAge(Duration.ofHours(2))
            .sameSite("Strict")
            .build();

        return ResponseEntity.ok().header("Set-Cookie", cookie.toString()).body(new UserDto(user));
    }

    private ResponseEntity<?> createUser(String uid, String nome, String cognome){

        UserEntity user = new UserEntity();
        user.setUid(uid);
        user.setNome(nome);
        user.setCognome(cognome);
        user = userService.register(user);
        return createToken(user);
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(@RequestBody Map<String, String> body){
        
        String tokenUid = body.get("token");
        FirebaseToken decodedToken;

        try {
            decodedToken = FirebaseAuth.getInstance().verifyIdToken(tokenUid);
        } catch (FirebaseAuthException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Token Firebase non valido - " + e.getMessage()));
        }

        String uid = decodedToken.getUid();
        
        return createUser(uid, body.get("nome"), body.get("cognome"));
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> body) {
        
        String firebaseToken = body.get("token");
       
        FirebaseToken decodedToken;
        try {
            decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
        } catch (FirebaseAuthException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Login fallito: token Firebase non valido - " + e.getMessage()));
        }
    
        UserEntity user = userService.findByUid(decodedToken.getUid());

        return createToken(user);

    }

    @PostMapping("/login-google")
    public ResponseEntity<?> loginGoogle(@RequestBody Map<String, String> body){
        
        String firebaseToken = body.get("token");
        FirebaseToken decodedToken;
        
        try {
            decodedToken = FirebaseAuth.getInstance().verifyIdToken(firebaseToken);
        } catch (FirebaseAuthException e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Login fallito: token Firebase non valido - " + e.getMessage()));
        }

        String uid = decodedToken.getUid();

        if(!userService.existsByUid(uid)){
            return createUser(uid, body.get("nome"), body.get("cognome"));
        }else{
            UserEntity user = new UserEntity();
            user.setUid(uid);
            user.setNome(body.get("nome"));
            user.setCognome(body.get("cognome"));
            return createToken(user); 
        }

    }
    

    @GetMapping("/me")
    public ResponseEntity<?> getCurrentUser(@CookieValue(name = "jwt", required = false) String jwt) {
        
        if (jwt == null) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body(Map.of("error", "Token mancante"));
        }

        String uid = jwtService.validateAndGetUsername(jwt); 
        UserEntity user = userService.findByUid(uid);
        return ResponseEntity.ok(user);
    }
}
