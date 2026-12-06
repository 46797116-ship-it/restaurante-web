package pe.edu.continental.restaurante.controlador;

import jakarta.validation.Valid;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.continental.restaurante.modelo.Pedido;
import pe.edu.continental.restaurante.modelo.PedidoForm;
import pe.edu.continental.restaurante.servicio.PedidoService;

@Controller
public class PedidoController {

    private final PedidoService pedidoService;

    public PedidoController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping({"/", "/pedidos"})
    public String mostrarRegistroPedidos(Model model) {
        if (!model.containsAttribute("pedidoForm")) {
            model.addAttribute("pedidoForm", new PedidoForm());
        }
        cargarDatosVistaPedidos(model);
        return "pedidos";
    }

    @PostMapping("/pedidos")
    public String registrarPedido(@Valid @ModelAttribute("pedidoForm") PedidoForm pedidoForm,
                                  BindingResult bindingResult,
                                  Model model,
                                  RedirectAttributes redirectAttributes) {
        if (bindingResult.hasErrors()) {
            cargarDatosVistaPedidos(model);
            return "pedidos";
        }

        Pedido registrado = pedidoService.registrarPedido(
                pedidoForm.getNumeroMesa(),
                pedidoForm.getPlato(),
                pedidoForm.getCantidad(),
                pedidoForm.getPrecioUnitario()
        );

        redirectAttributes.addFlashAttribute(
                "mensajeExito",
                String.format("Pedido #%d registrado para la Mesa %d (%d x %s - Total S/ %s).",
                        registrado.getId(),
                        registrado.getNumeroMesa(),
                        registrado.getCantidad(),
                        registrado.getPlato(),
                        registrado.getImporteTotal())
        );
        return "redirect:/pedidos";
    }

    private void cargarDatosVistaPedidos(Model model) {
        model.addAttribute("cartaSugerida", pedidoService.obtenerCartaSugerida());
        model.addAttribute("pedidos", pedidoService.listarTodos());
        model.addAttribute("cantidadPendientes", pedidoService.listarPendientesCocina().size());
        model.addAttribute("importeTotalGeneral", pedidoService.calcularImporteTotalGeneral());
    }
}
