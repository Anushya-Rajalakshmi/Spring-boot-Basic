package com.example.Schedulers;

import com.example.Schedulers.dao.OrderRepo;
import com.example.Schedulers.model.Orders;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public class SchedulingOrders {
    @Autowired
    OrderRepo orderRepo;

    @Scheduled(fixedDelay = 10000)
//    @Scheduled(fixedRate = 4000)
//    @Scheduled(initialDelay = 1000, fixedRate = 4000)
//    @Scheduled(cron="0 0 2 * * ?")
    public void SchedulingOrders(){
        List<Orders> orders= orderRepo.findByStatus("PENDING");
        orders.forEach(order -> {
                    order.setStatus("COMPLETED");
                    orderRepo.save(order);
                }
        );
        System.out.println("Processed order:"+orders.size());
    }
}
