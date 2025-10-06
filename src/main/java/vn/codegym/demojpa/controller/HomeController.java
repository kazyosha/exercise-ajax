package vn.codegym.demojpa.controller;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class HomeController {

    @GetMapping("/")
    public String home() {
        return "index";
    }

//    @GetMapping(value = "/users", produces = MediaType.APPLICATION_JSON_VALUE)
//    public List<User> getUsers() {
//        RestTemplate rt = new RestTemplate();
//        List<User> users = rt.getForObject("https://jsonplaceholder.typicode.com/users", List.class);
//        return users;
//    }
}
