package com.bongster.jobListing.controller;

import com.bongster.jobListing.model.JobPost;
import com.bongster.jobListing.repository.JobPostRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/posts")
public class JobPostController {

    @Autowired
    private JobPostRepository repo;

    @GetMapping
    public List<JobPost> getAllPosts() {
        return repo.findAll();
    }

    @PostMapping
    public JobPost addPost(@RequestBody JobPost post) {
        return repo.save(post);
    }

    @PutMapping
    public JobPost updatePost(@RequestBody JobPost post) {
        return repo.save(post);
    }

    @DeleteMapping("/{postId}")
    public void deletePost(@PathVariable String postId) {
        repo.deleteById(postId);
    }
}
