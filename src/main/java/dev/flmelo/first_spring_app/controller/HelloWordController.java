package dev.flmelo.first_spring_app.controller;

import dev.flmelo.first_spring_app.domain.User;
import dev.flmelo.first_spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloWordController {

    @Autowired
    private HelloWorldService helloWorldService;

    @GetMapping
    public String helloWorld(){
        return helloWorldService.helloWorld("Felipe");
    }

    @PostMapping("/{id}")
    public String helloWorldPost(
            @PathVariable("id") String id,
            @RequestBody User body,
            @RequestParam(value = "filter", defaultValue = "nenhum") String filter)    {
        return "Hello World " + filter;
    }
}
