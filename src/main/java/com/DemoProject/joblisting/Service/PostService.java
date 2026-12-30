package com.DemoProject.joblisting.Service;

import com.DemoProject.joblisting.Entity.Post;
import com.DemoProject.joblisting.Repo.PostRepo;
import com.DemoProject.joblisting.Repo.SearchRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PostService {

    @Autowired
    private PostRepo repo;

    @Autowired
    private SearchRepo srepo;

    public List<Post> getAllPosts() {
        return repo.findAll();
    }

    public List<Post> search(String text) {
        return srepo.findByText(text);
    }
}
