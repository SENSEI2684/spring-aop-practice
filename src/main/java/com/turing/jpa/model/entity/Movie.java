package com.turing.jpa.model.entity;


import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

import jakarta.persistence.CascadeType;
import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.JoinTable;
import jakarta.persistence.ManyToMany;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToMany;
import jakarta.persistence.OneToOne;
import lombok.Getter;
import lombok.Setter;
import lombok.ToString;

@Getter
@Setter
@Entity
public class Movie extends BaseEntity{
	
	@Column
	String title;
	@Column
	Long year;
	@Column
	String genre;
	
	@OneToOne( optional = false, // means there is no optional data must exist
				mappedBy = "movie", // field name of @JoinColumn that u want to map
				cascade = CascadeType.ALL,					
				fetch = FetchType.LAZY)//in onetoone fetch type is default Eager
	MovieDetails movieDetails;

	
	@OneToMany( cascade = CascadeType.ALL,
			orphanRemoval = true,
			mappedBy = "movie")//in onetomany fetchtype is default lazy
	List<Comment> comment = new ArrayList<>();
	
	
	@ManyToMany( fetch = FetchType.LAZY,
				cascade = {CascadeType.MERGE,CascadeType.PERSIST}) // in manytomany cannot use cascade = ALL 
	@JoinTable(name = "actor_in_movie", // table name
				joinColumns = { @JoinColumn(name = "movie_id")},
				inverseJoinColumns = { @JoinColumn(name = "actor_id")})
	private Set<Actor>actors = new HashSet<>();
	
	
	
	@Override
	public String toString() {
		return "Movie [title=" + title + ", year=" + year + ", genre=" + genre + "]";
	}
}
