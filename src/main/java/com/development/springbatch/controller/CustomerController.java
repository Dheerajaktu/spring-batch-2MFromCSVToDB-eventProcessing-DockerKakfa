package com.development.springbatch.controller;


import com.development.springbatch.repository.CustomerRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.batch.core.*;
import org.springframework.batch.core.launch.JobLauncher;
import org.springframework.batch.core.repository.JobExecutionAlreadyRunningException;
import org.springframework.batch.core.repository.JobInstanceAlreadyCompleteException;
import org.springframework.batch.core.repository.JobRestartException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.time.Duration;

@Slf4j
@RestController
@RequestMapping("/api/jobs")
public class CustomerController {

    @Autowired
    private JobLauncher jobLauncher;
    @Autowired
    private Job job;
    @Autowired
    private CustomerRepository customerRepository;


    @PostMapping("/importCSV")
    public void importCSVFile(){
        JobParameters jobParameters = new JobParametersBuilder()
                .addLong("startTime", System.currentTimeMillis())
                .toJobParameters();

        try {
            log.info("Importing CSV file...STARTED JOB LAUNCHER");
            JobExecution jobExecution = jobLauncher.run(job, jobParameters);
            Duration duration = Duration.between(jobExecution.getStartTime(), jobExecution.getEndTime());
            log.info(".....JOB COMPLETED.....!!!!");
            log.info("Total Time Taken: {} seconds.....", duration.toSeconds());
        } catch (JobExecutionAlreadyRunningException | JobRestartException | JobInstanceAlreadyCompleteException |
                 JobParametersInvalidException e) {
            throw new RuntimeException(e);
        }
    }
}
