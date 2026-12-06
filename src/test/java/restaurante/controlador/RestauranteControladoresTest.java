package restaurante.controlador;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.test.web.servlet.MockMvc;
import restaurante.app.RestauranteWebApplication;
import restaurante.modelo.EstadoPedido;
import restaurante.repositorio.PedidoRepository;

import static org.hamcrest.Matchers.containsString;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.post;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.content;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.model;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.redirectedUrl;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.status;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.view;

@SpringBootTest(classes = RestauranteWebApplication.class)
@AutoConfigureMockMvc
class RestauranteControladoresTest {

    @Autowired
    private MockMvc mockMvc;

    @Autowired
    private PedidoRepository pedidoRepository;

    @BeforeEach
    void limpiarDatos() {
        pedidoRepository.limpiar();
    }

    @Test
    @DisplayName("Carga correctamente la vista principal de registro de pedidos")
    void debeMostrarVistaDePedidos() throws Exception {
        mockMvc.perform(get("/pedidos"))
                .andExpect(status().isOk())
                .andExpect(view().name("pedidos"))
                .andExpect(content().string(containsString("Restaurante Sabor Continental")));
    }

    @Test
    @DisplayName("Completa el flujo web: registra pedido, lo muestra pendiente en cocina y lo marca LISTO")
    void debeEjecutarFlujoCompletoDePedidoYCocina() throws Exception {
        mockMvc.perform(post("/pedidos")
                        .param("numeroMesa", "3")
                        .param("plato", "Ceviche Clásico")
                        .param("cantidad", "2")
                        .param("precioUnitario", "35.00"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/pedidos"));

        assertEquals(1, pedidoRepository.buscarPorEstado(EstadoPedido.PENDIENTE).size());

        mockMvc.perform(get("/cocina"))
                .andExpect(status().isOk())
                .andExpect(view().name("cocina"))
                .andExpect(content().string(containsString("Ceviche Clásico")));

        mockMvc.perform(post("/cocina/1/listo"))
                .andExpect(status().is3xxRedirection())
                .andExpect(redirectedUrl("/cocina"));

        assertEquals(0, pedidoRepository.buscarPorEstado(EstadoPedido.PENDIENTE).size());
        assertEquals(1, pedidoRepository.buscarPorEstado(EstadoPedido.LISTO).size());
    }

    @Test
    @DisplayName("Mantiene la vista de formulario y reporta errores cuando los campos son inválidos")
    void debeValidarFormularioConDatosInvalidos() throws Exception {
        mockMvc.perform(post("/pedidos")
                        .param("numeroMesa", "0")
                        .param("plato", "")
                        .param("cantidad", "0")
                        .param("precioUnitario", "0.10"))
                .andExpect(status().isOk())
                .andExpect(view().name("pedidos"))
                .andExpect(model().attributeHasFieldErrors("pedidoForm",
                        "numeroMesa", "plato", "cantidad", "precioUnitario"));
    }
}
