package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.entity.AdultoMayor;
import cl.ipchile.educaparatodos.repository.AdultoMayorRepository;
import cl.ipchile.educaparatodos.repository.RegistroSaludRepository;
import cl.ipchile.educaparatodos.repository.SolicitudServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/adultos")
public class AdultoMayorController {

    @Autowired private AdultoMayorRepository adultoRepo;
    @Autowired private SolicitudServicioRepository solicitudRepo;
    @Autowired private RegistroSaludRepository saludRepo;

    @GetMapping
    public String listar(@RequestParam(required = false) String buscar, Model model) {
        if (buscar != null && !buscar.isBlank()) {
            model.addAttribute("adultos", adultoRepo.buscarPorNombre(buscar));
            model.addAttribute("buscar", buscar);
        } else {
            model.addAttribute("adultos", adultoRepo.buscarOrdenadosPorFecha());
        }
        return "adultos/lista";
    }

    @GetMapping("/{id}")
    public String perfil(@PathVariable Long id, Model model) {
        AdultoMayor adulto = adultoRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Adulto mayor no encontrado: " + id));
        model.addAttribute("adulto", adulto);
        model.addAttribute("solicitudes", solicitudRepo.buscarPorAdulto(id));
        model.addAttribute("registrosSalud", saludRepo.buscarPorAdulto(id));
        return "adultos/perfil";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("adulto", new AdultoMayor());
        model.addAttribute("esNuevo", true);
        return "adultos/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute AdultoMayor adulto, RedirectAttributes attrs) {
        if (adulto.getFechaRegistro() == null) {
            adulto.setFechaRegistro(LocalDate.now());
        }
        adultoRepo.save(adulto);
        attrs.addFlashAttribute("mensaje", "Adulto mayor registrado correctamente.");
        return "redirect:/adultos";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        AdultoMayor adulto = adultoRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Adulto mayor no encontrado: " + id));
        model.addAttribute("adulto", adulto);
        model.addAttribute("esNuevo", false);
        return "adultos/formulario";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute AdultoMayor adulto, RedirectAttributes attrs) {
        adultoRepo.save(adulto);
        attrs.addFlashAttribute("mensaje", "Datos actualizados correctamente.");
        return "redirect:/adultos/" + adulto.getId();
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes attrs) {
        adultoRepo.deleteById(id);
        attrs.addFlashAttribute("mensaje", "Registro eliminado.");
        return "redirect:/adultos";
    }
}
