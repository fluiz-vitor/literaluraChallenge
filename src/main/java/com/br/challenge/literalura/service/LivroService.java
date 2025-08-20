package com.br.challenge.literalura.service;

import com.br.challenge.literalura.model.*;
import com.br.challenge.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.Comparator;
import java.util.List;
import java.util.Optional;

@Service
public class LivroService {
	private final ConsumoApi consumoApi;
	private final ConverteDados conversor;
	private final LivroRepository repository;
	private static final String BASE_URL = "https://gutendex.com/books/";
	
	@Autowired
	public LivroService(ConsumoApi consumoApi, ConverteDados conversor, LivroRepository repository) {
		this.consumoApi = consumoApi;
		this.conversor = conversor;
		this.repository = repository;
	}
	
	@Transactional
	public void buscarLivroPorTitulo(String titulo) {
		if (titulo == null || titulo.trim().isEmpty()) {
			System.out.println("Título não pode estar vazio!");
			return;
		}
		
		try {
			String url = BASE_URL + "?search=" + titulo.trim().replace(" ", "%20");
			System.out.println("Buscando livros com o título: " + titulo);
			
			String json = consumoApi.obterDados(url);
			
			Dados dados = conversor.converter(json, Dados.class);
			
			if (dados.results().isEmpty()) {
				System.out.println("Nenhum livro encontrado com o título: " + titulo);
				return;
			}
			
			System.out.println("Encontrados " + dados.results().size() + " livros:");
			
			for (LivroInfo livroInfo : dados.results()) {
				try {
					if (repository.existsByTitulo(livroInfo.titulo())) {
						System.out.println("Livro já cadastrado: " + livroInfo.titulo());
						continue;
					}
				} catch (Exception e) {
					System.out.println("Erro ao verificar se livro existe: " + e.getMessage());
					System.out.println("Continuando com a criação do livro...");
				}
				
				Livro livro = new Livro(
						livroInfo.titulo(),
						livroInfo.autores(),
						livroInfo.languages(),
						livroInfo.downloads()
				);
				
				repository.save(livro);
				System.out.println("Livro salvo com sucesso: " + livro.getTitulo());
			}
		} catch (Exception e) {
			System.out.println("Erro ao buscar livro: " + e.getMessage());
			System.out.println("Detalhes do erro: " + e.getClass().getSimpleName());
			if (e.getCause() != null) {
				System.out.println("Causa: " + e.getCause().getMessage());
			}
		}
	}
	
	public void listarLivros() {
		List<Livro> livros = repository.findAllOrderByDownloadsDesc();
		
		if (livros.isEmpty()) {
			System.out.println("Nenhum livro registrado ainda!");
			return;
		}
		
		System.out.println("\n============ LIVROS REGISTRADOS ============");
		livros.forEach(livro -> {
			System.out.println(livro);
			System.out.println();
		});
	}
	
	public void listarAutores() {
		List<AutorInfo> autores = repository.findAllAutores();
		
		if (autores.isEmpty()) {
			System.out.println("Nenhum autor registrado ainda!");
			return;
		}
		
		System.out.println("\n============ AUTORES REGISTRADOS ============");
		autores.forEach(autor -> {
			System.out.println(autor);
			System.out.println();
		});
	}
	
	public void listarAutoresVivosEmAno(int ano) {
		if (ano < 0 || ano > 2100) {
			System.out.println("Ano inválido! Digite um ano entre 0 e 2100.");
			return;
		}
		
		List<AutorInfo> autoresVivos = repository.findAutoresVivosEmAno(ano);
		
		if (autoresVivos.isEmpty()) {
			System.out.println("Nenhum autor vivo encontrado no ano: " + ano);
			return;
		}
		
		System.out.println("\n============ AUTORES VIVOS EM " + ano + " ============");
		autoresVivos.forEach(autor -> {
			System.out.println(autor);
			System.out.println();
		});
	}
	
	public void buscarLivrosPorIdioma(String codigoIdioma) {
		try {
			Languages language = Languages.fromCode(codigoIdioma);
			List<Livro> livros = repository.findByLanguages(language);
			
			if (livros.isEmpty()) {
				System.out.println("Nenhum livro encontrado no idioma: " + language.getDisplayName());
				return;
			}
			
			System.out.println("\n============ LIVROS EM " + language.getDisplayName().toUpperCase() + " ============");
			livros.forEach(livro -> {
				System.out.println(livro);
				System.out.println();
			});
			
			long total = repository.countByLanguage(language);
			System.out.println("Total de livros em " + language.getDisplayName() + ": " + total);
			
		} catch (IllegalArgumentException e) {
			System.out.println("Código de idioma inválido: " + codigoIdioma);
			System.out.println("Códigos válidos: " + String.join(", ", 
					java.util.Arrays.stream(Languages.values())
							.map(Languages::getCode)
							.toList()));
		} catch (Exception e) {
			System.out.println("Erro ao buscar livros por idioma: " + e.getMessage());
		}
	}
	
	public void buscarLivroPorTituloExato(String titulo) {
		Optional<Livro> livro = repository.findByTitulo(titulo);
		
		if (livro.isPresent()) {
			System.out.println("\n============ LIVRO ENCONTRADO ============");
			System.out.println(livro.get());
		} else {
			System.out.println("Livro não encontrado: " + titulo);
		}
	}
}
