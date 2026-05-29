package com.teste.spring_app.configuration;
// it tells java which folder this file belongs to.


// bring in tools that spring gave us.
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
// this used to like instruction manual to build certail things.

public class HelloConfiguration {
    @Bean
    // bean means hey spring , build this thing for me and put it in the spring container so i can use it later.
    public String helloWorld(){
        return "Hello World";
    }
}
