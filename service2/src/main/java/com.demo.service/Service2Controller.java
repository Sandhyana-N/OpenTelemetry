package com.demo.service;

import com.demo.util.LogUtil;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.client.RestTemplate;

@RestController
@RequestMapping("/service2")
@Slf4j
public class Service2Controller {

    private RestTemplate restTemplate;
    @GetMapping("/message")
    public String getMessage(){
        LogUtil.info(log, "getMessage", "2123213", "calling service1 to get message");
        String response = restTemplate.getForObject("http://localhost::8080/service1/message", String.class);

        return "Service 2 calling service1 for message ----> " +response;
    }
}
