package com.example.hackathon.model.dto.response;

import com.example.hackathon.model.entity.Status;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PostResponse {
    private Long id;
    private String username;
    private String content;
    private Integer likes;
    private Status status;
    private Boolean is_delete = false;
}
