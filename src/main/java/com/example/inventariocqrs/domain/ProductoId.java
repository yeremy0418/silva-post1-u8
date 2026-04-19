package com.example.inventariocqrs.domain;

import java.util.UUID;

public record ProductoId(String value) {

	public ProductoId {
		if (value == null || value.isBlank()) {
			throw new IllegalArgumentException("Id de producto es obligatorio");
		}
	}

	public static ProductoId nuevo() {
		return new ProductoId(UUID.randomUUID().toString());
	}

	@Override
	public String toString() {
		return value;
	}
}
