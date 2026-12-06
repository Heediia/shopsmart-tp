package com.shopsmart.order.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.shopsmart.order.dto.CommandeRequest;
import com.shopsmart.order.dto.CommandeResponse;
import com.shopsmart.order.service.CommandeService;

@RestController
@RequestMapping("/api/commandes")
public class CommandeController {
    private final CommandeService service;

    public CommandeController(CommandeService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public CommandeResponse creer(@RequestBody CommandeRequest req) {
        return CommandeResponse.from(service.creer(req.produitId(), req.quantite()));
    }

    @GetMapping
    public List<CommandeResponse> lister() {
        return service.lister().stream().map(CommandeResponse::from).toList();
    }
}