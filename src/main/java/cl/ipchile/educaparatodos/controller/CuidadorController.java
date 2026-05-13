package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.entity.Cuidador;
import cl.ipchile.educaparatodos.repository.CuidadorRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

@Controller
@RequestMapping("/cuidadores")
public class CuidadorController {

    @Autowired private CuidadorRepository cuidadorRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("cuidadores", cuidadorRepo.findAll());
        model.addAttribute("disponibles", cuidadorRepo.buscarDisponibles().size());
        return "cuidadores/lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("cuidador", new Cuidador());
        model.addAttribute("esNuevo", true);
        return "cuidadores/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@ModelAttribute Cuidador cuidador, RedirectAttributes attrs) {
        cuidadorRepo.save(cuidador);
        attrs.addFlashAttribute("mensaje", "Cuidador registrado correctamente.");
        return "redirect:/cuidadores";
    }

    @GetMapping("/editar/{id}")
    public String formularioEditar(@PathVariable Long id, Model model) {
        Cuidador cuidador = cuidadorRepo.findById(id)
            .orElseThrow(() -> new RuntimeException("Cuidador no encontrado: " + id));
        model.addAttribute("cuidador", cuidador);
        model.addAttribute("esNuevo", false);
        return "cuidadores/formulario";
    }

    @PostMapping("/actualizar")
    public String actualizar(@ModelAttribute Cuidador cuidador, RedirectAttributes attrs) {
        cuidadorRepo.save(cuidador);
        attrs.addFlashAttribute("mensaje", "Cuidador actualizado correctamente.");
        return "redirect:/cuidadores";
    }

    @PostMapping("/eliminar/{id}")
    public String eliminar(@PathVariable Long id, RedirectAttributes attrs) {
        cuidadorRepo.deleteById(id);
        attrs.addFlashAttribute("mensaje", "Cuidador eliminado.");
        return "redirect:/cuidadores";
    }
}
