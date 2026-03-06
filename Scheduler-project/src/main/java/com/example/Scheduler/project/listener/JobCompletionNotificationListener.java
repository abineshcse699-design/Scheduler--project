package com.example.Scheduler.project.listener;

import org.springframework.batch.core.JobExecution;
import org.springframework.batch.core.JobExecutionListener;
import org.springframework.stereotype.Component;

@Component
public class JobCompletionNotificationListener implements JobExecutionListener {

    @Override
    public void beforeJob(JobExecution jobExecution) {
        System.out.println("JOB STARTED");
    }

    @Override
    public void afterJob(JobExecution jobExecution) {
        System.out.println("JOB FINISHED");
    }
}