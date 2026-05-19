package com.example.java_exam.controller;

import com.example.java_exam.dto.ClientDTO;
import com.example.java_exam.service.ClientService;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

@Controller
@RequestMapping(value = "/client")
public class ClientController {
    private final ClientService service;

    public ClientController(ClientService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<Boolean> saveClient(@RequestBody ClientDTO dto){
        boolean response = service.saveClient(dto);

        return ResponseEntity.ok(response);
    }

}
