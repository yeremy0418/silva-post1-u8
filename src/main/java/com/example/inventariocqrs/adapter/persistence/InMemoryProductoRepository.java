package com.example.inventariocqrs.adapter.persistence;

import com.example.inventariocqrs.command.repository.ProductoWriteRepository;
import com.example.inventariocqrs.domain.Producto;
import com.example.inventariocqrs.domain.ProductoId;
import com.example.inventariocqrs.query.model.ProductoView;
import com.example.inventariocqrs.query.repository.ProductoReadRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;

@Repository
public class InMemoryProductoRepository implements ProductoWriteRepository, ProductoReadRepository {

    private final Map<String, Producto> store = new ConcurrentHashMap<>();

    @Override
    public void guardar(Producto producto) {
        store.put(producto.getId().value(), producto);
    }

    @Override
    public Optional<Producto> buscarPorId(ProductoId id) {
        return Optional.ofNullable(store.get(id.value()));
    }

    @Override
    public void eliminarPorId(ProductoId id) {
        store.remove(id.value());
    }

    @Override
    public List<ProductoView> buscarTodos() {
        return store.values().stream()
                .map(this::toView)
                .toList();
    }

    @Override
    public Optional<ProductoView> buscarPorId(String productoId) {
        return Optional.ofNullable(store.get(productoId)).map(this::toView);
    }

    private ProductoView toView(Producto p) {
        return new ProductoView(
                p.getId().value(),
                p.getNombre(),
                p.getCategoria(),
                p.getPrecioUnitario(),
                p.getStockDisponible(),
                ProductoView.calcularEstado(p.getStockDisponible())
        );
    }
}
