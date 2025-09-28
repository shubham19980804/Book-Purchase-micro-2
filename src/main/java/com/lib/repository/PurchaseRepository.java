package com.lib.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.lib.model.PurchaseBook;

public interface PurchaseRepository extends JpaRepository<PurchaseBook, Long> {

}
