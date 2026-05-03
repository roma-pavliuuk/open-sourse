package edu.pzks.opensource;


import org.springframework.security.access.prepost.PreAuthorize;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/demo")
public class MyController {

    @GetMapping("/hello/user")
    @PreAuthorize("hasRole('client_user')")
    String helloUser(){
        return "<h1>hello user</h1>";
    }

    @GetMapping("/hello/admin")
    @PreAuthorize("hasRole('client_admin')")
    String helloAdmin(){
        return "<h1>hello admin</h1>";
    }

    @GetMapping("/hello/unknown")
    String helloUnknown(){
        return "<h1>hello unknown</h1>";
    }
}
