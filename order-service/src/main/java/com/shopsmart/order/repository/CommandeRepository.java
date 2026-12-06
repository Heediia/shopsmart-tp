package com.shopsmart.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.shopsmart.order.domain.Commande;

public interface CommandeRepository extends JpaRepository<Commande, Long> {
}