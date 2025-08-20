package com.br.challenge.literalura.service;

import org.springframework.stereotype.Service;
import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.time.Duration;

@Service
public class ConsumoApi {
	private final HttpClient client;
	
	public ConsumoApi() {
		this.client = HttpClient.newBuilder()
				.followRedirects(HttpClient.Redirect.ALWAYS)
				.connectTimeout(Duration.ofSeconds(30))
				.build();
	}
	
	public String obterDados(String endereco) {
		System.out.println("Fazendo requisição para: " + endereco);
		
		HttpRequest request = HttpRequest.newBuilder()
				.uri(URI.create(endereco))
				.timeout(Duration.ofSeconds(30))
				.header("User-Agent", "LiteraluraApp/1.0")
				.GET()
				.build();
		
		try {
			System.out.println("Aguardando resposta da API...");
			HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
			
			if (response.statusCode() != 200) {
				throw new RuntimeException("Erro na requisição HTTP: " + response.statusCode());
			}
			
			System.out.println("Resposta recebida com sucesso!");
			return response.body();
		} catch (IOException e) {
			throw new RuntimeException("Erro de I/O na requisição: " + e.getMessage(), e);
		} catch (InterruptedException e) {
			Thread.currentThread().interrupt();
			throw new RuntimeException("Requisição interrompida: " + e.getMessage(), e);
		}
	}
}
