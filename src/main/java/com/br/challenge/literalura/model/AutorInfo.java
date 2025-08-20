package com.br.challenge.literalura.model;

import jakarta.persistence.*;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "autores")
public class AutorInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	private Long id;
	
	@Column(nullable = false)
	private String name;
	
	private Integer anoNasc;
	private Integer anoFale;
	
	@ManyToMany(mappedBy = "autores")
	private List<Livro> livros;
	
	public AutorInfo() {
		this.livros = new ArrayList<>();
	}
	
	public AutorInfo(String name, Integer anoNasc, Integer anoFale) {
		this.name = name;
		this.anoNasc = anoNasc;
		this.anoFale = anoFale;
		this.livros = new ArrayList<>();
	}
	
	public AutorInfo(String name, Integer anoNasc, Integer anoFale, Livro livro) {
		this(name, anoNasc, anoFale);
		if (livro != null) {
			this.livros.add(livro);
		}
	}
	
	public Long getId() {
		return id;
	}
	
	public void setId(Long id) {
		this.id = id;
	}
	
	public String getName() {
		return name;
	}
	
	public void setName(String name) {
		this.name = name;
	}
	
	public Integer getAnoNasc() {
		return anoNasc;
	}
	
	public void setAnoNasc(Integer anoNasc) {
		this.anoNasc = anoNasc;
	}
	
	public Integer getAnoFale() {
		return anoFale;
	}
	
	public void setAnoFale(Integer anoFale) {
		this.anoFale = anoFale;
	}
	
	public List<Livro> getLivros() {
		return livros;
	}
	
	public void setLivros(List<Livro> livros) {
		this.livros = livros;
	}
	
	public boolean isVivo() {
		return anoFale == null;
	}
	
	@Override
	public String toString() {
		return String.format("Autor: %s (Nascimento: %s, Falecimento: %s)", 
				name, 
				anoNasc != null ? anoNasc.toString() : "Desconhecido",
				anoFale != null ? anoFale.toString() : "Ainda vivo");
	}
}
