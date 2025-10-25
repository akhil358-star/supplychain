package org.example.order.controller;

import org.example.order.entity.OrderEntity;
import org.example.order.repository.OrderRepository;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.client.RestTemplate;

import java.util.List;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderRepository repo;
    private final RestTemplate rest = new RestTemplate();
    public OrderController(OrderRepository repo){ this.repo = repo; }

    @GetMapping
    public List<OrderEntity> list(){ return repo.findAll(); }

    @PostMapping
    public ResponseEntity<?> place(@RequestBody OrderEntity order){
        String url = "http://localhost:8081/api/products/" + order.getProductId();
        ResponseEntity<java.util.Map> resp = rest.getForEntity(url, java.util.Map.class);
        if(!resp.getStatusCode().is2xxSuccessful() || resp.getBody() == null) return ResponseEntity.badRequest().body("Product not found");
        Integer stock = (Integer) resp.getBody().get("quantity");
        Number priceNum = (Number) resp.getBody().get("price");
        double price = priceNum.doubleValue();
        if(stock == null || stock < order.getQuantity()) return ResponseEntity.badRequest().body("Insufficient stock");
        order.setTotalPrice(price * order.getQuantity());
        OrderEntity saved = repo.save(order);
        return ResponseEntity.ok(saved);
    }
}
