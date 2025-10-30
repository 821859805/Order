package com.example.pms.controller;

import com.example.pms.model.Tenant;
import com.example.pms.model.Unit;
import com.example.pms.repository.TenantRepository;
import com.example.pms.repository.UnitRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/tenants")
public class TenantController {

    private final TenantRepository tenantRepository;
    private final UnitRepository unitRepository;

    public TenantController(TenantRepository tenantRepository, UnitRepository unitRepository) {
        this.tenantRepository = tenantRepository;
        this.unitRepository = unitRepository;
    }

    @GetMapping
    public List<Tenant> list() { return tenantRepository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<Tenant> get(@PathVariable Long id) {
        return tenantRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Tenant tenant) {
        if (tenant.getUnit() != null && tenant.getUnit().getId() != null) {
            Unit unit = unitRepository.findById(tenant.getUnit().getId()).orElse(null);
            if (unit == null) return ResponseEntity.badRequest().body("Invalid unitId");
            tenant.setUnit(unit);
        }
        Tenant saved = tenantRepository.save(tenant);
        return ResponseEntity.created(URI.create("/api/tenants/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Tenant input) {
        return tenantRepository.findById(id)
                .map(existing -> {
                    existing.setName(input.getName());
                    existing.setEmail(input.getEmail());
                    existing.setPhone(input.getPhone());
                    if (input.getUnit() != null && input.getUnit().getId() != null) {
                        Unit unit = unitRepository.findById(input.getUnit().getId()).orElse(null);
                        if (unit == null) return ResponseEntity.badRequest().body("Invalid unitId");
                        existing.setUnit(unit);
                    }
                    return ResponseEntity.ok(tenantRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!tenantRepository.existsById(id)) return ResponseEntity.notFound().build();
        tenantRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
