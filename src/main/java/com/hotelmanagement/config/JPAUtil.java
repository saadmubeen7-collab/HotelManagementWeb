package com.hotelmanagement.config;

import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

public class JPAUtil {

    private static final EntityManagerFactory entityManagerFactory = Persistence.createEntityManagerFactory("hotel-management-pu");

    public static EntityManagerFactory getEntityManagerFactory() {
        return entityManagerFactory;
    }
}
