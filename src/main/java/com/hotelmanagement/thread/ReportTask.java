package com.hotelmanagement.thread;

import com.hotelmanagement.model.entity.Booking;
import com.hotelmanagement.service.BookingService;
import com.hotelmanagement.service.BookingServiceImpl;

import java.util.List;

public class ReportTask
        implements Runnable {

    @Override
    public void run() {

        try {

            System.out.println(
                    "Async Report Started..."
            );

            Thread.sleep(5000);

            BookingService bookingService =
                    new BookingServiceImpl();

            List<Booking> bookings =
                    bookingService.getAllBookings();

            System.out.println(
                    "===== Async Booking Report ====="
            );

            System.out.println(
                    "Total Bookings : "
                            + bookings.size()
            );

            System.out.println(
                    "===== Report Complete ====="
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}