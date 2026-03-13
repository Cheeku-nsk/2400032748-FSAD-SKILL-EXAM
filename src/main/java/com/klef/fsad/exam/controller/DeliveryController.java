package com.klef.fsad.exam.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.klef.fsad.exam.entity.Delivery;
import com.klef.fsad.exam.service.DeliveryService;

@RestController
@RequestMapping("/delivery")
public class DeliveryController {

    private final DeliveryService deliveryService;

    public DeliveryController(DeliveryService deliveryService) {
        this.deliveryService = deliveryService;
    }

    @PostMapping("/add")
    public ResponseEntity<String> addDelivery(@RequestBody Delivery delivery) {
        String response = deliveryService.addDelivery(delivery);
        return ResponseEntity.ok(response);
    }

    @DeleteMapping("/delete/{deliveryId}")
    public ResponseEntity<String> deleteDelivery(@PathVariable Integer deliveryId) {
        String response = deliveryService.deleteDelivery(deliveryId);
        return ResponseEntity.ok(response);
    }
}
