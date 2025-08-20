package com.br.challenge.literalura.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "livros")
public class Livro {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(unique = true, nullable = false)
	private String titulo;
	
	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(
			name = "livro_autor",
			joinColumns = @JoinColumn(name = "livro_id"),
			inverseJoinColumns = @JoinColumn(name = "autor_id")
	)
	private List<AutorInfo> autores;
	
	@Enumerated(EnumType.STRING)
	@Column(nullable = false)
	private Languages languages;
	
	private Double downloads;
	
	public Livro() {
		this.autores = new ArrayList<>();
	}
	
	public Livro(String titulo, List<Autores> autoresDTO, List<String> languages, Double downloads) {
		this();
		this.titulo = titulo;
		this.languages = Languages.fromCode(languages.get(0));
		this.downloads = downloads;
		
		for (Autores autorDTO : autoresDTO) {
			AutorInfo autor = new AutorInfo(
					autorDTO.name(), 
					autorDTO.anoNasc(),
					autorDTO.anoFale()
			);
			this.autores.add(autor);
		}
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getTitulo() {
		return titulo;
	}
	
	public void setTitulo(String titulo) {
		this.titulo = titulo;
	}
	
	public List<AutorInfo> getAutores() {
		return autores;
	}
	
	public void setAutores(List<AutorInfo> autores) {
		this.autores = autores;
	}
	
	public Languages getLanguages() {
		return languages;
	}
	
	public void setLanguages(Languages languages) {
		this.languages = languages;
	}
	
	public Double getDownloads() {
		return downloads;
	}
	
	public void setDownloads(Double downloads) {
		this.downloads = downloads;
	}
	
	@Override
	public String toString() {
		return String.format("Livro: %s | Idioma: %s | Downloads: %.0f | Autores: %s", 
				titulo, 
				languages.getDisplayName(), 
				downloads != null ? downloads : 0.0,
				autores.stream()
						.map(AutorInfo::getName)
						.reduce((a, b) -> a + ", " + b)
						.orElse("Desconhecido"));
	}
}


