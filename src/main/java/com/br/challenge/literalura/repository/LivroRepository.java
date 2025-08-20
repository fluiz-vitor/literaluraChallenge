package com.br.challenge.literalura.repository;

import com.br.challenge.literalura.model.AutorInfo;
import com.br.challenge.literalura.model.Languages;
import com.br.challenge.literalura.model.Livro;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface LivroRepository extends JpaRepository<Livro, Long> {
	
	boolean existsByTitulo(String titulo);
	
	Optional<Livro> findByTitulo(String titulo);
	
	@Query("SELECT l FROM Livro l WHERE LOWER(l.titulo) LIKE LOWER(CONCAT('%', :titulo, '%'))")
	List<Livro> findByTituloContainingIgnoreCase(@Param("titulo") String titulo);
	
	@Query("SELECT DISTINCT a FROM Livro l JOIN l.autores a ORDER BY a.name")
	List<AutorInfo> findAllAutores();
	
	@Query("SELECT DISTINCT a FROM Livro l JOIN l.autores a " +
		   "WHERE a.anoNasc <= :ano AND (a.anoFale IS NULL OR a.anoFale >= :ano) " +
		   "ORDER BY a.name")
	List<AutorInfo> findAutoresVivosEmAno(@Param("ano") Integer ano);
	
	List<Livro> findByLanguages(Languages languages);
	
	@Query("SELECT l FROM Livro l ORDER BY l.downloads DESC")
	List<Livro> findAllOrderByDownloadsDesc();
	
	@Query("SELECT COUNT(l) FROM Livro l WHERE l.languages = :language")
	long countByLanguage(@Param("language") Languages language);
}
