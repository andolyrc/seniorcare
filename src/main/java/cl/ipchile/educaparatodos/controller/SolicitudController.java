package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.entity.AdultoMayor;
import cl.ipchile.educaparatodos.entity.SolicitudServicio;
import cl.ipchile.educaparatodos.repository.AdultoMayorRepository;
import cl.ipchile.educaparatodos.repository.CuidadorRepository;
import cl.ipchile.educaparatodos.repository.SolicitudServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/solicitudes")
public class SolicitudController {

    @Autowired private SolicitudServicioRepository solicitudRepo;
    @Autowired private AdultoMayorRepository adultoRepo;
    @Autowired private CuidadorRepository cuidadorRepo;

    @GetMapping
    public String listar(@RequestParam(required = false) String estado, Model model) {
        if (estado != null && !estado.isBlank()) {
            model.addAttribute("solicitudes", solicitudRepo.buscarPorEstado(estado));
            model.addAttribute("estadoFiltro", estado);
        } else {
            model.addAttribute("solicitudes", solicitudRepo.findAll());
        }
        model.addAttribute("pendientes", solicitudRepo.buscarPorEstado("PENDIENTE").size());
        return "solicitudes/lista";
    }

    @GetMapping("/nueva")
    public String formularioNuevo(Model model) {
        model.addAttribute("solicitud", new SolicitudServicio());
        model.addAttribute("adultos", adultoRepo.findAll());
        model.addAttribute("cuidadores", cuidadorRepo.buscarDisponibles());
        return "solicitudes/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam Long adultoMayorId,
                          @RequestParam String tipoServicio,
                          @RequestParam String descripcion,
                          RedirectAttributes attrs) {
        AdultoMayor adulto = adultoRepo.findById(adultoMayorId)
            .orElseThrow(() -> new RuntimeException("Adulto no encontrado"));
        SolicitudServicio s = new SolicitudServicio(adulto, tipoServicio, descripcion, "PENDIENTE", LocalDate.now());
        solicitudRepo.save(s);
        attrs.addFlashAttribute("mensaje", "Solicitud registrada. Un cuidador sera asignado pronto.");
        return "redirect:/solicitudes";
    }

    @PostMapping("/cambiar-estado/{id}")
    @Transactional
    public String cambiarEstado(@PathVariable Long id,
                                @RequestParam String estado,
                                RedirectAttributes attrs) {
        solicitudRepo.actualizarEstado(id, estado);
        attrs.addFlashAttribute("mensaje", "Estado actualizado a: " + estado);
        return "redirect:/solicitudes";
    }

    @PostMapping("/asignar-cuidador/{id}")
    public String asignarCuidador(@PathVariable Long id,
                                  @RequestParam Long cuidadorId,
                                  RedirectAttributes attrs) {
        SolicitudServicio s = solicitudRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Solicitud no encontrada"));
        cuidadorRepo.findById(cuidadorId).ifPresent(s::setCuidador);
        s.setEstado("EN_PROCESO");
        solicitudRepo.save(s);
        attrs.addFlashAttribute("mensaje", "Cuidador asignado correctamente.");
        return "redirect:/solicitudes";
    }
}
