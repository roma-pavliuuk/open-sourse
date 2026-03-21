package edu.pzks.opensource;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo")
public class MyController {

    @GetMapping("/hello/user")
    String helloUser(){
        return "<h1>user user</h1>";
    }

    @GetMapping("/hello/admin")
    String helloAdmin(){
        return "<h1>hello admin</h1>";
    }

    @GetMapping("/hello/unknown")
    String helloUnknown(){
        return "<h1>hello unknown</h1>";
    }
}
