package com.testproject.paymentservice.Controller;

import com.testproject.paymentservice.dtos.PaymentRequest;
import com.testproject.paymentservice.model.Payment;
import com.testproject.paymentservice.repository.PaymentRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final WebClient webClient;

    public PaymentController(PaymentRepository paymentRepository, WebClient webClient) {
        this.paymentRepository = paymentRepository;
        this.webClient = webClient;
    }

    // POST /api/payments/pay
    @PostMapping("/pay")
    public ResponseEntity<String> pay(@RequestBody PaymentRequest request) {
        // simulation paiement externe via WebClient
        webClient.post()
                .uri("/v1/payments") // juste un endpoint fictif
                .bodyValue(request)
                .retrieve()
                .bodyToMono(String.class)
                .block(); // blocking pour simplification

        Payment payment = new Payment(
                request.getCustomerId(),
                request.getReservationId(),
                request.getAmount(),
                "SUCCESS"
        );
        paymentRepository.save(payment);
        return ResponseEntity.ok("Payment success for client " + request.getCustomerId());
    }

    // GET /api/payments
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // GET /api/payments/test
    @GetMapping("/")
    public String test() {
        return "Payment service is running";
    }
}
