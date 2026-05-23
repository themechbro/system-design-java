package org.example.ratelimiter;

import java.util.concurrent.atomic.AtomicInteger;



public class TokenBucketRateLimiter {
    private final int capacity;
    private final int refillRate; // tokens per second
    private AtomicInteger tokens;
    private long lastRefillTime;

    public TokenBucketRateLimiter(int capacity, int refillRate){
        this.capacity = capacity;
        this.refillRate = refillRate;
        this.tokens = new AtomicInteger(capacity);
        this.lastRefillTime= System.currentTimeMillis();
    }

    public synchronized boolean allowRequest(){
        refill();
        if(tokens.get()>0){
            tokens.decrementAndGet();
            return true;
        }
        return false;
    }

    private void refill(){
        long now= System.currentTimeMillis();
        long elapsed=(now-lastRefillTime)/1000;

        if(elapsed>0){
            int newTokens=(int) (elapsed* refillRate);
            tokens.set(Math.min(capacity, tokens.get()+newTokens));
            lastRefillTime= now;
        }
    }





}
