package pe.edu.continental.restaurante.controlador;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;
import pe.edu.continental.restaurante.modelo.Pedido;
import pe.edu.continental.restaurante.servicio.PedidoService;

import java.util.NoSuchElementException;

@Controller
@RequestMapping("/cocina")
public class CocinaController {

    private final PedidoService pedidoService;

    public CocinaController(PedidoService pedidoService) {
        this.pedidoService = pedidoService;
    }

    @GetMapping
    public String mostrarPanelCocina(Model model) {
        model.addAttribute("pendientes", pedidoService.listarPendientesCocina());
        model.addAttribute("listos", pedidoService.listarListosCocina());
        return "cocina";
    }

    @PostMapping("/{id}/listo")
    public String marcarPlatoComoListo(@PathVariable("id") Long id,
                                       RedirectAttributes redirectAttributes) {
        try {
            Pedido actualizado = pedidoService.marcarComoListo(id);
            redirectAttributes.addFlashAttribute(
                    "mensajeExito",
                    String.format("El pedido #%d (%s - Mesa %d) fue marcado como LISTO.",
                            actualizado.getId(), actualizado.getPlato(), actualizado.getNumeroMesa())
            );
        } catch (NoSuchElementException | IllegalArgumentException ex) {
            redirectAttributes.addFlashAttribute("mensajeError", ex.getMessage());
        }
        return "redirect:/cocina";
    }
}
