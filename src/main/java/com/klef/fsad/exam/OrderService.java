package com.klef.fsad.exam;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class OrderService
{
    @Autowired
    OrderRepository repo;

    public Order addOrder(Order o)
    {
        return repo.save(o);
    }

    public List<Order> viewOrders()
    {
        return repo.findAll();
    }
}
