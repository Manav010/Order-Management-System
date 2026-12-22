package com.manavcodes.userservice.service;


import com.manavcodes.userservice.dto.UserRequest;
import com.manavcodes.userservice.dto.UserResponse;
import com.manavcodes.userservice.entity.User;
import com.manavcodes.userservice.exception.DuplicateEmailExcaption;
import com.manavcodes.userservice.exception.UserNotFoundException;
import com.manavcodes.userservice.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Locale;

@Service
@RequiredArgsConstructor
@Transactional(readOnly = true)
public class UserService {

    public final UserRepository userRepository;

    //Create User
    @Transactional
    public UserResponse createUser(UserRequest request){
        String email = normalizeEmail(request.email());
        if(userRepository.existsByEmail(email)){
            throw new DuplicateEmailExcaption("User already exists with thi email"+email);
        }
        User user = new User();
        user.setName(request.name().trim());
        user.setEmail(email);
        user.setPhone(request.phone());

        User savedUser = userRepository.save(user);
        return  mapToResponse( savedUser);
    }

    private UserResponse mapToResponse(User user){
        return new UserResponse(
                user.getId(),
                user.getName(),
                user.getPhone(),
                user.getEmail()

        );
    }

    private String normalizeEmail(String email){
        return email.trim().toLowerCase(Locale.ROOT);
    }


    //Get all users

    public List<UserResponse> getAllUsers(){
      return  userRepository.findAll().stream()
                .map(this::mapToResponse)
                .toList();
    }
    //Get User by ID
    public UserResponse getUsersById(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with this id: "+id));
    return mapToResponse(user);
    }

    //Update User
    public UserResponse updateUser(Long id , UserRequest request){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with this id: "+id));
        String email = normalizeEmail(request.email());
        if(userRepository.existsByEmailAndIdNot(email, id)){
            throw new DuplicateEmailExcaption("Email already used  by other user: "+email);
        }
        user.setName(request.name().trim());
        user.setPhone(request.phone());
        user.setEmail( email);
        User Updateuser = userRepository.save(user);
        return mapToResponse(Updateuser);

    }

    @Transactional
    public void deleteUser(Long id){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new UserNotFoundException("User not found with this id: "+id));
        userRepository.delete(user);
    }


}

