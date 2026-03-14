package org.example.bookreservationapp.service;

import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.example.bookreservationapp.dao.entity.UserEntity;
import org.example.bookreservationapp.dao.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Getter
@Setter
@RequiredArgsConstructor
@Service
public class UserService
{
    private final UserRepository repository;

    public UserEntity createUser(UserEntity user){
       return repository.save(user);
    }

    public List<UserEntity> getAllUsers(){
        return repository.findAll();
    }

    public UserEntity getUserById(Long id){
        return repository.findById(id).orElseThrow(() -> new RuntimeException("User not found"));
    }

}
