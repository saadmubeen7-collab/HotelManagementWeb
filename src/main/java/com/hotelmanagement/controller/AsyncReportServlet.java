package com.hotelmanagement.controller;

import com.hotelmanagement.thread.ReportTask;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;

import java.io.IOException;

@WebServlet("/customer/reports/async")
public class AsyncReportServlet
        extends HttpServlet {

    @Override
    protected void doGet(
            HttpServletRequest request,
            HttpServletResponse response)
            throws ServletException,
            IOException {

        Thread thread =
                new Thread(
                        new ReportTask()
                );

        thread.start();

        request.setAttribute(
                "message",
                "Report generation started in background."
        );

        request.getRequestDispatcher(
                "/WEB-INF/views/customer/async-report.jsp"
        ).forward(
                request,
                response
        );
    }
}