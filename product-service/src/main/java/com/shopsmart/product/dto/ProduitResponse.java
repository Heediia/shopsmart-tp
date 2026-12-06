package com.shopsmart.product.dto;

import java.math.BigDecimal;

import com.shopsmart.product.domain.Produit;

public record ProduitResponse(Long id, String reference, String nom, BigDecimal prix, int stock) {
    public static ProduitResponse from(Produit p) {
        return new ProduitResponse(p.getId(), p.getReference(), p.getNom(), p.getPrix(), p.getStock());
    }
}