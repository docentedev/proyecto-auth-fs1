package com.colegio.bff.services;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicLong;

import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import com.colegio.bff.dto.ProductRequest;
import com.colegio.bff.dto.ProductResponse;

@Service
public class ProductService {

	private final ArrayList<ProductResponse> products = new ArrayList<>();
	private final AtomicLong sequence = new AtomicLong(0);

	public List<ProductResponse> findAll() {
		return List.copyOf(products);
	}

	public ProductResponse findById(long id) {
		return products.stream()
			.filter(product -> product.id() == id)
			.findFirst()
			.orElseThrow(() -> new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado"));
	}

	public ProductResponse create(ProductRequest request) {
		ProductResponse created = new ProductResponse(sequence.incrementAndGet(), request.name(), request.price());
		products.add(created);
		return created;
	}

	public ProductResponse update(long id, ProductRequest request) {
		for (int index = 0; index < products.size(); index++) {
			ProductResponse current = products.get(index);
			if (current.id() == id) {
				ProductResponse updated = new ProductResponse(id, request.name(), request.price());
				products.set(index, updated);
				return updated;
			}
		}

		throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
	}

	public void delete(long id) {
		boolean removed = products.removeIf(product -> product.id() == id);
		if (!removed) {
			throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Producto no encontrado");
		}
	}
}
