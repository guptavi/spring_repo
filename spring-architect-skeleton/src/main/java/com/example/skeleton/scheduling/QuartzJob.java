package com.example.skeleton.scheduling;

import org.quartz.Job;
import org.quartz.JobExecutionContext;
import org.springframework.stereotype.Component;

@Component
public class QuartzJob implements Job {
    @Override
    public void execute(JobExecutionContext context) {
        // scheduled work
    }
}
