package com.javatechie.service;

import com.javatechie.client.RestaurantServiceClient;
import com.javatechie.customAnnotation.TrackTime;
import com.javatechie.dto.OrderResponseDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class SwiggyAppService {

    @Autowired
    private RestaurantServiceClient restaurantServiceClient;

    public String greeting() {
        return "Welcome to Swiggy App Service";
    }

    @TrackTime(threshold = 100)
    public OrderResponseDTO checkOrderStatus(String orderId) throws InterruptedException {
        Thread.sleep(300);
        return restaurantServiceClient.fetchOrderStatus(orderId);
    }
}
