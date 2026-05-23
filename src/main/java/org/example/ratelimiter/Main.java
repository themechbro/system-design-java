package org.example.ratelimiter;

public class Main {
    public static void main(String args[]) throws InterruptedException{
        TokenBucketRateLimiter limiter =  new TokenBucketRateLimiter(5, 2);
        System.out.println("=== Token Bucket Rate Limiter ===");

        for(int i=1; i<=8; i++){
            System.out.println("Request"+ i + ":" + (limiter.allowRequest()? "ALLOWED" : "BLOCKED"));
        }
        System.out.println("\nWaiting 2 seconds for refill...\n");
        Thread.sleep(2000);

        for (int i = 9; i <= 13; i++) {
            System.out.println("Request " + i + ": " + (limiter.allowRequest() ? "ALLOWED" : "BLOCKED"));
        }


        System.out.println("\n=== Sliding Window Rate Limiter ===");

// 5 requests per 3 seconds
        SlidingWindowRateLimiter swLimiter = new SlidingWindowRateLimiter(5, 3000);

        for (int i = 1; i <= 7; i++) {
            System.out.println("Request " + i + ": " + (swLimiter.allowRequest() ? "ALLOWED" : "BLOCKED"));
        }

        System.out.println("\nWaiting 3 seconds...\n");
        Thread.sleep(3000);

        for (int i = 8; i <= 11; i++) {
            System.out.println("Request " + i + ": " + (swLimiter.allowRequest() ? "ALLOWED" : "BLOCKED"));
        }

    }
}
