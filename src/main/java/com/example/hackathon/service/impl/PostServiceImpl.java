package com.example.hackathon.service.impl;

import com.example.hackathon.exception.ResourceNotFoundException;
import com.example.hackathon.model.dto.request.PostRequest;
import com.example.hackathon.model.dto.response.PostResponse;
import com.example.hackathon.model.entity.Post;
import com.example.hackathon.repository.IPostRepository;
import com.example.hackathon.service.IPostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PostServiceImpl implements IPostService {
    private final IPostRepository postRepository;


    PostResponse mapToPost(Post post){
        return new PostResponse(
                post.getId(),
                post.getUsername(),
                post.getContent(),
                post.getLikes(),
                post.getStatus(),
                post.getIs_delete()
        );
    }


    @Override
    public List<PostResponse> getPosts() {
        List<Post> posts = postRepository.findAll();
        return posts.stream().map(this::mapToPost).toList();
    }


    @Override
    public PostResponse addPost(PostRequest postRequest) {
        Post post = new Post();
        post.setUsername(postRequest.getUsername());
        post.setContent(postRequest.getContent());
        post.setLikes(postRequest.getLikes());
        post.setStatus(postRequest.getStatus());
        post.setIs_delete(false);
        postRepository.save(post);
        return mapToPost(post);
    }


    @Override
    public PostResponse updatePostByPut(Long id, PostRequest postRequest) {
        Post check = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("ID không tồn tại"));
        check.setUsername(postRequest.getUsername());
        check.setContent(postRequest.getContent());
        check.setLikes(postRequest.getLikes());
        check.setStatus(postRequest.getStatus());
        postRepository.save(check);
        return mapToPost(check);
    }


    @Override
    public PostResponse updatePostByPatch(Long id, PostRequest postRequest) {
        Post check = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("ID không tồn tại"));
        if (postRequest.getUsername() != null) {
            check.setUsername(postRequest.getUsername());
        }
        if (postRequest.getContent() != null) {
            check.setContent(postRequest.getContent());
        }
        if (postRequest.getLikes() != null) {
            check.setLikes(postRequest.getLikes());
        }
        if (postRequest.getStatus() != null) {
            check.setStatus(postRequest.getStatus());
        }
        postRepository.save(check);
        return mapToPost(check);
    }


    @Override
    public void deletePost(Long id) {
        Post check = postRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("ID không tồn tại"));
        check.setIs_delete(true);
        postRepository.save(check);
    }
}
