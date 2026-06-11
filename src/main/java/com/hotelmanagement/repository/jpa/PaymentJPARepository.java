package com.hotelmanagement.repository.jpa;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.entity.Payment;
import com.hotelmanagement.repository.PaymentRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.util.List;
import java.util.Optional;

public class PaymentJPARepository implements PaymentRepository {

    @Override
    public void save(Payment payment) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(payment);
            transaction.commit();

        } catch (Exception e) {

            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;

        } finally {
            entityManager.close();
        }
    }

    @Override
    public Optional<Payment> findById(Long paymentId) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        Payment payment = entityManager.find(Payment.class, paymentId);
        entityManager.close();
        return Optional.ofNullable(payment);
    }

    @Override
    public List<Payment> findAll() {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        List<Payment> payments = entityManager.createQuery(
                                """
                                SELECT p
                                FROM Payment p
                                """, Payment.class).getResultList();
        entityManager.close();
        return payments;
    }

    @Override
    public void update(Payment payment) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.merge(payment);
            transaction.commit();

        } catch (Exception e) {
            if (transaction.isActive()) {
                transaction.rollback();
            }
            throw e;

        } finally {
            entityManager.close();
        }
    }
    @Override
    public List<Payment> findByCustomerId(
            Long customerId) {

        EntityManager entityManager =
                JPAUtil
                        .getEntityManagerFactory()
                        .createEntityManager();

        List<Payment> payments =
                entityManager
                        .createQuery(
                                """
                                SELECT p
                                FROM Payment p
                                WHERE p.booking.customer.customerId = :customerId
                                """,
                                Payment.class
                        )
                        .setParameter(
                                "customerId",
                                customerId
                        )
                        .getResultList();

        entityManager.close();

        return payments;
    }
}