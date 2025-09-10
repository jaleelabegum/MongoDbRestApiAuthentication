package com.example.MongoDbRestApiApplicationAuthentication.Service;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;

import java.util.List;

public interface JobDataService {

    JobData addJob(JobData jobData);

    void deleteJobsByIds(List<Integer> ids);

    List<JobData> addJobs(List<JobData> jobDataList);


}
