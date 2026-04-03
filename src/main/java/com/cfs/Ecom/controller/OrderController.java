package com.cfs.Ecom.controller;

import com.cfs.Ecom.dto.OrderDTO;
import com.cfs.Ecom.model.OrderRequest;
import com.cfs.Ecom.service.OrderService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
@CrossOrigin("*")
public class OrderController {

    @Autowired
    private OrderService orderService;


    @PostMapping("/place/{userId}")
    public OrderDTO placeOrder( @PathVariable Long userId, @RequestBody OrderRequest orderRequest)
    {
      return orderService.placeOrder(userId,orderRequest.getProductQuantities(),orderRequest.getTotalAmount());
    }

    @GetMapping("/all-orders")
public List<OrderDTO> getAllOrders()
{
       return orderService.getAllOrder();
}


@GetMapping("/user/{userId}")
    public List<OrderDTO> getOrderByUser(@PathVariable Long userId)
{
    return orderService.getOrderByUser(userId);
 }
}
