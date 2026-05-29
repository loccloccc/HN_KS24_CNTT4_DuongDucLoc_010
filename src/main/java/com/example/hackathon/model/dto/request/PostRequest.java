package com.example.hackathon.model.dto.request;


import com.example.hackathon.model.entity.Status;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
public class PostRequest {
    @NotBlank(message = "Không được để trống")
    private String username;
    @NotBlank(message = "Không được để trống")
    private String content;
    @NotNull(message = "Không được để trống")
    @Min(value = 1,message = "Số like phải lớn hơn 1")
    private Integer likes;
    @NotNull(message = "Không được để trống")
    private Status status;
}
