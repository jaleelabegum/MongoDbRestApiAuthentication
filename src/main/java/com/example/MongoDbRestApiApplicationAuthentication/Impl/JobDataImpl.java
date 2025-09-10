package com.example.MongoDbRestApiApplicationAuthentication.Impl;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;
import com.example.MongoDbRestApiApplicationAuthentication.Repository.JobRepository;
import com.example.MongoDbRestApiApplicationAuthentication.Service.JobDataService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JobDataImpl implements JobDataService {

    @Autowired
    private JobRepository jobRepository;
    @Override
    public JobData addJob(JobData jobData) {
        return jobRepository.save(jobData);
    }

    @Override
    public void deleteJobsByIds(List<Integer> ids) {
        jobRepository.deleteAllByIdIn(ids);
    }

    public List<JobData> addJobs(List<JobData> jobDataList) {
        return jobRepository.saveAll(jobDataList);
    }
}
