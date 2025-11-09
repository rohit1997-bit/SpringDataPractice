package com.example.SpringDataTwo.service;


import com.example.SpringDataTwo.DTO.PostDTO;
import com.example.SpringDataTwo.DTO.PostResponseDTO;
import com.example.SpringDataTwo.Repository.PostRepository;
import com.example.SpringDataTwo.entity.Post;
import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class GETPostDetailServices {
    private final PostRepository postRepository;


    @Transactional
    public PostResponseDTO getPostDetailServices(Long id){

       Post postOne =  postRepository
               .findById(id) .orElseThrow(() -> new RuntimeException("Post Not Found"));

        PostResponseDTO postResponseDTO = new PostResponseDTO();
        postResponseDTO.setTitle(postOne.getTitle());
        postResponseDTO.setContent(postOne.getContent());
        postResponseDTO.setAuthorName(postOne.getUser().getName());

        return postResponseDTO;
    }
}
