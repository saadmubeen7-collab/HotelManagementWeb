package com.hotelmanagement.service;

import com.hotelmanagement.model.entity.Customer;

import java.util.Map;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

public class SessionManager {

    private static final Map<String, Customer> activeSessions = new ConcurrentHashMap<>();

    public static String createSession(Customer customer) {

        String sessionId = UUID.randomUUID().toString();
        activeSessions.put(sessionId, customer);
        return sessionId;
    }

    public static Customer getCustomer(String sessionId) {

        return activeSessions.get(sessionId);
    }

    public static void removeSession(String sessionId) {

        activeSessions.remove(sessionId);
    }
}