package com.manavcodes.userservice.controller;


import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class UserServiceController {


@GetMapping("/api/user/heathCheck")
public String healthCheck(){
    return "user service is up a nd running!!";
}

}
