package com.alumni.job.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import com.alumni.job.entity.Application;
import com.alumni.job.repository.ApplicationRepository;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ApplicationService {
    private final ApplicationRepository applicationRepository;

    public Application apply(Application application) {
        return applicationRepository.save(application);
    }

    public List<Application> getApplications() {
        return applicationRepository.findAll();
    }
}