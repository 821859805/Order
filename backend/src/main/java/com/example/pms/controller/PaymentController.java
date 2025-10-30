package com.example.pms.controller;

import com.example.pms.model.Payment;
import com.example.pms.model.Tenant;
import com.example.pms.repository.PaymentRepository;
import com.example.pms.repository.TenantRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/payments")
public class PaymentController {

    private final PaymentRepository paymentRepository;
    private final TenantRepository tenantRepository;

    public PaymentController(PaymentRepository paymentRepository, TenantRepository tenantRepository) {
        this.paymentRepository = paymentRepository;
        this.tenantRepository = tenantRepository;
    }

    @GetMapping
    public List<Payment> list() { return paymentRepository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Payment> get(@PathVariable Long id) {
        return paymentRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Payment payment) {
        if (payment.getTenant() != null && payment.getTenant().getId() != null) {
            Tenant tenant = tenantRepository.findById(payment.getTenant().getId()).orElse(null);
            if (tenant == null) return ResponseEntity.badRequest().body("Invalid tenantId");
            payment.setTenant(tenant);
        }
        Payment saved = paymentRepository.save(payment);
        return ResponseEntity.created(URI.create("/api/payments/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Payment input) {
        return paymentRepository.findById(id)
                .map(existing -> {
                    existing.setAmount(input.getAmount());
                    existing.setDate(input.getDate());
                    if (input.getTenant() != null && input.getTenant().getId() != null) {
                        Tenant tenant = tenantRepository.findById(input.getTenant().getId()).orElse(null);
                        if (tenant == null) return ResponseEntity.badRequest().body("Invalid tenantId");
                        existing.setTenant(tenant);
                    }
                    return ResponseEntity.ok(paymentRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!paymentRepository.existsById(id)) return ResponseEntity.notFound().build();
        paymentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
