package com.example.pms.controller;

import com.example.pms.model.Property;
import com.example.pms.model.Unit;
import com.example.pms.repository.PropertyRepository;
import com.example.pms.repository.UnitRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/units")
public class UnitController {

    private final UnitRepository unitRepository;
    private final PropertyRepository propertyRepository;

    public UnitController(UnitRepository unitRepository, PropertyRepository propertyRepository) {
        this.unitRepository = unitRepository;
        this.propertyRepository = propertyRepository;
    }

    @GetMapping
    public List<Unit> list() {
        return unitRepository.findAll();
    }

    @GetMapping("/{id}")
    public ResponseEntity<Unit> get(@PathVariable Long id) {
        return unitRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody Unit unit) {
        if (unit.getProperty() != null && unit.getProperty().getId() != null) {
            Property property = propertyRepository.findById(unit.getProperty().getId()).orElse(null);
            if (property == null) {
                return ResponseEntity.badRequest().body("Invalid propertyId");
            }
            unit.setProperty(property);
        }
        Unit saved = unitRepository.save(unit);
        return ResponseEntity.created(URI.create("/api/units/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody Unit input) {
        return unitRepository.findById(id)
                .map(existing -> {
                    existing.setNumber(input.getNumber());
                    existing.setBedrooms(input.getBedrooms());
                    existing.setBathrooms(input.getBathrooms());
                    existing.setRent(input.getRent());
                    if (input.getProperty() != null && input.getProperty().getId() != null) {
                        Property p = propertyRepository.findById(input.getProperty().getId()).orElse(null);
                        if (p == null) {
                            return ResponseEntity.badRequest().body("Invalid propertyId");
                        }
                        existing.setProperty(p);
                    }
                    return ResponseEntity.ok(unitRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!unitRepository.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        unitRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
