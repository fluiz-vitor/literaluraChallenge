package com.br.challenge.literalura.service;

public interface IConverteDados {
	<T> T converter(String json, Class<T> classe);
}
