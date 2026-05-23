package org.example.ratelimiter;

import java.util.LinkedList;
import java.util.Queue;

public class SlidingWindowRateLimiter {
    private final int maxRequests;
    private final long windowSizeMs;
    private final Queue <Long> requestTimeStamps;


    public SlidingWindowRateLimiter(int maxRequests, long windowSizeMs){
        this.maxRequests= maxRequests;
        this.windowSizeMs= windowSizeMs;
        this.requestTimeStamps= new LinkedList<>();
    }

    public synchronized boolean allowRequest(){
        long now= System.currentTimeMillis();

        while(!requestTimeStamps.isEmpty() && now-requestTimeStamps.peek()>windowSizeMs){
            requestTimeStamps.poll();
        }

        if(requestTimeStamps.size()<maxRequests){
            requestTimeStamps.add(now);
            return true;
        }
        return false;
    }
}
