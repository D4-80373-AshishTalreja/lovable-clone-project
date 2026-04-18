package Projects.lovable_project.service;

import Projects.lovable_project.dto.AuthResponce;
import Projects.lovable_project.dto.LoginRequest;
import Projects.lovable_project.dto.SignUpRequest;


public interface AuthService {
    AuthResponce signUp(SignUpRequest request);

    AuthResponce Login(LoginRequest request);
}
