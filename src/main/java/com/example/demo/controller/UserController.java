package com.example.demo.controller;

import com.example.demo.repository.model.UserEntity;
import com.example.demo.repository.model.UserRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api")
public class UserController {

    private final UserRepository userRepository;

    public UserController(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    @GetMapping("/users")
    public ResponseEntity<List<UserInfo>> getUsers() {
        List<UserEntity> users = userRepository.findAll();
        List<UserInfo> resultUsers = new ArrayList<>();
        for (UserEntity user : users) {
            resultUsers.add(new UserInfo(user.getId(),user.getFirstName(), user.getLastName()));
        }

        return ResponseEntity.ok(resultUsers);
    }

    @PostMapping("/users")
    public ResponseEntity<UserInfo> createUser(@RequestBody UserInfo userInfo) {
        userRepository.save(new UserEntity(userInfo.getFirstName(), userInfo.getLastName()));
        return ResponseEntity.ok(new UserInfo(userInfo.getId(),userInfo.getFirstName(), userInfo.getLastName()));

    }

    @DeleteMapping("/users")
    public ResponseEntity<Void> deleteUser() {
        userRepository.deleteAll();
        return ResponseEntity.ok().build();
    }

    @PostMapping("/users/lastname")
    public ResponseEntity<Void>  updateLastNameUsers(){
        List<UserEntity> entities = userRepository.findAll();
        for(UserEntity user : entities){
            user.setLastName("Romas");
        }
        userRepository.saveAll(entities);
        return ResponseEntity.ok().build();
    }
    @DeleteMapping("/users/{userId}")
    public ResponseEntity<Void> DeleteUserById(@PathVariable("userId") Long userId){
        userRepository.deleteById(userId);
        return ResponseEntity.ok().build();
    }
    // brand new method
    @PutMapping("/users/{userId}")
    public ResponseEntity<UserInfo> updateUser(@PathVariable("userId") Long userId, @RequestBody UserInfo userInfo) {
        UserEntity userEntity = userRepository.findById(userId).orElse(null);
        userEntity.setFirstName(userInfo.getFirstName());
        userEntity.setLastName(userInfo.getLastName());
        UserEntity savedUser = userRepository.save(userEntity);
        return ResponseEntity.ok(new UserInfo(savedUser.getId(), savedUser.getFirstName(), savedUser.getLastName()));
    }


}
