package com.hotelmanagement.repository.jpa;

import com.hotelmanagement.config.JPAUtil;
import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.model.entity.BookingStatus;
import com.hotelmanagement.repository.BookingRepository;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityTransaction;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public class BookingJPARepository
        implements BookingRepository {

    @Override
    public void save(Booking booking) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.persist(booking);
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
    public Optional<Booking> findById(Long bookingId) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        Booking booking = entityManager.find(Booking.class, bookingId);
        entityManager.close();
        return Optional.ofNullable(booking);
    }

    @Override
    public List<Booking> findAll() {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        List<Booking> bookings = entityManager.createQuery(
                """
                        SELECT b
                        FROM Booking b
                        JOIN FETCH b.customer
                        JOIN FETCH b.room
                           """,
                Booking.class).getResultList();
        entityManager.close();
        return bookings;
    }

    @Override
    public List<Booking> findBookingsByRoom(Long roomId) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        List<Booking> bookings = entityManager.createQuery(
                                """
                                SELECT b
                                FROM Booking b
                                WHERE b.room.roomId = :roomId
                                """, Booking.class).setParameter("roomId", roomId).getResultList();

        entityManager.close();
        return bookings;
    }

    @Override
    public List<Booking> findBookingsByStatus(BookingStatus status) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();

        List<Booking> bookings = entityManager.createQuery(
                                """
                                SELECT b
                                FROM Booking b
                                WHERE b.bookingStatus = :status
                                """, Booking.class).setParameter("status", status).getResultList();

        entityManager.close();
        return bookings;
    }

    @Override
    public boolean isRoomAvailable(Long roomId, LocalDate checkIn, LocalDate checkOut) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        Long count = entityManager.createQuery(
                                """
                                SELECT COUNT(b)
                                FROM Booking b
                                WHERE b.room.roomId = :roomId
                                AND b.bookingStatus <> 'CANCELLED'
                                AND (
                                     :checkIn BETWEEN b.checkInDate
                                     AND b.checkOutDate
                                     
                                     OR
                                     
                                     :checkOut BETWEEN b.checkInDate
                                     AND b.checkOutDate
                                )
                                """, Long.class).setParameter("roomId", roomId).setParameter("checkIn", checkIn).setParameter("checkOut", checkOut).getSingleResult();

        entityManager.close();
        return count == 0;
    }

    @Override
    public void update(Booking booking) {
        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {
            transaction.begin();
            entityManager.merge(booking);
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
    public void delete(Long bookingId) {

        EntityManager entityManager = JPAUtil.getEntityManagerFactory().createEntityManager();
        EntityTransaction transaction = entityManager.getTransaction();

        try {

            transaction.begin();
            Booking booking = entityManager.find(Booking.class, bookingId);
            if (booking != null) {
                entityManager.remove(booking);
            }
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
}