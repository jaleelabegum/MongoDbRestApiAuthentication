package com.example.MongoDbRestApiApplicationAuthentication.Controller;

import com.example.MongoDbRestApiApplicationAuthentication.Models.JobData;
import com.example.MongoDbRestApiApplicationAuthentication.Models.User;
import com.example.MongoDbRestApiApplicationAuthentication.Repository.JobRepository;
import com.example.MongoDbRestApiApplicationAuthentication.Repository.SearchDataRepoImpl;

import com.example.MongoDbRestApiApplicationAuthentication.Service.JobDataService;
import com.example.MongoDbRestApiApplicationAuthentication.Service.JobService;
import com.example.MongoDbRestApiApplicationAuthentication.Service.UserService;
import io.swagger.v3.oas.annotations.Hidden;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cache.annotation.Cacheable;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.Arrays;
import java.util.List;

@RestController
public class RestApi {

    @Autowired
    private JobRepository jobRepository;

    @Autowired
    private SearchDataRepoImpl searchDataRepoImpl;

   @Autowired
   private JobService jobService;

   @Autowired
   private JobDataService service;

   @Autowired
   private UserService userService;

    @Hidden
    @RequestMapping(value="/")
    public void redirect(HttpServletResponse response) throws IOException {
        response.sendRedirect("/swagger-ui.html");
    }

    @GetMapping("/hello")
    public String hello() {
        return "Hello Swagger";
    }

    @GetMapping("/fetchAllJobData")
    public List<JobData> getAllJobData(){
        return jobRepository.findAll();
    }


    @Cacheable("jobData")
    @GetMapping("/fetchByName/{text}")
    public List<JobData> getAllDataByName(@PathVariable String text){

        return searchDataRepoImpl.findData(text);

    }

    @DeleteMapping("/deleteById/{id}")
    public ResponseEntity<String> deleteById(@PathVariable Integer id) {
        try {
            jobService.deleteJobById(id);
            return ResponseEntity.ok("JobData with id " + id + " deleted successfully.");
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body("JobData with id " + id + " not found.");
        }
    }

    @PostMapping("/addJobData")
    public JobData addJob(@RequestBody JobData jobData) {
        return service.addJob(jobData);
    }

    @DeleteMapping("/deleteAll")
    public ResponseEntity<String> deleteAllJobs() {
        jobService.deleteAllJobs();
        return ResponseEntity.ok("All job entries deleted successfully.");
    }

    @DeleteMapping("/deleteByIds/{ids}")
    public ResponseEntity<String> deleteJobsByIds(@PathVariable String ids) {
        List<Integer> idList = Arrays.stream(ids.split(","))
                .map(String::trim)
                .map(Integer::parseInt)
                .toList();
        service.deleteJobsByIds(idList);
        return ResponseEntity.ok("Jobs with IDs " + ids + " deleted successfully.");
    }

    @PostMapping("/addListOfJobDatas")
    public List<JobData> addJobs(@RequestBody List<JobData> jobDataList) {
        return service.addJobs(jobDataList); // Update service layer accordingly
    }

    @PutMapping("/updateListOfJobDatas")
    public List<JobData> updateJobs(@RequestBody List<JobData> jobDataList) {
        return jobService.updateJobs(jobDataList);
    }

    @GetMapping("/sorted/{field}/{direction}")
    public ResponseEntity<List<JobData>> getSortedJobs(
            @PathVariable String field,
            @PathVariable String direction) {

        List<JobData> sortedJobs = jobService.findJobsWithSorting(field, direction);
        return ResponseEntity.ok(sortedJobs);
    }

    @GetMapping("/fetchByWorkMode/{WorkMode}")
    public List<JobData> getJobsByWorkMode(@PathVariable String WorkMode) {
        return jobService.getJobsByWorkMode(WorkMode);
    }

    @GetMapping("/fetchByQualification/{Qualification}")
    public List<JobData> getJobsByQualification(@PathVariable String Qualification) {
        return jobService.getJobsByQualification(Qualification);
    }

    @GetMapping("/paginated/{page}/{size}")
    public Page<JobData> getPaginatedJobs(
            @PathVariable int page,
            @PathVariable int size
    ) {
        return jobService.getPaginatedJobs(page, size);
    }

    @GetMapping("/jobs/paginated-sorted/{page}/{size}/{sortBy}/{direction}")
    public Page<JobData> getPaginatedAndSortedJobs(
            @PathVariable int page,
            @PathVariable int size,
            @PathVariable String sortBy,
            @PathVariable String direction) {

        return jobService.getPaginatedAndSortingJobs(page, size, sortBy, direction);
    }

    @PostMapping("/addUsers")
    public ResponseEntity<User> createUser(@RequestBody User user) {
        User createdUser = userService.create(user);
        return ResponseEntity.ok(createdUser);
    }







}
