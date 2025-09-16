package com.example.demo.services;

import com.example.demo.entities.Order;
import org.springframework.stereotype.Service;

@Service
public class ShippingService {
    public double shipment(Order order) {
        double frete = 0.0;
        if(order.getBasic() < 100.0){
            frete =  20.0;
        } else if(order.getBasic() >= 100.0 && order.getBasic() <= 200.0){
            frete =  12.0;
        } else if (order.getBasic() > 200.0) {
            frete =  0.0;
        }
        return frete;
    }
}
