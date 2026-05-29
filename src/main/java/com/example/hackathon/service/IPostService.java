package com.example.hackathon.service;

import com.example.hackathon.model.dto.request.PostRequest;
import com.example.hackathon.model.dto.response.PostResponse;

import java.util.List;

public interface IPostService {
    List<PostResponse>  getPosts();
    PostResponse addPost(PostRequest postRequest);
    PostResponse updatePostByPut(Long id , PostRequest postRequest);
    PostResponse updatePostByPatch(Long id , PostRequest postRequest);
    void deletePost(Long id);
}
