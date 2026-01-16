package com.turing.jpa.model.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity (name = "Book")// means map this Book as table
public class Book {
	
	@Id // means primary key
	@GeneratedValue(strategy = GenerationType.IDENTITY)// means id is auto generate
	private Long idbook;
	
	@Column
	String title;
	
	@Column
	String author;
	
	@Column
	String description;
	
	@Column
	Long price;
}
