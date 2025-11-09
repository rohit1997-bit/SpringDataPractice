package com.example.SpringDataTwo.DTO;


import jakarta.persistence.Lob;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PostDTO {

    private String title;

    @Lob
    private String content;

    private Long  userId;
}
