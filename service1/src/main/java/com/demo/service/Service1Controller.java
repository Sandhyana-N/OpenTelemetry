package com.demo.service;

import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.demo.util.LogUtil;

@RestController
@RequestMapping("/service1")
@Slf4j
public class Service1Controller {

    @GetMapping("/message")
    public String getMessage(){
        LogUtil.info(log, "getMessage", "12343425", "Fetching message from service1");
        return "Hello from service1";
    }
}
