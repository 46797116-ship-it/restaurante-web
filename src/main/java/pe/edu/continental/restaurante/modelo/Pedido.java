package pe.edu.continental.restaurante.modelo;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDateTime;

public class Pedido {

    private Long id;
    private final int numeroMesa;
    private final String plato;
    private final int cantidad;
    private final BigDecimal precioUnitario;
    private final BigDecimal importeTotal;
    private EstadoPedido estado;
    private final LocalDateTime fechaRegistro;

    public Pedido(Long id, int numeroMesa, String plato, int cantidad, BigDecimal precioUnitario) {
        this(id, numeroMesa, plato, cantidad, precioUnitario, EstadoPedido.PENDIENTE, LocalDateTime.now());
    }

    public Pedido(Long id, int numeroMesa, String plato, int cantidad, BigDecimal precioUnitario,
                  EstadoPedido estado, LocalDateTime fechaRegistro) {
        this.id = id;
        this.numeroMesa = numeroMesa;
        this.plato = plato;
        this.cantidad = cantidad;
        this.precioUnitario = precioUnitario.setScale(2, RoundingMode.HALF_UP);
        this.importeTotal = this.precioUnitario
                .multiply(BigDecimal.valueOf(cantidad))
                .setScale(2, RoundingMode.HALF_UP);
        this.estado = estado;
        this.fechaRegistro = fechaRegistro;
    }

    public void marcarComoListo() {
        this.estado = EstadoPedido.LISTO;
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public int getNumeroMesa() {
        return numeroMesa;
    }

    public String getPlato() {
        return plato;
    }

    public int getCantidad() {
        return cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public BigDecimal getImporteTotal() {
        return importeTotal;
    }

    public EstadoPedido getEstado() {
        return estado;
    }

    public LocalDateTime getFechaRegistro() {
        return fechaRegistro;
    }
}
