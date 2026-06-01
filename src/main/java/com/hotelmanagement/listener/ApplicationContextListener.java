package com.hotelmanagement.listener;

import com.hotelmanagement.config.ApplicationConstants;
import com.hotelmanagement.config.JPAUtil;
import jakarta.persistence.EntityManagerFactory;
import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletContextEvent;
import jakarta.servlet.ServletContextListener;
import jakarta.servlet.annotation.WebListener;

@WebListener
public class ApplicationContextListener implements ServletContextListener {
    public void contextInitialized(ServletContextEvent event) {
        System.out.println("Application starting...");
        ServletContext servletContext = event.getServletContext();
        EntityManagerFactory emf = JPAUtil.getEntityManagerFactory();
        servletContext.setAttribute(ApplicationConstants.ENTITY_MANAGER_FACTORY,emf);
        System.out.println("EntityManagerFactory Initialized");
    }
    public void contextDestroyed(ServletContextEvent event) {
        System.out.println("Application stopping...");
        EntityManagerFactory emf = (EntityManagerFactory) event.getServletContext().getAttribute(ApplicationConstants.ENTITY_MANAGER_FACTORY);
        if (emf != null && emf.isOpen()) {
            emf.close();
            System.out.println("EntityManagerFactory Closed");
        }
    }
}
