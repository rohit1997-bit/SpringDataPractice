package com.example.SpringDataTwo.service;


import com.example.SpringDataTwo.DTO.PostDTO;
import com.example.SpringDataTwo.DTO.UserDTO;
import com.example.SpringDataTwo.Repository.UserRepository;
import com.example.SpringDataTwo.entity.Post;
import com.example.SpringDataTwo.entity.User;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;


@Service
@RequiredArgsConstructor
public class UserRegisterServices {

    private final UserRepository userRepository;

    @Transactional
    public  void saveUserDetails(UserDTO userDTO) {

        User user = new User();
        user.setName(userDTO.getName());
        user.setEmail(userDTO.getEmail());
        user.setPassword(userDTO.getPassword());
        userRepository.save(user);

    }

    @Transactional
    public  void postRegisterService(PostDTO  postDTO) {
       User userUpdate =  userRepository.
               findById(postDTO.getUserId()).orElseThrow(() -> new RuntimeException("User not found by ID"));

        Post post = new Post();
        post.setTitle(postDTO.getTitle());
        post.setContent(postDTO.getContent());
        userUpdate.addPost(post);
        userRepository.save(userUpdate);
    }
}
