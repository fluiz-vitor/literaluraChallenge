package com.br.challenge.literalura.model;

public enum Languages {
	ENGLISH("en", "Inglês"),
	SPANISH("es", "Espanhol"),
	FRENCH("fr", "Francês"),
	ITALIAN("it", "Italiano"),
	PORTUGUESE("pt", "Português");
	
	private final String code;
	private final String displayName;
	
	Languages(String code, String displayName) {
		this.code = code;
		this.displayName = displayName;
	}
	
	public static Languages fromCode(String code) {
		for (Languages language : Languages.values()) {
			if (language.code.equalsIgnoreCase(code)) {
				return language;
			}
		}
		throw new IllegalArgumentException("Código de idioma não encontrado: " + code);
	}
	
	public String getCode() {
		return code;
	}
	
	public String getDisplayName() {
		return displayName;
	}
	
	@Override
	public String toString() {
		return code + " - " + displayName;
	}
}
