package com.example.hackathon.model.dto.response;


import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class ApiDataResponse<T> {
    private boolean success;
    private String message;
    private T data;
}
