package com.example.swaggerdemo.service;

import com.example.swaggerdemo.entity.User;
import com.example.swaggerdemo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {

    public final UserRepository userRepository;

    public UserService(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public  List<User> getUsers(){
        return userRepository.findAll();
    }
    public User getUserById(Long id){
        return userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found with id " + id));
    }
    public User getUserByName(String name){
        return userRepository.findByName(name);
    }
    public User createUser(User user){
        return userRepository.save(user);
    }
    public User updateUser(Long id, User user){
        User user1=getUserById(id);
        user1.setName(user.getName());
        user1.setEmail(user.getEmail());
        return userRepository.save(user1);
    }
    public void deleteUser(Long id){
        userRepository.deleteById(id);
    }

}
