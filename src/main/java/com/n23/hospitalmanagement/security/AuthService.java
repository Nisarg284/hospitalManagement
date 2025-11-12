package com.n23.hospitalmanagement.security;


import com.n23.hospitalmanagement.dto.LoginRequestDto;
import com.n23.hospitalmanagement.dto.LoginResponseDto;
import com.n23.hospitalmanagement.dto.SignupResponseDto;
import com.n23.hospitalmanagement.entity.User;
import com.n23.hospitalmanagement.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
//import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final AuthUtil authUtil;
    private final UserRepository userRepository;
    private final ModelMapper modelMapper;


    public LoginResponseDto login(LoginRequestDto loginRequestDto) {

        Authentication authentication = authenticationManager.authenticate(

                new UsernamePasswordAuthenticationToken(loginRequestDto.getUsername(),loginRequestDto.getPassword())
        );

        User user = (User) authentication.getPrincipal();

        String token = authUtil.generateAccessToken(user);

        return new LoginResponseDto(token, user.getId());

    }

    public SignupResponseDto signup(LoginRequestDto signupRequestDto) {

//        User user = userRepository.findUserByUsername(signupRequestDto.getUsername())
//                .orElseThrow();

        boolean isExists = userRepository.existsByUsername(signupRequestDto.getUsername());

        if (isExists)
        {
            throw new IllegalArgumentException("User already Exists With this username");
        }


        User user = User.builder()
                .username(signupRequestDto.getUsername())
                .password(signupRequestDto.getPassword())
                .build();


        userRepository.save(user);

        return modelMapper.map(user,SignupResponseDto.class);

    }
}
