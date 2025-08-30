package com.bongster.jobListing.repository;

import com.bongster.jobListing.model.JobPost;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface JobPostRepository extends MongoRepository<JobPost, String> {
}
