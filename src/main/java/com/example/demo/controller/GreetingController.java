package com.example.demo.controller;

import com.example.demo.model.User;
import com.example.demo.service.GreetingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/greeting")
public class GreetingController {

    @Autowired
    private GreetingService greetingService;

    @GetMapping("/shifu")
    public String greet(){
        return greetingService.greet();
    }

    @GetMapping("/pinka")
    public String sayHello(){
        return greetingService.sayHello();
    }

    @PostMapping("/name")
    public String greetUser(String name, String age) {
        return greetingService.greetUser(name, age);
    }

    @PostMapping("/getName")
    public String getName(@RequestParam String name){
        return greetingService.getName(name);
    }

    @PostMapping("/getAge/{name}/{age}")
    public String getAge(@PathVariable String name, @PathVariable String age){
        return greetingService.getAge(name, age);
    }

    @PostMapping("/user")
    public User saveUser(@RequestBody User user){
        return greetingService.addUser(user);
    }

    @PostMapping("/users")
    public List<User> saveUsers(@RequestBody List<User> users){
        return greetingService.saveUsers(users);
    }

    @DeleteMapping("/delete_user/{id}")
    public String delete(@PathVariable Long id){
        greetingService.deleteUser(id);
        return "User Deleted Successfully";
    }

    @GetMapping("/fetch_users")
    public List<User> getUsers(){
        return greetingService.getUsers();
    }

    @PutMapping("/user/{id}")
    public User updateUser(@PathVariable Long id, @RequestBody User user){
        return greetingService.updateUser(id, user);
    }

    @GetMapping("/user_above29/{age}")
    public List<User> getUserAbove29(@PathVariable Integer age){
        return greetingService.getUserAbove29(age);
    }
}

