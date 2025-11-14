package tn.tp.dev.controller;

import tn.tp.dev.config.RabbitConfig;
import tn.tp.dev.dto.OrderDto;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/customers")
public class CustomerController {

    @Autowired
    private RabbitTemplate rabbitTemplate;

    @PostMapping("/orders")
    public String createOrder(@RequestBody OrderDto order) {
        rabbitTemplate.convertAndSend(
                RabbitConfig.EXCHANGE,
                RabbitConfig.ROUTING_KEY,
                order
        );
        return "Commande envoyée au broker RabbitMQ";
    }
}