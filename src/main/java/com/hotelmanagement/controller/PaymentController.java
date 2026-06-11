package com.hotelmanagement.controller;

import com.hotelmanagement.service.PaymentService;
import com.hotelmanagement.service.PaymentServiceImpl;

import jakarta.servlet.http.HttpSession;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class PaymentController {

    private final PaymentService paymentService =
            new PaymentServiceImpl();

    @GetMapping("/customer/payment")
    public String showPaymentPage(
            @RequestParam Long paymentId,
            Model model) {

        model.addAttribute(
                "payment",
                paymentService.getPaymentById(
                        paymentId
                )
        );

        return "customer/payment";
    }

    @PostMapping("/customer/payment/complete")
    public String completePayment(
            @RequestParam Long paymentId) {

        paymentService.completePayment(
                paymentId
        );

        return "redirect:/spring/customer/payments";
    }
    @GetMapping("/payment-test")
    public String test() {

        System.out.println(
                "PAYMENT CONTROLLER HIT"
        );


        return "customer/home";
    }
    @GetMapping("/customer/payments")
    public String myPayments(
            HttpSession session,
            Model model) {

        Long customerId =
                (Long) session.getAttribute(
                        "customerId"
                );

        model.addAttribute(
                "payments",
                paymentService
                        .getPaymentsByCustomer(
                                customerId
                        )
        );

        return "customer/my-payments";
    }
}