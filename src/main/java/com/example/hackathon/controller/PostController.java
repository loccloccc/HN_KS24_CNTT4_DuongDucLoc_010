package com.example.hackathon.controller;

import com.example.hackathon.model.dto.request.PostRequest;
import com.example.hackathon.model.dto.response.ApiDataResponse;
import com.example.hackathon.model.dto.response.PostResponse;
import com.example.hackathon.service.IPostService;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/posts")
public class PostController {
    private final IPostService postService;

    // lay
    @GetMapping
    public ResponseEntity<ApiDataResponse<List<PostResponse>>> getPosts(){
        return ResponseEntity.ok(
          new ApiDataResponse<>(
                  true,
                  "Lấy danh sách thành công",
                  postService.getPosts()
          )
        );
    }
    // them
    @PostMapping
    public ResponseEntity<ApiDataResponse<PostResponse>> addPost(@Valid @RequestBody PostRequest postRequest){
        return ResponseEntity.ok(
            new ApiDataResponse<>(
                    true,
                    "Thêm dữ liệu thành công",
                    postService.addPost(postRequest)
            )
        );
    }
    // sua toan phan
    @PutMapping("/{id}")
    public ResponseEntity<ApiDataResponse<PostResponse>> updatePost(@PathVariable Long id, @Valid @RequestBody PostRequest postRequest){
        return ResponseEntity.ok(
            new ApiDataResponse<>(
                    true,
                    "Cập nhật thành công ID : " + id,
                    postService.updatePostByPut(id,postRequest)
            )
        );
    }

    // sua tung phan
    @PatchMapping("/{id}")
    public ResponseEntity<ApiDataResponse<PostResponse>> updatePostByPatch(@PathVariable Long id,@RequestBody PostRequest postRequest){
        return ResponseEntity.ok(
            new ApiDataResponse<>(
                    true,
                    "Cập nhật thành công ID : " + id,
                    postService.updatePostByPatch(id,postRequest)
            )
        );
    }

    // xoa
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiDataResponse<PostResponse>> deletePost(@PathVariable Long id){
        postService.deletePost(id);
        return ResponseEntity.ok(
            new ApiDataResponse<>(
                    true,
                    "Xóa thành công ID : " + id,
                    null
            )
        );
    }
}
