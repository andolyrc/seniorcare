package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.entity.Alerta;
import cl.ipchile.educaparatodos.entity.AdultoMayor;
import cl.ipchile.educaparatodos.entity.RegistroSalud;
import cl.ipchile.educaparatodos.repository.AdultoMayorRepository;
import cl.ipchile.educaparatodos.repository.AlertaRepository;
import cl.ipchile.educaparatodos.repository.RegistroSaludRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import java.time.LocalDate;

@Controller
@RequestMapping("/salud")
public class SaludController {

    @Autowired private RegistroSaludRepository saludRepo;
    @Autowired private AdultoMayorRepository adultoRepo;
    @Autowired private AlertaRepository alertaRepo;

    @GetMapping
    public String listar(Model model) {
        model.addAttribute("registros", saludRepo.buscarTodosOrdenados());
        return "salud/lista";
    }

    @GetMapping("/nuevo")
    public String formularioNuevo(Model model) {
        model.addAttribute("registro", new RegistroSalud());
        model.addAttribute("adultos", adultoRepo.findAll());
        return "salud/formulario";
    }

    @PostMapping("/guardar")
    public String guardar(@RequestParam Long adultoMayorId,
                          @RequestParam String presionArterial,
                          @RequestParam int frecuenciaCardiaca,
                          @RequestParam double peso,
                          @RequestParam double temperatura,
                          @RequestParam(required = false) String observaciones,
                          RedirectAttributes attrs) {

        AdultoMayor adulto = adultoRepo.findById(adultoMayorId)
            .orElseThrow(() -> new RuntimeException("Adulto no encontrado"));

        RegistroSalud r = new RegistroSalud(adulto, presionArterial, frecuenciaCardiaca,
            peso, temperatura, observaciones, LocalDate.now());
        saludRepo.save(r);

        generarAlertasSiNecesario(adulto, temperatura, frecuenciaCardiaca);

        attrs.addFlashAttribute("mensaje", "Registro de salud guardado correctamente.");
        return "redirect:/salud";
    }

    private void generarAlertasSiNecesario(AdultoMayor adulto, double temperatura, int frecuencia) {
        if (temperatura > 38.5) {
            alertaRepo.save(new Alerta(adulto, "SALUD",
                "Temperatura elevada detectada: " + temperatura + "°C en " + adulto.getNombre(),
                LocalDate.now()));
        }
        if (frecuencia > 100 || frecuencia < 50) {
            alertaRepo.save(new Alerta(adulto, "SALUD",
                "Frecuencia cardiaca anormal: " + frecuencia + " lpm en " + adulto.getNombre(),
                LocalDate.now()));
        }
    }
}
