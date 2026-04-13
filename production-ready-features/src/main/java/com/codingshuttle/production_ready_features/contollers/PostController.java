package com.codingshuttle.production_ready_features.contollers;


import com.codingshuttle.production_ready_features.dto.PostDto;
import com.codingshuttle.production_ready_features.services.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping(path = "/posts")
@RequiredArgsConstructor
public class PostController {
    private final PostService postService;

    @GetMapping
    public List<PostDto>getAllPosts(){
        return postService.getAllPosts();
    }

    @GetMapping(path = "/{postId}")
   public PostDto getPostById(@PathVariable Long postId){
        return postService.getPostById(postId);
    }

    @PostMapping
    public PostDto createdNewPost(@RequestBody PostDto inputPost){
        return postService.createNewPost(inputPost);
    }

    @DeleteMapping
    public String deletePost(){
        return "Post deleted";
    }
}
