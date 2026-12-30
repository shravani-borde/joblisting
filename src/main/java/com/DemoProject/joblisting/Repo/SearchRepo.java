package com.DemoProject.joblisting.Repo;

import com.DemoProject.joblisting.Entity.Post;
import org.springframework.stereotype.Component;

import java.util.List;


public interface SearchRepo {
    public List<Post> findByText(String text);
}
