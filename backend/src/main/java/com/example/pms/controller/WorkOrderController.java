package com.example.pms.controller;

import com.example.pms.model.Unit;
import com.example.pms.model.WorkOrder;
import com.example.pms.repository.UnitRepository;
import com.example.pms.repository.WorkOrderRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.net.URI;
import java.util.List;

@RestController
@RequestMapping("/api/workorders")
public class WorkOrderController {

    private final WorkOrderRepository workOrderRepository;
    private final UnitRepository unitRepository;

    public WorkOrderController(WorkOrderRepository workOrderRepository, UnitRepository unitRepository) {
        this.workOrderRepository = workOrderRepository;
        this.unitRepository = unitRepository;
    }

    @GetMapping
    public List<WorkOrder> list() { return workOrderRepository.findAll(); }

    @GetMapping("/{id}")
    public ResponseEntity<WorkOrder> get(@PathVariable Long id) {
        return workOrderRepository.findById(id)
                .map(ResponseEntity::ok)
                .orElse(ResponseEntity.notFound().build());
    }

    @PostMapping
    public ResponseEntity<?> create(@Valid @RequestBody WorkOrder workOrder) {
        if (workOrder.getUnit() != null && workOrder.getUnit().getId() != null) {
            Unit unit = unitRepository.findById(workOrder.getUnit().getId()).orElse(null);
            if (unit == null) return ResponseEntity.badRequest().body("Invalid unitId");
            workOrder.setUnit(unit);
        }
        WorkOrder saved = workOrderRepository.save(workOrder);
        return ResponseEntity.created(URI.create("/api/workorders/" + saved.getId())).body(saved);
    }

    @PutMapping("/{id}")
    public ResponseEntity<?> update(@PathVariable Long id, @Valid @RequestBody WorkOrder input) {
        return workOrderRepository.findById(id)
                .map(existing -> {
                    existing.setDescription(input.getDescription());
                    existing.setStatus(input.getStatus());
                    if (input.getUnit() != null && input.getUnit().getId() != null) {
                        Unit unit = unitRepository.findById(input.getUnit().getId()).orElse(null);
                        if (unit == null) return ResponseEntity.badRequest().body("Invalid unitId");
                        existing.setUnit(unit);
                    }
                    return ResponseEntity.ok(workOrderRepository.save(existing));
                })
                .orElse(ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        if (!workOrderRepository.existsById(id)) return ResponseEntity.notFound().build();
        workOrderRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }
}
