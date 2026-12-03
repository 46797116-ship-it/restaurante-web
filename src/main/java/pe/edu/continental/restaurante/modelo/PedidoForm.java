package pe.edu.continental.restaurante.modelo;

import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.Max;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public class PedidoForm {

    @NotNull(message = "Ingrese el número de mesa.")
    @Min(value = 1, message = "El número de mesa debe ser al menos 1.")
    @Max(value = 50, message = "El número de mesa no puede superar 50.")
    private Integer numeroMesa;

    @NotBlank(message = "Seleccione o ingrese el nombre del plato.")
    @Size(max = 80, message = "El nombre del plato no debe exceder 80 caracteres.")
    private String plato;

    @NotNull(message = "Ingrese la cantidad de platos.")
    @Min(value = 1, message = "La cantidad debe ser al menos 1.")
    @Max(value = 50, message = "La cantidad por ítem no puede superar 50.")
    private Integer cantidad = 1;

    @NotNull(message = "Ingrese el precio unitario del plato.")
    @DecimalMin(value = "0.50", message = "El precio unitario debe ser al menos S/ 0.50.")
    private BigDecimal precioUnitario;

    public Integer getNumeroMesa() {
        return numeroMesa;
    }

    public void setNumeroMesa(Integer numeroMesa) {
        this.numeroMesa = numeroMesa;
    }

    public String getPlato() {
        return plato;
    }

    public void setPlato(String plato) {
        this.plato = plato;
    }

    public Integer getCantidad() {
        return cantidad;
    }

    public void setCantidad(Integer cantidad) {
        this.cantidad = cantidad;
    }

    public BigDecimal getPrecioUnitario() {
        return precioUnitario;
    }

    public void setPrecioUnitario(BigDecimal precioUnitario) {
        this.precioUnitario = precioUnitario;
    }
}
