package com.klef.fsad.exam.service;

import com.klef.fsad.exam.entity.Delivery;

public interface DeliveryService {

    String addDelivery(Delivery delivery);

    String deleteDelivery(Integer deliveryId);
}
