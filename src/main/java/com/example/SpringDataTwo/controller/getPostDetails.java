package com.example.SpringDataTwo.controller;

import com.example.SpringDataTwo.DTO.PostResponseDTO;
import com.example.SpringDataTwo.service.GETPostDetailServices;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
public class getPostDetails {

    private final GETPostDetailServices getPostDetailServices;

    @GetMapping("/getPostInfo/{id}")
    public ResponseEntity<PostResponseDTO> getPostInfo(@PathVariable Long id) {
        PostResponseDTO post = getPostDetailServices.getPostDetailServices(id);
         try {
             return ResponseEntity.status(HttpStatus.OK).body(post);
         }
         catch (Exception e) {
             return ResponseEntity.status(HttpStatus.NOT_FOUND).body(post);
         }
    }

}
