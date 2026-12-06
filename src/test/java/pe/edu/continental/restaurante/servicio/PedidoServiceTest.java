package pe.edu.continental.restaurante.servicio;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import pe.edu.continental.restaurante.modelo.EstadoPedido;
import pe.edu.continental.restaurante.modelo.Pedido;
import pe.edu.continental.restaurante.repositorio.EnMemoriaPedidoRepository;
import pe.edu.continental.restaurante.repositorio.PedidoRepository;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertThrows;

class PedidoServiceTest {

    private PedidoService pedidoService;

    @BeforeEach
    void configurarEscenario() {
        PedidoRepository repositorio = new EnMemoriaPedidoRepository();
        pedidoService = new PedidoService(repositorio);
    }

    @Test
    @DisplayName("Registra un pedido válido con estado PENDIENTE y calcula el importe total")
    void debeRegistrarPedidoValidoYCalcularImporteTotal() {
        Pedido pedido = pedidoService.registrarPedido(4, "Lomo Saltado", 3, new BigDecimal("32.00"));

        assertNotNull(pedido.getId());
        assertEquals(4, pedido.getNumeroMesa());
        assertEquals("Lomo Saltado", pedido.getPlato());
        assertEquals(3, pedido.getCantidad());
        assertEquals(new BigDecimal("32.00"), pedido.getPrecioUnitario());
        assertEquals(new BigDecimal("96.00"), pedido.getImporteTotal());
        assertEquals(EstadoPedido.PENDIENTE, pedido.getEstado());
    }

    @Test
    @DisplayName("Rechaza el registro cuando el número de mesa está fuera de rango")
    void debeRechazarPedidoConMesaInvalida() {
        assertThrows(IllegalArgumentException.class, () ->
                pedidoService.registrarPedido(0, "Ceviche Clásico", 1, new BigDecimal("35.00"))
        );
        assertThrows(IllegalArgumentException.class, () ->
                pedidoService.registrarPedido(51, "Ceviche Clásico", 1, new BigDecimal("35.00"))
        );
    }

    @Test
    @DisplayName("Rechaza el registro cuando el nombre del plato está vacío")
    void debeRechazarPedidoConPlatoVacio() {
        assertThrows(IllegalArgumentException.class, () ->
                pedidoService.registrarPedido(2, "   ", 1, new BigDecimal("26.00"))
        );
    }

    @Test
    @DisplayName("Rechaza el registro cuando la cantidad o el precio unitario son inválidos")
    void debeRechazarPedidoConCantidadOPrecioInvalidos() {
        assertThrows(IllegalArgumentException.class, () ->
                pedidoService.registrarPedido(2, "Ají de Gallina", 0, new BigDecimal("26.00"))
        );
        assertThrows(IllegalArgumentException.class, () ->
                pedidoService.registrarPedido(2, "Ají de Gallina", 2, new BigDecimal("0.00"))
        );
    }

    @Test
    @DisplayName("Cocina consulta platos pendientes y marca un plato como LISTO")
    void debeConsultarPendientesYMarcarPlatoComoListo() {
        Pedido primero = pedidoService.registrarPedido(1, "Ceviche Clásico", 2, new BigDecimal("35.00"));
        Pedido segundo = pedidoService.registrarPedido(5, "Arroz con Mariscos", 1, new BigDecimal("34.00"));

        assertEquals(2, pedidoService.listarPendientesCocina().size());

        Pedido actualizado = pedidoService.marcarComoListo(primero.getId());
        assertEquals(EstadoPedido.LISTO, actualizado.getEstado());

        List<Pedido> pendientes = pedidoService.listarPendientesCocina();
        assertEquals(1, pendientes.size());
        assertEquals(segundo.getId(), pendientes.get(0).getId());

        List<Pedido> listos = pedidoService.listarListosCocina();
        assertEquals(1, listos.size());
        assertEquals(primero.getId(), listos.get(0).getId());
    }

    @Test
    @DisplayName("Cocina lanza excepción al intentar marcar como LISTO un pedido inexistente")
    void debeLanzarExcepcionAlMarcarPedidoInexistente() {
        assertThrows(NoSuchElementException.class, () -> pedidoService.marcarComoListo(999L));
    }

    @Test
    @DisplayName("Calcula la suma general de importes totales de todos los pedidos")
    void debeCalcularImporteTotalGeneral() {
        pedidoService.registrarPedido(2, "Lomo Saltado", 2, new BigDecimal("32.00"));
        pedidoService.registrarPedido(6, "Chicha Morada (Jarra 1L)", 1, new BigDecimal("15.00"));

        assertEquals(new BigDecimal("79.00"), pedidoService.calcularImporteTotalGeneral());
    }
}
