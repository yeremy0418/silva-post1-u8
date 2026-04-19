package com.example.inventariocqrs.domain;

public class StockInsuficienteException extends RuntimeException {

	public StockInsuficienteException(ProductoId id, int stockDisponible, int unidadesSolicitadas) {
		super("Stock insuficiente para producto %s. Disponible: %d, solicitado: %d"
				.formatted(id, stockDisponible, unidadesSolicitadas));
	}
}

