package com.example.MongoDbRestApiApplicationAuthentication.Repository;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface JobRepository extends MongoRepository<JobData,Integer>{

    void deleteAllByIdIn(List<Integer> ids);

    @Query("{ 'WorkMode' : { $regex: ?0, $options: 'i' } }")
    List<JobData> findByWorkMode(String WorkMode);

    @Query("{ 'Qualification': { $regex: ?0, $options: 'i' } }")
    List<JobData> findByQualification(String Qualification);

    Page<JobData> findAll(Pageable pageable);







}
