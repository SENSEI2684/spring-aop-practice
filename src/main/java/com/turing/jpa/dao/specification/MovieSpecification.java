package com.turing.jpa.dao.specification;


import com.turing.jpa.model.entity.Actor;
import com.turing.jpa.model.entity.Movie;
import java.util.ArrayList;
import java.util.List;

import org.springframework.data.domain.Sort.Order;
import org.springframework.data.jpa.domain.Specification;

import jakarta.persistence.Entity;
import jakarta.persistence.criteria.CriteriaBuilder;
import jakarta.persistence.criteria.CriteriaQuery;
import jakarta.persistence.criteria.Join;
import jakarta.persistence.criteria.Predicate;
import jakarta.persistence.criteria.Root;
import jakarta.persistence.criteria.CriteriaBuilder.In;
                   // single combined Predicate
public class MovieSpecification {
	
// root = Movie
	//Root<T> root, CriteriaQuery<?> query, CriteriaBuilder builder
	 public static Specification<Movie> getAllMovieInYear(Long year) {
		    return (root, query, builder) -> {
		      return builder.equal(root.get("year"), year);
		    };
	 }
	 public static Specification<Movie> getAllMovieByTitle(String title) {
		    return (root, query, builder) -> {
		      return builder.equal(root.get("title"), title);
		    };
	}	  
	 
	 public static Specification<Movie> getMovieByTitleOrYearNormalQuery(String title,Long year) {
		    return (root, query, builder) -> { 
		      return builder.and
		    		  (builder.equal(root.get("title"), title), builder.equal(root.get("year"), year)); // where movie.title = title AND movie.year = year
		    };
	 }
	
	 public static Specification<Movie> getMovieByYear(Long i) { //normal method / no lambda
			return new Specification<Movie>() {
				private static final long serialVersionUID = 1L;

				@Override
				public Predicate toPredicate(Root<Movie> root, CriteriaQuery<?> query, CriteriaBuilder cb) {
					return cb.equal(root.<Long>get("year"), i);
				}

			};
		}
	 
	 public static Specification<Movie> getMovieByTitleOrYear(String title , Long year){
		 return (root, query, cb)->{
			 List<Predicate> predicates = new ArrayList<Predicate>();
			 
			 if(title != null) {
				 predicates.add(cb.equal(root.get("title"), title));
			 }
			 if(year != null) {
				 predicates.add(cb.equal(root.get("year"), year));
			 }		
			 if(predicates.size() != 0) {
				 Predicate or = cb.or(predicates.toArray(new Predicate[] {}));
				 query.where(or);
				 return or;
			 }
			 else {
				 return query.getRestriction();// return query with FROM Movie; no where include
			 }
		 };
	 }
	 
	 public static Specification<Movie> getMovieWithActorName(String title,String name){
		 return(root, query , cb) -> {
			 List<Predicate> predicates = new ArrayList<Predicate>();
			 Join<Movie,Actor> actor = root.join("actors"); // that expression actors is Actor variable name from Movie @Entity
			 
			 if(title != null) {
				 predicates.add(cb.equal(root.get("title"), title));
			 }
			 if(name != null) {
				 predicates.add(cb.like(actor.get("name").get("fullName"), "%" + name + "%"));
			 }		
			 if(predicates.size() != 0) {
				
				 Predicate or = cb.or(predicates.toArray(new Predicate[] {}));
				 query.where(or);
				 return or;
			 }
			 else {
				 return query.getRestriction();// return query with FROM Movie; no where include
			 }
		 };
	 }
	 
	 public static Specification<Movie> getMovieWithOrderBy() {
		    return (root, query, cb) -> {
		    	
		     query.orderBy(cb.asc(root.get("year")));
		     return query.getRestriction();
		    };
	}	
	 
	 public static Specification<Movie> getMovieInGenere(List<String> genres) {
		    return (root, query, builder) -> {
		    	
		    In<String> inClause = builder.in(root.get("genre"));	
		    for (String genre : genres) {
		        inClause.value(genre);
		    }
		    return inClause;
		  };
	} 
}






