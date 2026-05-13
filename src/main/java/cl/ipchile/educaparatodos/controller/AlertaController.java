package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.entity.Alerta;
import cl.ipchile.educaparatodos.entity.AdultoMayor;
import cl.ipchile.educaparatodos.repository.AdultoMayorRepository;
import cl.ipchile.educaparatodos.repository.AlertaRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/alertas")
public class AlertaController {

    @Autowired private AlertaRepository alertaRepo;
    @Autowired private AdultoMayorRepository adultoRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("alertas", alertaRepo.findAll());
        model.addAttribute("noLeidas", alertaRepo.buscarNoLeidas().size());
        model.addAttribute("adultos", adultoRepo.findAll());
        return "alertas/lista";
    }

    @PostMapping("/marcar-leida/{id}")
    @Transactional
    public String marcarLeida(@PathVariable Long id, RedirectAttributes attrs) {
        alertaRepo.marcarComoLeida(id);
        attrs.addFlashAttribute("mensaje", "Alerta marcada como leida.");
        return "redirect:/alertas";
    }

    @PostMapping("/marcar-todas-leidas")
    @Transactional
    public String marcarTodasLeidas(RedirectAttributes attrs) {
        int total = alertaRepo.marcarTodasComoLeidas();
        attrs.addFlashAttribute("mensaje", total + " alertas marcadas como leidas.");
        return "redirect:/alertas";
    }

    @PostMapping("/nueva")
    public String crearAlerta(@RequestParam Long adultoMayorId,
                               @RequestParam String tipo,
                               @RequestParam String mensaje,
                               RedirectAttributes attrs) {
        AdultoMayor adulto = adultoRepo.findById(adultoMayorId)
            .orElseThrow(() -> new RuntimeException("Adulto no encontrado"));
        alertaRepo.save(new Alerta(adulto, tipo, mensaje, LocalDate.now()));
        attrs.addFlashAttribute("mensaje", "Alerta creada correctamente.");
        return "redirect:/alertas";
    }
}
