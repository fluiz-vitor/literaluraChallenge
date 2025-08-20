package com.br.challenge.literalura.controler;

import com.br.challenge.literalura.model.Languages;
import com.br.challenge.literalura.service.LivroService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Arrays;
import java.util.Scanner;

@Component
public class Main {
	private final Scanner scanner;
	private final LivroService livroService;
	
	@Autowired
	public Main(LivroService livroService) {
		this.livroService = livroService;
		this.scanner = new Scanner(System.in);
	}
	
	public void exibirMenu() {
		int opcao = -1;
		
		do {
			exibirOpcoesMenu();
			opcao = lerOpcao();
			processarOpcao(opcao);
		} while (opcao != 0);
		
		System.out.println("Aplicação encerrada. Obrigado!");
		scanner.close();
	}
	
	private void exibirOpcoesMenu() {
		String menu = """
				\n============ LITERALURA ============
				1 - Buscar livro por título
				2 - Listar livros registrados
				3 - Listar autores registrados
				4 - Listar autores vivos em um determinado ano
				5 - Listar livros por idioma
				6 - Buscar livro por título exato
				0 - Sair
				====================================
				""";
		System.out.println(menu);
	}
	
	private int lerOpcao() {
		System.out.print("Escolha uma opção: ");
		try {
			return Integer.parseInt(scanner.nextLine().trim());
		} catch (NumberFormatException e) {
			return -1;
		}
	}
	
	private void processarOpcao(int opcao) {
		switch (opcao) {
			case 1 -> buscarLivroPorTitulo();
			case 2 -> livroService.listarLivros();
			case 3 -> livroService.listarAutores();
			case 4 -> listarAutoresVivosEmAno();
			case 5 -> listarLivrosPorIdioma();
			case 6 -> buscarLivroPorTituloExato();
			case 0 -> System.out.println("Encerrando aplicação...");
			default -> System.out.println("Opção inválida! Digite um número entre 0 e 6.");
		}
	}
	
	private void buscarLivroPorTitulo() {
		System.out.print("Digite o título do livro: ");
		String titulo = scanner.nextLine().trim();
		
		if (titulo.isEmpty()) {
			System.out.println("Título não pode estar vazio!");
			return;
		}
		
		livroService.buscarLivroPorTitulo(titulo);
	}
	
	private void listarAutoresVivosEmAno() {
		System.out.print("Digite um ano para listar os autores vivos a partir dele: ");
		try {
			int ano = Integer.parseInt(scanner.nextLine().trim());
			livroService.listarAutoresVivosEmAno(ano);
		} catch (NumberFormatException e) {
			System.out.println("Ano inválido! Digite um número válido.");
		}
	}
	
	private void listarLivrosPorIdioma() {
		String idiomasDisponiveis = """
				Idiomas disponíveis:
				%s
				Escolha um idioma (digite o código):
				""".formatted(Arrays.stream(Languages.values())
						.map(language -> language.getCode() + " - " + language.getDisplayName())
						.reduce((a, b) -> a + "\n" + b)
						.orElse("Nenhum idioma disponível"));
		
		System.out.println(idiomasDisponiveis);
		String codigoIdioma = scanner.nextLine().trim();
		
		if (codigoIdioma.isEmpty()) {
			System.out.println("Código do idioma não pode estar vazio!");
			return;
		}
		
		livroService.buscarLivrosPorIdioma(codigoIdioma);
	}
	
	private void buscarLivroPorTituloExato() {
		System.out.print("Digite o título exato do livro: ");
		String titulo = scanner.nextLine().trim();
		
		if (titulo.isEmpty()) {
			System.out.println("Título não pode estar vazio!");
			return;
		}
		
		livroService.buscarLivroPorTituloExato(titulo);
	}
}
