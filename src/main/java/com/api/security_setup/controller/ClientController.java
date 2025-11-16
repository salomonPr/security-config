package com.api.security_setup.controller;

import com.api.security_setup.entity.Client;
import com.api.security_setup.repository.ClientRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.List;

@RestController
public class ClientController {

    private final ClientRepository client;

    public ClientController(ClientRepository client) {
        this.client = client;
    }

    @GetMapping("/api/public")
    public String publicAccess(){
        return "this is for public access";
    }

    @GetMapping("/api/user")
    public List<Client> getUser(){
        return client.findAll();
    }

    @GetMapping("/api/admin")
    public List<Client> adminAccess(){
        return client.findAll();
    }


}
