package org.todoapp.services;

import org.springframework.stereotype.Service;
import org.todoapp.data.models.UserRegistration;
import org.todoapp.data.repositories.AuthRepository;
import org.todoapp.dtos.requests.SignInRequest;
import org.todoapp.dtos.requests.SignUpRequest;
import org.todoapp.dtos.responses.SignInResponse;
import org.todoapp.dtos.responses.SignUpResponse;
import org.todoapp.exceptions.InvalidSignUpException;
import org.todoapp.utils.HashPassword;

@Service
public class RecordService{

    private final AuthRepository authRepository;
    public RecordService(AuthRepository authRepository) {
        this.authRepository = authRepository;
    }

    public SignUpResponse signUp(SignUpRequest signUpRequest){
        if(authRepository.findByEmail(signUpRequest.getEmail()).isPresent()){
            throw new InvalidSignUpException("Email already exists");
        }

        String hashedPassword = HashPassword.hashPassword(signUpRequest.getPassword());

        UserRegistration userRegistration = new UserRegistration();
        userRegistration.setEmail(signUpRequest.getEmail());
        userRegistration.setUserName(signUpRequest.getUserName());
        userRegistration.setPassword(hashedPassword);
        authRepository.save(userRegistration);

        SignUpResponse signUpResponse = new SignUpResponse();
        signUpResponse.setUserName(userRegistration.getUserName());
        signUpResponse.setMessage("Registration successful");

        return signUpResponse;
    }

    public SignInResponse signIn(SignInRequest signInRequest){
        UserRegistration userRegistration = authRepository.findByEmail(signInRequest.getEmail())
                .orElseThrow(() -> new InvalidSignUpException("Invalid email or password"));

        if(!HashPassword.checkPassword(signInRequest.getPassword(), userRegistration.getPassword())){
            throw new InvalidSignUpException("Invalid credentials");
        }

        SignInResponse signInResponse = new SignInResponse();
        signInResponse.setUserName(userRegistration.getUserName());
        signInResponse.setMessage("Login successful");

        return signInResponse;
    }

}

