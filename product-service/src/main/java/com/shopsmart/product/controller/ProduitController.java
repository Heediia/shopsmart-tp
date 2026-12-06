package com.shopsmart.product.controller;

import java.util.List;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.shopsmart.product.dto.ProduitResponse;
import com.shopsmart.product.dto.ReservationRequest;
import com.shopsmart.product.dto.ReservationResponse;
import com.shopsmart.product.service.ProduitService;

@RestController
@RequestMapping("/api/produits")
public class ProduitController {
    private final ProduitService service;

    public ProduitController(ProduitService service) {
        this.service = service;
    }

    @GetMapping
    public List<ProduitResponse> lister() {
        return service.lister().stream().map(ProduitResponse::from).toList();
    }

    @GetMapping("/{id}")
    public ProduitResponse trouver(@PathVariable Long id) {
        return ProduitResponse.from(service.trouver(id));
    }

    @PostMapping("/{id}/reserver")
    public ReservationResponse reserver(@PathVariable Long id, @RequestBody ReservationRequest req) {
        return service.reserver(id, req.quantite());
    }
}