package com.lib.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.lib.model.PurchaseBook;
import com.lib.repository.PurchaseRepository;

@Service 
public class PurchaseService {
@Autowired
private PurchaseRepository prepo;
	public String purchaseBooks(PurchaseBook pbook) {
		prepo.save(pbook);
		return "book purchased successfully";
	}
}
