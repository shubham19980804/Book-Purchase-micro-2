package com.lib.model;

import java.io.Serializable;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;
@SuppressWarnings("serial")
@Entity
@Data
@Getter
@Setter
public class PurchaseBook implements Serializable{
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE)
   private Long BookId;
private	String Title;
private	String Price;
public Long getBookId() {
	return BookId;
}
public void setBookId(Long bookId) {
	BookId = bookId;
}
public String getTitle() {
	return Title;
}
public void setTitle(String title) {
	Title = title;
}
public String getPrice() {
	return Price;
}
public void setPrice(String price) {
	Price = price;
}



}

