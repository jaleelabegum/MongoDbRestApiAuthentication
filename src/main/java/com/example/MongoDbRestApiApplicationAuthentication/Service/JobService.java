package com.example.MongoDbRestApiApplicationAuthentication.Service;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;
import com.example.MongoDbRestApiApplicationAuthentication.Repository.JobRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class JobService {

    @Autowired
    private JobRepository jobRepo;

    public void deleteJobById(Integer id){
        jobRepo.deleteById(id);
    }
    public void deleteAllJobs() {
        jobRepo.deleteAll();
    }

    @Transactional
    public List<JobData> updateJobs(List<JobData> jobDataList) {
        // This will update documents if IDs exist, otherwise insert new ones
        return jobRepo.saveAll(jobDataList);
    }

    public List<JobData> findJobsWithSorting(String field, String direction) {
        Sort.Direction sortDirection = direction.equalsIgnoreCase("asc") ? Sort.Direction.ASC : Sort.Direction.DESC;
        Sort sort = Sort.by(sortDirection, field);
        return jobRepo.findAll(sort);
    }

    public List<JobData> getJobsByWorkMode(String workMode) {
        return jobRepo.findByWorkMode(workMode);
    }

    public List<JobData> getJobsByQualification(String Qualification) {
        return jobRepo.findByQualification(Qualification);
    }

    public Page<JobData> getPaginatedJobs(int page, int size) {
        PageRequest pageable = PageRequest.of(page, size);
        return jobRepo.findAll(pageable);
    }

    public Page<JobData> getPaginatedAndSortingJobs(int page, int size, String sortBy, String direction) {
        Sort.Direction sortDirection;

        try {
            sortDirection = Sort.Direction.valueOf(direction.toUpperCase());
        } catch (IllegalArgumentException e) {
            throw new IllegalArgumentException("Invalid sort direction. Use 'ASC' or 'DESC'");
        }

        Pageable pageable = PageRequest.of(page, size, Sort.by(sortDirection, sortBy));
        return jobRepo.findAll(pageable);
    }






}
