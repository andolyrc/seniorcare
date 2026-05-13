package cl.ipchile.educaparatodos.controller;

import cl.ipchile.educaparatodos.repository.AdultoMayorRepository;
import cl.ipchile.educaparatodos.repository.AlertaRepository;
import cl.ipchile.educaparatodos.repository.CuidadorRepository;
import cl.ipchile.educaparatodos.repository.SolicitudServicioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class InicioController {

    @Autowired private AdultoMayorRepository adultoRepo;
    @Autowired private CuidadorRepository cuidadorRepo;
    @Autowired private SolicitudServicioRepository solicitudRepo;
    @Autowired private AlertaRepository alertaRepo;

    @GetMapping("/")
    public String inicio(Model model) {
        model.addAttribute("totalAdultos", adultoRepo.count());
        model.addAttribute("totalCuidadores", cuidadorRepo.count());
        model.addAttribute("solicitudesPendientes", solicitudRepo.buscarPorEstado("PENDIENTE").size());
        model.addAttribute("alertasNoLeidas", alertaRepo.buscarNoLeidas().size());
        model.addAttribute("ultimasAlertas", alertaRepo.buscarNoLeidas().stream().limit(5).toList());
        model.addAttribute("ultimasSolicitudes", solicitudRepo.buscarPorEstado("PENDIENTE").stream().limit(4).toList());
        return "index";
    }
}
