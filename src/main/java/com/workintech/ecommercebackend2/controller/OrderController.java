package com.workintech.ecommercebackend2.controller;

import com.workintech.ecommercebackend2.entity.*;
import com.workintech.ecommercebackend2.exception.ResourceNotFoundException;
import com.workintech.ecommercebackend2.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

import java.security.Principal;
import java.time.LocalDateTime;
import java.util.*;

@RestController
@RequestMapping("/order")
@RequiredArgsConstructor
public class OrderController {

    private final OrderRepository orderRepository;
    private final UserRepository userRepository;
    private final AddressRepository addressRepository;
    private final ProductRepository productRepository;

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Map<String, Object> createOrder(@RequestBody Map<String, Object> request,
                                           Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        Long addressId = Long.valueOf(request.get("address_id").toString());
        Address address = addressRepository.findById(addressId)
                .orElseThrow(() -> new ResourceNotFoundException("Address not found"));

        Order order = new Order();
        order.setUser(user);
        order.setAddress(address);
        order.setOrderDate(LocalDateTime.now());
        order.setPrice(Double.parseDouble(request.get("price").toString()));
        order.setCardNo(Long.parseLong(request.get("card_no").toString()));
        order.setCardName((String) request.get("card_name"));
        order.setCardExpireMonth(Integer.parseInt(request.get("card_expire_month").toString()));
        order.setCardExpireYear(Integer.parseInt(request.get("card_expire_year").toString()));
        order.setCardCcv(Integer.parseInt(request.get("card_ccv").toString()));

        List<Map<String, Object>> products =
                (List<Map<String, Object>>) request.get("products");

        List<OrderItem> orderItems = new ArrayList<>();
        for (Map<String, Object> p : products) {
            Long productId = Long.valueOf(p.get("product_id").toString());
            Product product = productRepository.findById(productId)
                    .orElseThrow(() -> new ResourceNotFoundException("Product not found: " + productId));

            OrderItem item = new OrderItem();
            item.setProduct(product);
            item.setCount(Integer.parseInt(p.get("count").toString()));
            item.setDetail(p.getOrDefault("detail", "").toString());
            item.setOrder(order);
            orderItems.add(item);
        }

        order.setOrderItems(orderItems);
        orderRepository.save(order);

        return Map.of("message", "Order created successfully");
    }

    @GetMapping
    public List<Map<String, Object>> getOrders(Principal principal) {
        User user = userRepository.findByEmail(principal.getName())
                .orElseThrow(() -> new ResourceNotFoundException("User not found"));

        List<Order> orders = orderRepository.findByUserId(user.getId());
        List<Map<String, Object>> result = new ArrayList<>();

        for (Order order : orders) {
            Map<String, Object> orderMap = new HashMap<>();
            orderMap.put("id", order.getId());
            orderMap.put("order_date", order.getOrderDate());
            orderMap.put("price", order.getPrice());
            orderMap.put("card_no", order.getCardNo());
            orderMap.put("card_name", order.getCardName());

            List<Map<String, Object>> productList = new ArrayList<>();
            for (OrderItem item : order.getOrderItems()) {
                Map<String, Object> productMap = new HashMap<>();
                productMap.put("id", item.getProduct().getId());
                productMap.put("name", item.getProduct().getName());
                productMap.put("description", item.getProduct().getDescription());
                productMap.put("price", item.getProduct().getPrice());
                productMap.put("count", item.getCount());
                productMap.put("images", item.getProduct().getImages());
                productList.add(productMap);
            }
            orderMap.put("products", productList);
            result.add(orderMap);
        }

        return result;
    }
}