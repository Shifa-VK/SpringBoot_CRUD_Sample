package com.example.demo.service;

import com.example.demo.model.User;
import com.example.demo.repository.UserRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class GreetingService {
    @Autowired
    private UserRepository userRepository;
    public String greet(){
        return "Hi Shifu";
    }
    public String sayHello(){
        return "Hi Pinka";
    }
    public String greetUser(String name, String age) {
        return "Hi "  +name + " "+ age;
    }

    public String getName(String name){
        return "hey..." + name;
    }

    public String getAge(String name, String age){
        return "Welcome " + name + " " + age;
    }

    public User addUser(User user){
        return userRepository.save(user);
    }
    public List<User> saveUsers(List<User> users){
        return userRepository.saveAll(users);
    }
    public void deleteUser(Long id){
         userRepository.deleteById(id);
    }

    public List<User> getUsers(){
        return userRepository.findAll();
    }

    public User updateUser(Long id, User userDetails){
        User user = userRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("User not found"));
        user.setName(userDetails.getName());
        user.setAge(userDetails.getAge());
        return userRepository.save(user);
    }

    public List<User> getUserAbove29(Integer age){
        return userRepository.findByAgeGreaterThan(age);
    }
}
