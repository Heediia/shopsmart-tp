package com.shopsmart.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopsmart.product.domain.Produit;

public interface ProduitRepository extends JpaRepository<Produit, Long> {
}