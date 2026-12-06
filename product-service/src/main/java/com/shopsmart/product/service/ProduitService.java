package com.shopsmart.product.service;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.server.ResponseStatusException;

import com.shopsmart.product.domain.Produit;
import com.shopsmart.product.dto.ReservationResponse;
import com.shopsmart.product.repository.ProduitRepository;

@Service
public class ProduitService {
    private final ProduitRepository repository;

    public ProduitService(ProduitRepository repository) {
        this.repository = repository;
    }

    public List<Produit> lister() {
        return repository.findAll();
    }

    public Produit trouver(Long id) {
        return repository.findById(id).orElseThrow(() ->
            new ResponseStatusException(HttpStatus.NOT_FOUND, "Produit introuvable"));
    }

    @Transactional
    public ReservationResponse reserver(Long id, int quantite) {
        if (quantite <= 0)
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "Quantité invalide");
        Produit p = trouver(id);
        if (p.getStock() < quantite)
            throw new ResponseStatusException(HttpStatus.CONFLICT, "Stock insuffisant");
        p.setStock(p.getStock() - quantite);
        return new ReservationResponse(p.getId(), quantite, p.getPrix(), p.getStock());
    }
}