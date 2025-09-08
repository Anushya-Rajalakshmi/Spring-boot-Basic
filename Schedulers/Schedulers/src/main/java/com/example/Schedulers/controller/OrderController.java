package com.example.Schedulers.controller;

import com.example.Schedulers.model.Orders;
import com.example.Schedulers.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    @Autowired
    OrderService orderService;

    @GetMapping
    public List<Orders> getAllOrder(){
        return orderService.getAllOrders();
    }

    @PostMapping
    public Orders createOrder(@RequestBody Orders orders){
        return orderService.createOrders(orders);
    }

    @DeleteMapping("/{orderid}")
    public void deleteOrder(@PathVariable("orderid") int orderid){
        orderService.deleteOrder(orderid);
    }
}
