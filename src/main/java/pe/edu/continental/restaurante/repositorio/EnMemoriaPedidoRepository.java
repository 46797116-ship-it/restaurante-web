package pe.edu.continental.restaurante.repositorio;

import org.springframework.stereotype.Repository;
import pe.edu.continental.restaurante.modelo.EstadoPedido;
import pe.edu.continental.restaurante.modelo.Pedido;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicLong;

@Repository
public class EnMemoriaPedidoRepository implements PedidoRepository {

    private final Map<Long, Pedido> almacenamiento = new ConcurrentHashMap<>();
    private final AtomicLong secuenciaId = new AtomicLong(0);

    @Override
    public Pedido guardar(Pedido pedido) {
        if (pedido.getId() == null) {
            pedido.setId(secuenciaId.incrementAndGet());
        }
        almacenamiento.put(pedido.getId(), pedido);
        return pedido;
    }

    @Override
    public Optional<Pedido> buscarPorId(Long id) {
        if (id == null) {
            return Optional.empty();
        }
        return Optional.ofNullable(almacenamiento.get(id));
    }

    @Override
    public List<Pedido> buscarTodos() {
        return almacenamiento.values().stream()
                .sorted(Comparator.comparing(Pedido::getId))
                .toList();
    }

    @Override
    public List<Pedido> buscarPorEstado(EstadoPedido estado) {
        return almacenamiento.values().stream()
                .filter(pedido -> pedido.getEstado() == estado)
                .sorted(Comparator.comparing(Pedido::getId))
                .toList();
    }

    @Override
    public void limpiar() {
        almacenamiento.clear();
        secuenciaId.set(0);
    }
}
