package com.learnhub.Applearnhub.controller;
import com.learnhub.Applearnhub.model.Payment;
import com.learnhub.Applearnhub.repository.PaymentRepository;
import com.learnhub.Applearnhub.service.EmailSenderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/payments")
@CrossOrigin(origins = {"http://localhost:3000", "http://localhost:3001"}) // Adjust ports if needed
public class PaymentController {

    @Autowired
    private PaymentRepository paymentRepository;

    // 🧾 User: Submit new payment (frontend side)
    @PostMapping
    public Payment submitPayment(@RequestBody Payment payment) {
        payment.setVerified(false); // By default, not verified
        return paymentRepository.save(payment);
    }

    // 📋 Admin: View all payment requests
    @GetMapping
    public List<Payment> getAllPayments() {
        return paymentRepository.findAll();
    }

    // ✅ Admin: Approve/verify payment
    @PutMapping("/verify/{id}")
    public Payment verifyPayment(@PathVariable Long id) {
        Optional<Payment> optionalPayment = paymentRepository.findById(id);
        if (optionalPayment.isPresent()) {
            Payment payment = optionalPayment.get();
            payment.setVerified(true);
            return paymentRepository.save(payment);
        } else {
            throw new RuntimeException("Payment ID not found: " + id);
        }
    }

    // ❌ Admin: Reject/Delete payment
    @DeleteMapping("/{id}")
    public void deletePayment(@PathVariable Long id) {
        paymentRepository.deleteById(id);
    }
}
