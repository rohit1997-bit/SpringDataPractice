package com.example.SpringDataTwo.controller;


import com.example.SpringDataTwo.DTO.UserDTO;
import com.example.SpringDataTwo.service.UserRegisterServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class RegisterUser {

      private  final UserRegisterServices userRegisterServices;


      @PostMapping("/registerUser")
      public ResponseEntity<String> registerUser(@RequestBody UserDTO userDTO) {
         userRegisterServices.saveUserDetails(userDTO);
         return ResponseEntity.status(HttpStatus.CREATED).body(userDTO.toString());
    }
}
