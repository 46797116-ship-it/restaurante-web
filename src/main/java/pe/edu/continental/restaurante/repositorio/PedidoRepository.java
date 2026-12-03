package pe.edu.continental.restaurante.repositorio;

import pe.edu.continental.restaurante.modelo.EstadoPedido;
import pe.edu.continental.restaurante.modelo.Pedido;

import java.util.List;
import java.util.Optional;

public interface PedidoRepository {

    Pedido guardar(Pedido pedido);

    Optional<Pedido> buscarPorId(Long id);

    List<Pedido> buscarTodos();

    List<Pedido> buscarPorEstado(EstadoPedido estado);

    void limpiar();
}
