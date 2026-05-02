package com.klef.fsad.exam;

import java.util.List;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
public class OrderController
{
    @Autowired
    OrderService service;

    // INSERT DATA
    @GetMapping("/insert")
    public String insert()
    {
        Order o = new Order();

        o.setOrderId(101);
        o.setName("john");
        o.setStatus("Delivered");

        service.addOrder(o);

        return "Inserted";
    }

    // POST METHOD
    @PostMapping("/add")
    public Order add(@RequestBody Order o)
    {
        return service.addOrder(o);
    }

    // VIEW DATA
    @GetMapping("/view")
    public List<Order> view()
    {
        return service.viewOrders();
    }
}