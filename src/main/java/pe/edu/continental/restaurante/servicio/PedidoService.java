package pe.edu.continental.restaurante.servicio;

import org.springframework.stereotype.Service;
import pe.edu.continental.restaurante.modelo.EstadoPedido;
import pe.edu.continental.restaurante.modelo.Pedido;
import pe.edu.continental.restaurante.modelo.PlatoCarta;
import pe.edu.continental.restaurante.repositorio.PedidoRepository;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.List;
import java.util.NoSuchElementException;

@Service
public class PedidoService {

    private static final List<PlatoCarta> CARTA_SUGERIDA = List.of(
            new PlatoCarta("Lomo Saltado", new BigDecimal("32.00")),
            new PlatoCarta("Ceviche Clásico", new BigDecimal("35.00")),
            new PlatoCarta("Ají de Gallina", new BigDecimal("26.00")),
            new PlatoCarta("Arroz con Mariscos", new BigDecimal("34.00")),
            new PlatoCarta("Tallarines Verdes con Bistec", new BigDecimal("28.00")),
            new PlatoCarta("Pachamanca a la Olla", new BigDecimal("38.00")),
            new PlatoCarta("Chicha Morada (Jarra 1L)", new BigDecimal("15.00"))
    );

    private final PedidoRepository pedidoRepository;

    public PedidoService(PedidoRepository pedidoRepository) {
        this.pedidoRepository = pedidoRepository;
    }

    public Pedido registrarPedido(Integer numeroMesa, String plato, Integer cantidad, BigDecimal precioUnitario) {
        validarDatosPedido(numeroMesa, plato, cantidad, precioUnitario);

        Pedido nuevoPedido = new Pedido(
                null,
                numeroMesa,
                plato.trim(),
                cantidad,
                precioUnitario
        );
        return pedidoRepository.guardar(nuevoPedido);
    }

    public List<Pedido> listarTodos() {
        return pedidoRepository.buscarTodos();
    }

    public List<Pedido> listarPendientesCocina() {
        return pedidoRepository.buscarPorEstado(EstadoPedido.PENDIENTE);
    }

    public List<Pedido> listarListosCocina() {
        return pedidoRepository.buscarPorEstado(EstadoPedido.LISTO);
    }

    public Pedido marcarComoListo(Long pedidoId) {
        if (pedidoId == null) {
            throw new IllegalArgumentException("El identificador del pedido es obligatorio.");
        }
        Pedido pedido = pedidoRepository.buscarPorId(pedidoId)
                .orElseThrow(() -> new NoSuchElementException("No existe un pedido con el ID: " + pedidoId));

        pedido.marcarComoListo();
        return pedidoRepository.guardar(pedido);
    }

    public BigDecimal calcularImporteTotalGeneral() {
        return pedidoRepository.buscarTodos().stream()
                .map(Pedido::getImporteTotal)
                .reduce(BigDecimal.ZERO, BigDecimal::add)
                .setScale(2, RoundingMode.HALF_UP);
    }

    public List<PlatoCarta> obtenerCartaSugerida() {
        return CARTA_SUGERIDA;
    }

    private void validarDatosPedido(Integer numeroMesa, String plato, Integer cantidad, BigDecimal precioUnitario) {
        if (numeroMesa == null || numeroMesa < 1 || numeroMesa > 50) {
            throw new IllegalArgumentException("El número de mesa debe estar entre 1 y 50.");
        }
        if (plato == null || plato.isBlank()) {
            throw new IllegalArgumentException("El nombre del plato es obligatorio.");
        }
        if (cantidad == null || cantidad < 1 || cantidad > 50) {
            throw new IllegalArgumentException("La cantidad de platos debe estar entre 1 y 50.");
        }
        if (precioUnitario == null || precioUnitario.compareTo(new BigDecimal("0.50")) < 0) {
            throw new IllegalArgumentException("El precio unitario debe ser mayor o igual a S/ 0.50.");
        }
    }
}
