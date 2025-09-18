package com.alumni.job.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.alumni.job.entity.Job;
import com.alumni.job.repository.JobRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class JobService {
    private final JobRepository jobRepository;

    public Job postJob(Job job) {
        return jobRepository.save(job);
    }

    public List<Job> getAllJobs() {
        return jobRepository.findAll();
    }
}
