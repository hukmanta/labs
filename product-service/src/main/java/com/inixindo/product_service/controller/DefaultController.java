package com.inixindo.product_service.controller;

import java.net.Inet4Address;
import java.net.UnknownHostException;
import java.util.HashMap;
import java.util.Map;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;



@RestController
@RequestMapping("/")
public class DefaultController {

    @Value("${server.port}")
    private int port;

    @GetMapping
    public Map<String, Object> getMethodName() throws UnknownHostException {
         Map<String, Object> info = new HashMap<>();
         String hostname = Inet4Address.getLocalHost().getHostName();
         info.put("hostname", hostname);
         info.put("port", port);
        return  info;
    }


}
