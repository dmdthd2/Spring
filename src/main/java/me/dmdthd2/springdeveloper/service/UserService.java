package me.dmdthd2.springdeveloper.service;

import lombok.RequiredArgsConstructor;
import me.dmdthd2.springdeveloper.dao.User;
import me.dmdthd2.springdeveloper.dto.AddUserRequest;
import me.dmdthd2.springdeveloper.repository.UserRepository;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository userRepository;
    private final BCryptPasswordEncoder bCryptPasswordEncoder;

    public Long save(AddUserRequest dto){
        return userRepository.save(User.builder()
                .email(dto.getEmail())
                .password(bCryptPasswordEncoder.encode((dto.getPassword())))
                .build()).getId();



    }
}
