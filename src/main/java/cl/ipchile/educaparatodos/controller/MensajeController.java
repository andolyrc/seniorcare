package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.entity.AdultoMayor;
import cl.ipchile.educaparatodos.entity.Cuidador;
import cl.ipchile.educaparatodos.entity.Mensaje;
import cl.ipchile.educaparatodos.repository.AdultoMayorRepository;
import cl.ipchile.educaparatodos.repository.CuidadorRepository;
import cl.ipchile.educaparatodos.repository.MensajeRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/mensajes")
public class MensajeController {

    @Autowired private MensajeRepository mensajeRepo;
    @Autowired private AdultoMayorRepository adultoRepo;
    @Autowired private CuidadorRepository cuidadorRepo;

    @GetMapping
    public String lista(Model model) {
        model.addAttribute("adultos", adultoRepo.findAll());
        model.addAttribute("cuidadores", cuidadorRepo.findAll());
        return "mensajes/lista";
    }

    @GetMapping("/conversacion")
    public String conversacion(@RequestParam Long adultoId,
                               @RequestParam Long cuidadorId,
                               Model model) {
        AdultoMayor adulto = adultoRepo.findById(adultoId)
            .orElseThrow(() -> new RuntimeException("Adulto no encontrado"));
        Cuidador cuidador = cuidadorRepo.findById(cuidadorId)
            .orElseThrow(() -> new RuntimeException("Cuidador no encontrado"));

        model.addAttribute("adulto", adulto);
        model.addAttribute("cuidador", cuidador);
        model.addAttribute("mensajes", mensajeRepo.buscarConversacion(adultoId, cuidadorId));
        model.addAttribute("adultos", adultoRepo.findAll());
        model.addAttribute("cuidadores", cuidadorRepo.findAll());
        return "mensajes/conversacion";
    }

    @PostMapping("/enviar")
    public String enviar(@RequestParam Long adultoMayorId,
                         @RequestParam Long cuidadorId,
                         @RequestParam String contenido,
                         @RequestParam String remitente,
                         RedirectAttributes attrs) {
        AdultoMayor adulto = adultoRepo.findById(adultoMayorId)
            .orElseThrow(() -> new RuntimeException("Adulto no encontrado"));
        Cuidador cuidador = cuidadorRepo.findById(cuidadorId)
            .orElseThrow(() -> new RuntimeException("Cuidador no encontrado"));

        mensajeRepo.save(new Mensaje(adulto, cuidador, contenido, remitente, LocalDate.now()));
        attrs.addFlashAttribute("mensaje", "Mensaje enviado.");
        return "redirect:/mensajes/conversacion?adultoId=" + adultoMayorId + "&cuidadorId=" + cuidadorId;
    }
}
