package com.cfs.Ecom.service;

import com.cfs.Ecom.dto.OrderDTO;
import com.cfs.Ecom.dto.OrderItemDTO;
import com.cfs.Ecom.model.OrderItem;
import com.cfs.Ecom.model.Orders;
import com.cfs.Ecom.model.Product;
import com.cfs.Ecom.repo.OrderRepo;
import com.cfs.Ecom.repo.ProductRepo;
import com.cfs.Ecom.repo.UserRepo;
import com.cfs.Ecom.model.User;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.*;
import java.util.stream.Collectors;

@Service
public class OrderService {

    @Autowired
    private UserRepo userRepo;

    @Autowired
    private ProductRepo productRepo;

    @Autowired
    private OrderRepo orderRepo;

    public OrderDTO placeOrder(Long userId, Map<Long,Integer> productQuantities,double totalAmount)
    {
        User user=userRepo.findById(userId)
                .orElseThrow(()->new RuntimeException("user not found"));

        Orders orders=new Orders();
        orders.setUser(user);
        orders.setOrderDate(new Date());
        orders.setStatus("pending");
        orders.setTotalamount(totalAmount);

        List<OrderItem> orderItems=new ArrayList<>();
        List<OrderItemDTO> ordersItemDTOS=new ArrayList<>();

       for (Map.Entry<Long,Integer> entry: productQuantities.entrySet())
       {
           Product product=productRepo.findById(entry.getKey())
                   .orElseThrow(()->new RuntimeException("product not found"));

           OrderItem orderItem=new OrderItem();
           orderItem.setOrder(orders);
           orderItem.setProduct(product);
           orderItem.setQuantity(entry.getValue());
           orderItems.add(orderItem);
           ordersItemDTOS.add(new OrderItemDTO(product.getName(),product.getPrice(),entry.getValue()));

       }
        orders.setOrderItems(orderItems);
        Orders saveOrder=orderRepo.save(orders);
        return new OrderDTO(saveOrder.getId(), saveOrder.getTotalamount(),
                saveOrder.getStatus(), saveOrder.getOrderDate(),ordersItemDTOS);

    }

    public List<OrderDTO> getAllOrder()
    {
        List<Orders> orders=orderRepo.findAll();
        return orders.stream().map(this::convertToDTO).collect(Collectors.toList());
    }

    private OrderDTO convertToDTO(Orders orders) {
        List<OrderItemDTO> orderItems=orders.getOrderItems().stream()
                .map(item-> new OrderItemDTO(
                        item.getProduct().getName(),
                        item.getProduct().getPrice(),
                        item.getQuantity())).collect(Collectors.toList());
        return new OrderDTO(
                orders.getId(),
                orders.getTotalamount(),
                orders.getStatus(),
                orders.getOrderDate(),
                orders.getUser()!=null ? orders.getUser().getName() : "unknown",
                orders.getUser()!=null ? orders.getUser().getEmail() : "unknown",
                orderItems
        );
    }

    public List<OrderDTO> getOrderByUser(Long userId)
    {
        Optional<User> userOp=userRepo.findById(userId);
        if(userOp.isEmpty())
        {
            throw new RuntimeException("user not found");
        }
        User user=userOp.get();
        List<Orders> ordersList=orderRepo.findByUser(user);
        return ordersList.stream().map(this::convertToDTO).collect(Collectors.toList());
    }
}
