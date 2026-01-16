package com.turing.jpa.model.entity;


import java.time.LocalDateTime;
import java.util.Date;

import org.hibernate.annotations.Formula;

import jakarta.persistence.Column;
import jakarta.persistence.EnumType;
import jakarta.persistence.Enumerated;
import jakarta.persistence.MappedSuperclass;
import jakarta.persistence.Transient;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@MappedSuperclass 
public class Human extends BaseEntity{

	
//	@Column
//	String firstName;
//	
//	@Column
//	String lastName;
//	
//	//@Transient// mean is will not consider as a table column just temp store in MeM
//	@Formula(value = "CONCAT(first_name,\" \",last_name)")//CONCAT is sql command it join first_name, space , last_name as per formula
//	String fullName;
	
	
	Name name;
	
	@Formula(value = "timestampdiff (year,birthday,curdate())")
	Integer age;
	
	@Column
	Date birthday;
	
	@Column
	@Enumerated(EnumType.ORDINAL)//MALE is 0, FEMALE is 1
	Gender gender;
	
	@Override
	public String toString() {
		return "Human [firstName=" + name.firstName + ", lastName=" + name.lastName + ", birthday=" + birthday + ", gender="
				+ gender + "]";
	}
}
