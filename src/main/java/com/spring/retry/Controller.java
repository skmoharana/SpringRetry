package com.spring.retry;


import jakarta.websocket.server.PathParam;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class Controller {
    @Autowired
    public HelloWorldService service;
    @GetMapping("/hello/{name}")
    public String greeting(@PathVariable String name) throws Exception {
        if (name.isBlank())
            name=null;
        return service.getGreetings(name);

    }

}
