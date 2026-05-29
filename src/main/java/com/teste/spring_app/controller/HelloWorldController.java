package com.teste.spring_app.controller;

import com.teste.spring_app.domain.User;
import com.teste.spring_app.service.HelloWorldService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/hello-world")
public class HelloWorldController {
    @Autowired 
    private HelloWorldService helloWorldService;


    //GET /hello-world
    @GetMapping
    public String helloWorld(){
        return helloWorldService.helloWorld("Karol");
    }

   // @PostMapping("")
    //public String helloWorldPost(@RequestBody User body){
      //  return "Hello World Post" + body.getName();
  //  }

    @PostMapping
    public String helloWorldPost(@RequestBody User body){
        return "Hello World Post" + body.getName();
    }
}
