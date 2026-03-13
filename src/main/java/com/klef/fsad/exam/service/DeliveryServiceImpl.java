package com.klef.fsad.exam.service;

import org.springframework.stereotype.Service;

import com.klef.fsad.exam.entity.Delivery;
import com.klef.fsad.exam.repository.DeliveryRepository;

@Service
public class DeliveryServiceImpl implements DeliveryService {

    private final DeliveryRepository deliveryRepository;

    public DeliveryServiceImpl(DeliveryRepository deliveryRepository) {
        this.deliveryRepository = deliveryRepository;
    }

    @Override
    public String addDelivery(Delivery delivery) {
        if (delivery.getDeliveryId() == null) {
            throw new IllegalArgumentException("deliveryId must be provided manually");
        }
        deliveryRepository.save(delivery);
        return "Delivery added successfully";
    }

    @Override
    public String deleteDelivery(Integer deliveryId) {
        deliveryRepository.deleteById(deliveryId);
        return "Delivery deleted successfully";
    }
}
