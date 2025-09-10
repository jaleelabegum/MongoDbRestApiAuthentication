package com.example.MongoDbRestApiApplicationAuthentication.Repository;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;

import java.util.List;

public interface SearchDataRepo {

    List<JobData> findData(String text);
}
