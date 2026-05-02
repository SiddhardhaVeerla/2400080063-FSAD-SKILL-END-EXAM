package com.klef.fsad.exam.service;

import com.klef.fsad.exam.model.Shipment;
import com.klef.fsad.exam.repository.ShipmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class ShipmentService {

    @Autowired
    private ShipmentRepository shipmentRepository;

    // Add Shipment
    public Shipment addShipment(Shipment shipment) {
        return shipmentRepository.save(shipment);
    }

    // Update Shipment
    public Shipment updateShipment(Long id, Shipment updatedShipment) {
        Optional<Shipment> existingShipment = shipmentRepository.findById(id);
        if (existingShipment.isPresent()) {
            Shipment shipment = existingShipment.get();
            shipment.setName(updatedShipment.getName());
            shipment.setDate(updatedShipment.getDate());
            shipment.setStatus(updatedShipment.getStatus());
            return shipmentRepository.save(shipment);
        }
        return null;
    }
}
