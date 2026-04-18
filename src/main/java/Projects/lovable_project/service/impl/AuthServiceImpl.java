package Projects.lovable_project.service.impl;

import Projects.lovable_project.dto.AuthResponce;
import Projects.lovable_project.dto.LoginRequest;
import Projects.lovable_project.dto.SignUpRequest;
import Projects.lovable_project.service.AuthService;
import org.springframework.stereotype.Service;

@Service
public class AuthServiceImpl implements AuthService {
    @Override
    public AuthResponce signUp(SignUpRequest request) {
        return null;
    }

    @Override
    public AuthResponce Login(LoginRequest request) {
        return null;
    }
}
