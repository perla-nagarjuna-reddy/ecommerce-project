package com.codingshuttle.ecommerce.inventory_service.clients;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;

@FeignClient(name = "order-service",path = "/orders",url = "${ORDER_SERVICE_URI:}") // Fiegn client talk to the eureka server.then eureka discovery cliennt uri for the order client
public interface OrderFeignClients {

    @GetMapping("core/helloOrders")
    String helloOrders();

}
