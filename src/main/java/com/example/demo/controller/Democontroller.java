package com.example.demo.controller;

import com.example.demo.entity.User;
import com.example.demo.service.DemoServiceimpl;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/Demo")
public class Democontroller {
    @Autowired
    private DemoServiceimpl demoServiceimpl;
      @PostMapping
    public ResponseEntity<User> save(@RequestBody User user){
         User saved = demoServiceimpl.save(user);
         return new ResponseEntity<>(saved,HttpStatus.CREATED);
      }
}
