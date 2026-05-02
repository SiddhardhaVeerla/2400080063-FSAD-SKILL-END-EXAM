package com.klef.fsad.exam.controller;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.service.ShipmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/shipments")
public class ShipmentController {

    @Autowired
    private ShipmentService shipmentService;

    // 1. Add Shipment using POST request
    @PostMapping
    public ResponseEntity<Shipment> addShipment(@RequestBody Shipment shipment) {
        if (shipment.getShipmentId() == null) {
            return ResponseEntity.badRequest().build(); // ID must be provided manually and must not be null
        }
        Shipment savedShipment = shipmentService.addShipment(shipment);
        return ResponseEntity.ok(savedShipment);
    }

    // 2. Second operation using PUT request
    @PutMapping("/{id}")
    public ResponseEntity<Shipment> updateShipment(@PathVariable Long id, @RequestBody Shipment shipment) {
        Shipment updatedShipment = shipmentService.updateShipment(id, shipment);
        if (updatedShipment != null) {
            return ResponseEntity.ok(updatedShipment);
        }
        return ResponseEntity.notFound().build();
    }
}
