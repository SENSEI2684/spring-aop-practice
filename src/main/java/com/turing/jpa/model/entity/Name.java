package com.turing.jpa.model.entity;

import java.util.Date;

import org.hibernate.annotations.Formula;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Embeddable
public class Name {

	@Column
	String firstName;
	
	@Column
	String lastName;
	
	@Formula(value = "CONCAT(first_name,\" \",last_name)")//CONCAT is sql command it join first_name, space , last_name as per formula
	String fullName;
}
