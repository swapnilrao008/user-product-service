package com.rewards.userproductservice.service;

import com.rewards.userproductservice.dto.ProductDto;
import com.rewards.userproductservice.entity.Order;
import com.rewards.userproductservice.entity.Product;
import com.rewards.userproductservice.entity.User;
import com.rewards.userproductservice.repository.OrderRepository;
import com.rewards.userproductservice.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;

@Service
public class UserOrderService {

    private final RestTemplate restTemplate;
    private final OrderRepository orderRepository;
    private final UserRepository userRepository;


    public UserOrderService(RestTemplate restTemplate, OrderRepository orderRepository, UserRepository userRepository)
    {
        this.restTemplate = restTemplate;
        this.orderRepository = orderRepository;
        this.userRepository = userRepository;
    }
    public List<Product> getAllProductsFromVendor()
    {
        String url = "http://localhost:8082/api/products";
        ProductDto[] products = restTemplate.getForObject(url, ProductDto[].class);

        List<Product> products1 = new ArrayList<Product>();
        for (ProductDto product : products) {
            products1.add(product.toProduct());
        }

        return products1;

    }

    public Product getProductDetails(Long productId){
        String url = "http://localhost:8082/api/products/"+productId;
        ProductDto product = restTemplate.getForObject(url, ProductDto.class);
        if (product == null) {
            throw new RuntimeException("Product not found in vendor service");
        }
        return product.toProduct();

    }





    public Order placeOrder(Long userId,Long productId,int quantity){
        User user = userRepository.findById(userId).orElseThrow(()->new RuntimeException("User Not Found"));
        Product product = getProductDetails(productId);
        if(product==null){
            throw new RuntimeException("Product Not Found");
        }
        double totalPrice = product.getPrice()*quantity;
        int pointsUsed=Math.min(user.getRewardPoints(),(int)totalPrice);
        double remainingBalance =totalPrice-pointsUsed;

        user.setRewardPoints(user.getRewardPoints()-pointsUsed);
        userRepository.save(user);
        Order order = new Order();
        order.setUserId(userId);
        order.setProductId(productId);
        order.setQuantity(quantity);
        order.setTotalPrice(totalPrice);
        order.setRemainingBalance(remainingBalance);
        order.setRewardPointsUsed(pointsUsed);
        orderRepository.save(order);
        return order;


    }


}
