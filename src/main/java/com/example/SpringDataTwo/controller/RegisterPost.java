package com.example.SpringDataTwo.controller;


import com.example.SpringDataTwo.DTO.PostDTO;
import com.example.SpringDataTwo.service.UserRegisterServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegisterPost {

   private final UserRegisterServices userRegisterServices;

   @PostMapping("/registerPost")
   public ResponseEntity<String> registerPost(@RequestBody PostDTO postDTO) {
        userRegisterServices.postRegisterService(postDTO);
        return ResponseEntity.status(HttpStatus.CREATED).body(postDTO.toString());
    }
}
