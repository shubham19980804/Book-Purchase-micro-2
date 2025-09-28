package com.lib.controller;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import com.lib.model.PurchaseBook;
import com.lib.service.PurchaseService;
@RestController
@RequestMapping("/api/purchasebooks")
public class BookpurchaseController {
@Autowired
private	PurchaseService purchaseService;
@Autowired
private final RabbitTemplate rabbitTemplate;
public BookpurchaseController(RabbitTemplate rabbitTemplate) {
    this.rabbitTemplate = rabbitTemplate;
}
private final String PURCHASE_QUEUE = "Book_Purchase_Queue";
	@PostMapping
	public ResponseEntity<String> bookpurchase(@RequestBody PurchaseBook pbook)	{
		System.out.println("    " +pbook.getTitle());
		System.out.println("    " +pbook.getPrice());
		purchaseService.purchaseBooks(pbook);
	rabbitTemplate.convertAndSend(PURCHASE_QUEUE,pbook);
	return ResponseEntity.ok("book purchased successfully");
}}
