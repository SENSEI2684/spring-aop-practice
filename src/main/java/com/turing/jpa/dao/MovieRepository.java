package com.turing.jpa.dao;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import com.turing.jpa.dto.MovieandActorName;
import com.turing.jpa.dto.TitleAndGenre;
import com.turing.jpa.dto.TitleGenre;

import com.turing.jpa.model.entity.Movie;

@Repository
public interface MovieRepository extends JpaRepository<Movie, Long>,JpaSpecificationExecutor<Movie>{
	
	
	List<Movie> findByTitleIgnoreCase(String title);// ignoreCase ignore A a 
	
	List<Movie> findByTitleContains(String title);
	
	List<Movie> findByTitleLike(String title);
	//NotLike ( reverse function of Like )
	
	
	List<Movie> findByTitleAndGenreAllIgnoreCase(String title,String genre);
	
	List<Movie> findByYear(Long year);
	
	List<Movie> findByGenreIn(List<String> genre);// use with In
	//NotIn ( reverse function of In )
	
	List<Movie> findFirst2ByGenre(String genre);
	
	List<Movie> findByYearGreaterThan(Long year); 
	//GreaterThanEqual , LessThan , LessThanEqual
	
	List<Movie> findByYearBetween(Long startYear, Long endYear);
	
	List<Movie> findByYearAndGenre(Long year, String genre); // that order must be same as @Entity Field
	
	List<Movie> findByYearOrGenre(Long year, String genre);
	
	List<Movie> findByGenreOrderByYear(String genre);
	
	List<Movie> findByGenreOrderByYearDesc(String genre);
	
	List<Movie> findDistinctMovieByGenre(String genre);// remove if there is column duplicate 
	
	long countByGenre(String genre);
	
	boolean existsMovieByGenre(String genre);
	
	long deleteByGenre(String genre);
	
	@Query("select m from Movie m where year =?1")
	List<Movie> findMovieByYear(Long year);
	
	@Query(value = "SELECT * FROM Movie m WHERE year =?1", nativeQuery =true)
	List<Movie> findMovieByYearNative(Long year);
	
	@Query("select m from Movie m") // movie is entity and m is alias 
	List<Movie> findAllMovie();

	@Query("select m from Movie m where m.genre = ?1")
	List<Movie> findAllMovieWithGenre(String genre);
	
	@Query("select count(m) from Movie m where m.genre = ?1")
	Long findMovieCountWithGenre(String genre);
	
	@Query("select m.title as title ,m.genre as genre from Movie m") 	
	List<TitleAndGenre> findAllMovieWithTitleAndGenreWithInterfaceProjection();
	
	@Query("select new com.turing.jpa.dto.TitleGenre(m.title as title ,m.genre as genre) from Movie m") 
	List<TitleGenre> findAllMovieWithTitleAndGenreWithRecordProjection();
	
	@Query("select m from Movie m where m.year < ?1")
	List<Movie> findAllMovieWithYearLessThan(Long year);
	
	@Query("select m from Movie m Join m.actors a where a.name.fullName =?1 ")
	List<Movie> findMovieWithActorFullName(String name);
	
	@Query("select m as movie,a.name.fullName as fullName from Movie m Left Join m.actors a ON a.id = ?1")
	List<MovieandActorName> findMovieWithActorIdLeftJoin(Long id);
	
	@Query("select m from Movie m Order by m.year")
	List<Movie> findMovieWithOrderByYear( );
	
	@Transactional
	@Modifying
	@Query("Update Movie m set m.genre=?2  where m.id = ?1")
	int updateMovieGenreById(Long id,String genre);
	
	@Transactional
	@Modifying
	@Query("Delete Movie m where m.id = ?1")
	int deleteMovieById(Long id);
	
	@Transactional
	@Modifying
	@Query("Insert Movie(title) values (?1),(?2)")
	int insertTwoMovie(String m1,String m2);
	
	@Transactional
	@Modifying
	@Query("Insert Movie(title) values (:m1),(:m2)") // write with : parameter name
	int insertTwoMovieNamepara(String m1,String m2);
}
