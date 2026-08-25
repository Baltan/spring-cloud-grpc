package com.baltan.demo.consumer;

import com.baltan.demo.grpc.HelloReply;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/api")
public class GreeterController {

    private final GreeterClient greeterClient;

    public GreeterController(GreeterClient greeterClient) {
        this.greeterClient = greeterClient;
    }

    @GetMapping("/hello")
    public Map<String, String> hello(@RequestParam(name = "name", defaultValue = "World") String name) {
        HelloReply reply = greeterClient.sayHello(name);
        return Map.of("message", reply.getMessage(), "servedBy", reply.getServedBy());
    }
}
