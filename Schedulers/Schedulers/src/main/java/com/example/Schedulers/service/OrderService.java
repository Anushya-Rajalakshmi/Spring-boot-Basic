package com.example.Schedulers.service;

import com.example.Schedulers.dao.OrderRepo;
import com.example.Schedulers.model.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class OrderService {

    @Autowired
    OrderRepo orderRepo;


    public List<Orders> getAllOrders() {
        return orderRepo.findAll();
    }

    public Orders createOrders(Orders orders) {
        return orderRepo.save(orders);
    }

    public void deleteOrder(int orderid) {
        orderRepo.deleteById(orderid);
    }
}
