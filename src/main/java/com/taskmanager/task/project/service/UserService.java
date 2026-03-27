package com.taskmanager.task.project.service;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.taskmanager.task.project.model.User;
import com.taskmanager.task.project.repository.UserRepository;

@Service
public class UserService {
   
    @Autowired UserRepository userRepository ;
    //R
    public List<User> getUserd(){
        return userRepository.findAll();
    }
// C
    public User saveUser( User user){
       return userRepository.save(user);
    }

    public  User find(long id){
      return userRepository.findById(id)
      .orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "User ID " + id + " not found"));
    }
//D
    public void remove(long id){
       if(! userRepository.existsById(id)){
        throw new ResponseStatusException(HttpStatus.NOT_FOUND,"User ID " + id + " not found");
       }
       userRepository.deleteById(id);
    }
//U
    public User update( long id , User user){
        User us = find(id);
        us.setEmployee_name(user.getEmployee_name());
        us.setEmail(user.getEmail());
        return userRepository.save(us);
    }
 
    
}
