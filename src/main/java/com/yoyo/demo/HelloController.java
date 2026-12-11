package com.yoyo.demo;

import org.springframework.web.bind.annotation.*;
import com.yoyo.demo.user.User;

@RestController
@RequestMapping("/api")
public class HelloController {

    @GetMapping("/hello")
    public String hello(@RequestParam(defaultValue = "World") String name) {
        return "Hello, " + name;
    }

    @GetMapping("/com/yoyo/demo/user")
    public User user() {
        return new User(null,"Yoyo", 33);
    }


    @PostMapping("/echo")
    public User echo(@RequestBody User user) {
        return user;
    }
}