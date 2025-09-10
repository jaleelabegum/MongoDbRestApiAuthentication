package com.example.MongoDbRestApiApplicationAuthentication.Models;

import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

import javax.annotation.processing.Generated;
import java.util.Arrays;
import java.util.List;

@Document(collection = "JobPost")
public class JobData {

    @Id
    private Integer id;
    private String Description;
    private Integer Experience;
    private List<String> Technology;
    private String Qualification;
    private String WorkMode;

    public Integer getId() {
        return id;
    }

    public void setId(Integer id) {
        this.id = id;
    }

    public String getDescription() {
        return Description;
    }

    public void setDescription(String description) {
        Description = description;
    }

    public Integer getExperience() {
        return Experience;
    }

    public void setExperience(Integer experience) {
        Experience = experience;
    }

    public List<String> getTechnology() {
        return Technology;
    }

    public void setTechnology(List<String> technology) {
        Technology = technology;
    }

    public String getQualification() {
        return Qualification;
    }

    public void setQualification(String qualification) {
        Qualification = qualification;
    }

    public String getWorkMode() {
        return WorkMode;
    }

    public void setWorkMode(String workMode) {
        WorkMode = workMode;
    }

    public JobData(Integer id, String description, Integer experience, List<String> technology, String qualification, String workMode) {
        this.id = id;
        Description = description;
        Experience = experience;
        Technology = technology;
        Qualification = qualification;
        WorkMode = workMode;
    }

    public JobData() {
    }

    @Override
    public String toString() {
        return "JobData{" +
                "id=" + id +
                ", Description='" + Description + '\'' +
                ", Experience=" + Experience +
                ", Technology=" + Technology +
                ", Qualification='" + Qualification + '\'' +
                ", WorkMode='" + WorkMode + '\'' +
                '}';
    }
}
