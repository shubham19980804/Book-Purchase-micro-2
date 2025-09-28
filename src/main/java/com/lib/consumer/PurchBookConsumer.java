package com.lib.consumer;
import org.springframework.amqp.rabbit.annotation.RabbitListener;
import org.springframework.stereotype.Component;
import com.lib.model.PurchaseBook;
@Component
public class PurchBookConsumer {
@RabbitListener(queues ="Book_Purchase_Queue", containerFactory = "rabbitListenerContainerFactory")
		public void purchasebook(PurchaseBook pbook ) {
			System.out.println("new book purchase  " +pbook.getTitle());
		}}
