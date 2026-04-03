package com.cfs.Ecom.repo;

import com.cfs.Ecom.model.Orders;
import com.cfs.Ecom.model.User;
import jakarta.persistence.criteria.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface OrderRepo extends JpaRepository<Orders,Long> {

    @Query("SELECT o from Orders o JOIN FETCH o.user")
    List<Order> findAllOrdersWithUser();

    List<Orders> findByUser(User user);
}
