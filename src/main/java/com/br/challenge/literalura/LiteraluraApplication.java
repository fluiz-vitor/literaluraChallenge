package com.br.challenge.literalura;

import com.br.challenge.literalura.controler.Main;
import com.br.challenge.literalura.repository.LivroRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class LiteraluraApplication implements CommandLineRunner {
	
	private final Main main;
	private final ApplicationContext context;
	private final LivroRepository livroRepository;
	
	@Autowired
	public LiteraluraApplication(Main main, ApplicationContext context, LivroRepository livroRepository) {
		this.main = main;
		this.context = context;
		this.livroRepository = livroRepository;
	}
	
	public static void main(String[] args) {
		SpringApplication.run(LiteraluraApplication.class, args);
	}
	
	@Override
	public void run(String... args) throws Exception {
		try {
			System.out.println("Aguardando inicialização completa da aplicação...");
			Thread.sleep(3000); // Aguarda 3 segundos para garantir que as tabelas sejam criadas
			
			// Força a criação das tabelas fazendo uma operação simples
			try {
				livroRepository.count();
				System.out.println("Banco de dados inicializado com sucesso!");
			} catch (Exception e) {
				System.out.println("Erro ao inicializar banco de dados: " + e.getMessage());
				System.exit(1);
			}
			
			System.out.println("Aplicação inicializada com sucesso!");
			main.exibirMenu();
		} catch (Exception e) {
			System.err.println("Erro na execução da aplicação: " + e.getMessage());
			System.exit(1);
		}
	}
}
