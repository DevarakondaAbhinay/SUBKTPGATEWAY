/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.subk.util;

import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;

/**
 *
 * @author Saiampolu
 */
public class RateLimiter {
    private static final Map<String, UserRequestData> requestMap = new HashMap<>();
    private static Map<String, Queue<Long>> userRequests = new HashMap<>();
    private static final int MAX_REQUESTS = 10;  // Max requests allowed
    private static final long TIME_WINDOW = 60 * 1000;  // 1 minute time window in milliseconds
    
    private static final int MAX_OTP_REQUESTS = 3;
    // Time window in milliseconds (e.g., 5 minutes)
    private static final long TIME_WINDOW_FOR_OTP = 5 * 60 * 1000;

    public static boolean isRateLimited(String ip) {
        long currentTime = System.currentTimeMillis();
        UserRequestData data = requestMap.get(ip);
        if (data == null) {
            // If there is no data, allow the request and add it
            requestMap.put(ip, new UserRequestData(currentTime, 1));
            return false;
        }

        // If the time window has passed, reset the counter
        if (currentTime - data.timestamp > TIME_WINDOW) {
            requestMap.put(ip, new UserRequestData(currentTime, 1));
            return false;
        }

        // If the request count exceeds the limit, reject the request
        if (data.count >= MAX_REQUESTS) {
            return true;  // Rate limit exceeded
        }

        // Otherwise, increment the request count
        data.count++;
        return false;
    }

    // Helper class to store the count and timestamp of requests
    static class UserRequestData {
        long timestamp;
        int count;

        public UserRequestData(long timestamp, int count) {
            this.timestamp = timestamp;
            this.count = count;
        }
    }
    
    public static boolean isOtpRequestAllowed(String userId) {
        long currentTime = System.currentTimeMillis();
        
        // Retrieve the queue of request timestamps for the user
        Queue<Long> timestamps = userRequests.getOrDefault(userId, new LinkedList<>());
        
        // Remove requests that are outside the time window
        while (!timestamps.isEmpty() && currentTime - timestamps.peek() > TIME_WINDOW_FOR_OTP) {
            timestamps.poll();
        }

        // If the user has made fewer requests than the maximum allowed, allow the request
        if (timestamps.size() < MAX_OTP_REQUESTS) {
            timestamps.offer(currentTime); // Add the current timestamp
            userRequests.put(userId, timestamps); // Update the user's request history
            return true;
        }

        // If the number of requests exceeds the limit, deny the request
        return false;
    }
}
