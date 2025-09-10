package com.example.MongoDbRestApiApplicationAuthentication.Repository;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;
import com.mongodb.client.MongoClient;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.mongodb.core.convert.MongoConverter;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.List;
import java.util.Arrays;
import org.bson.Document;
//import com.mongodb.MongoClient;
//import com.mongodb.MongoClientURI;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import org.bson.conversions.Bson;
import java.util.concurrent.TimeUnit;
import org.bson.Document;
import com.mongodb.client.AggregateIterable;

@Component
public class SearchDataRepoImpl implements SearchDataRepo{

    @Autowired
    MongoClient client;

    @Autowired
    MongoConverter converter;

    @Override
    public List<JobData> findData(String text) {
        final List<JobData> datas = new ArrayList<>();

        MongoDatabase database = client.getDatabase("JobDescription");
        MongoCollection<Document> collection = database.getCollection("JobPost");
        AggregateIterable<Document> result = collection.aggregate(Arrays.asList(new Document("$search",
                        new Document("text",
                                new Document("query", text)
                                        .append("path", "Technology"))),
                new Document("$sort",
                        new Document("Experience", 1L)),
                new Document("$limit", 5L)));
        result.forEach(doc->datas.add(converter.read(JobData.class,doc)));
        return datas;



    }
}
