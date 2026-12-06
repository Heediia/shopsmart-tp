package com.shopsmart.order.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import com.shopsmart.order.domain.Commande;
import com.shopsmart.order.domain.StatutCommande;

public record CommandeResponse(Long id, Long produitId, int quantite, BigDecimal prixUnitaire,
                               StatutCommande statut, LocalDateTime dateCreation) {
    public static CommandeResponse from(Commande c) {
        return new CommandeResponse(c.getId(), c.getProduitId(), c.getQuantite(),
                c.getPrixUnitaire(), c.getStatut(), c.getDateCreation());
    }
}