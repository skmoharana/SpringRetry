package com.spring.retry;

import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.retry.support.RetrySynchronizationManager;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.Date;

@Service
public class HelloWorldService {

   @Retryable( value =Exception.class, maxAttempts = 3, backoff = @Backoff(delay = 1000))
    public String getGreetings(String s)  {
       System.out.println("Retry Number: "+ RetrySynchronizationManager.getContext().getRetryCount());

       System.out.println("Testing"+ Instant.now());
        return s.toLowerCase();
    }


}
