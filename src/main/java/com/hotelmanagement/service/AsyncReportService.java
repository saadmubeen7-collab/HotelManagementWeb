package com.hotelmanagement.service;

//import com.hotelmanagement.thread.BookingReportTask;
//import com.hotelmanagement.thread.ThreadPoolManager;

//import java.util.concurrent.ExecutionException;
//import java.util.concurrent.Future;
//
//public class AsyncReportService {
//
//    public void generateBookingReport() {
//        Future<String> future = ThreadPoolManager.getExecutorService().submit(new BookingReportTask());
//
//        System.out.println("Report generation started...");
//
//        try {
//            String report = future.get();
//            System.out.println(report);
//
//        } catch (InterruptedException | ExecutionException e) {
//            System.out.println("Failed to generate report");
//        }
//    }
//}