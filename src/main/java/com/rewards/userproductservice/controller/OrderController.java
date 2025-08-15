package com.rewards.userproductservice.controller;

import com.rewards.userproductservice.dto.ProductDto;
import com.rewards.userproductservice.entity.Order;
import com.rewards.userproductservice.entity.Product;
import com.rewards.userproductservice.service.UserOrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
//@RequestMapping("/api/orders")
public class OrderController {
    private final UserOrderService userOrderService;

    public OrderController(UserOrderService userOrderService) {
        this.userOrderService = userOrderService;
    }

    @GetMapping("/api/products")
    public ResponseEntity<List<Product>> getProducts() {

       return ResponseEntity.ok(userOrderService.getAllProductsFromVendor());
    }

    @GetMapping("/api/products/{id}")
    public ResponseEntity<Product> getProduct(@PathVariable long id) {
        return ResponseEntity.ok(userOrderService.getProductDetails(id));
    }


    @PostMapping("/api/orders")
    public ResponseEntity<Order> createOrder(@RequestParam Long userId,
                                             @RequestParam Long productId,
                                             @RequestParam int quantity)
    {
        //return userOrderService.placeOrder(productId, userId, quantity);

        return ResponseEntity.ok(userOrderService.placeOrder(userId, productId, quantity));

    }
}
