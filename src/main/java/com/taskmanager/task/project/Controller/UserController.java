package com.taskmanager.task.project.Controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.service.annotation.DeleteExchange;

import com.taskmanager.task.project.model.User;
import com.taskmanager.task.project.service.UserService;

import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.PutMapping;




@RestController
@RequestMapping("/empy")
public class UserController{
    @Autowired UserService userService ;

    @PostMapping("/post")
    public User creat(@RequestBody User user){
        return userService.saveUser(user);
    } 
    @GetMapping("/get")
    public List<User> get(){
        return userService.getUserd();
    }
    
    @GetMapping("/get/{id}")
    public User getone(@PathVariable long id) {
        return userService.find(id);
    }

    @PutMapping("update/{id}")
    public User userupdate(@PathVariable long id, @RequestBody User user) {
        return  userService.update(id, user);
    }

    @DeleteMapping("delete/{id}")
    public void delete(@PathVariable long id){
        userService.remove(id);
    }
    

    }
        
