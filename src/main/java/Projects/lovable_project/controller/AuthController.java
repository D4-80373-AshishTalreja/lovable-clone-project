package Projects.lovable_project.controller;


import Projects.lovable_project.dto.*;
import Projects.lovable_project.service.AuthService;
import Projects.lovable_project.service.UserService;
import lombok.AccessLevel;
import lombok.RequiredArgsConstructor;
import lombok.experimental.FieldDefaults;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/auth")
@FieldDefaults(level = AccessLevel.PRIVATE)
public class AuthController {
   AuthService authService;
   UserService userService;

   @PostMapping("/signup")
   public ResponseEntity<AuthResponce> signUp(@RequestBody SignUpRequest request){
      return ResponseEntity.ok(authService.signUp(request));
   }

   @PostMapping("/login")
   public ResponseEntity<AuthResponce> login(@RequestBody LoginRequest request){
      return ResponseEntity.ok(authService.Login(request));
   }
   @GetMapping("/me")
   public ResponseEntity<UserProfileResponse> getProfileInfo(){
         Long userId = 1L;
         return ResponseEntity.ok(userService.getProfileInfo(userId));
   }

}
