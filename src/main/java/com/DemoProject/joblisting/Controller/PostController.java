package com.DemoProject.joblisting.Controller;

import com.DemoProject.joblisting.Entity.Post;
import com.DemoProject.joblisting.Service.PostService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController(value = "/api/posts")
public class PostController {

    private PostService service;

    public PostController(PostService service){
        this.service = service;
    }

    @GetMapping
    public List<Post> getAllPosts(){
        return service.getAllPosts();
    }

    @GetMapping("{text}")
    public List<Post> search(@PathVariable("text") String text){
        return service.search(text);
    }
}
