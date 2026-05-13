package cl.ipchile.educaparatodos.config;

import cl.ipchile.educaparatodos.entity.*;
import cl.ipchile.educaparatodos.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;

@Component
public class InicializadorDatos implements CommandLineRunner {

    @Autowired private AdultoMayorRepository adultoRepo;
    @Autowired private CuidadorRepository cuidadorRepo;
    @Autowired private SolicitudServicioRepository solicitudRepo;
    @Autowired private RegistroSaludRepository saludRepo;
    @Autowired private AlertaRepository alertaRepo;

    @Override
    @Transactional
    public void run(String... args) {
        if (adultoRepo.count() == 0) {
            cargarCuidadores();
            cargarAdultos();
            cargarSolicitudes();
            cargarRegistrosSalud();
            cargarAlertas();
        }
    }

    private void cargarCuidadores() {
        cuidadorRepo.save(new Cuidador("Ana Morales", "Enfermeria", "+56 9 1111 2222", "ana.morales@seniorcare.cl", true));
        cuidadorRepo.save(new Cuidador("Carlos Perez", "Cuidado General", "+56 9 3333 4444", "carlos.perez@seniorcare.cl", true));
        cuidadorRepo.save(new Cuidador("Maria Torres", "Fisioterapia", "+56 9 5555 6666", "maria.torres@seniorcare.cl", false));
        cuidadorRepo.save(new Cuidador("Luis Soto", "Asistencia Medica", "+56 9 7777 8888", "luis.soto@seniorcare.cl", true));
        cuidadorRepo.save(new Cuidador("Rosa Vega", "Acompanamiento", "+56 9 9999 0000", "rosa.vega@seniorcare.cl", true));
    }

    private void cargarAdultos() {
        adultoRepo.save(new AdultoMayor("Emilia Ramos", 78, "+56 9 2222 1111", "Av. Las Rosas 456, Santiago",
            "Pedro Ramos", "+56 9 8888 7777", LocalDate.of(2024, 1, 15)));
        adultoRepo.save(new AdultoMayor("Roberto Fuentes", 82, "+56 9 4444 3333", "Calle Los Pinos 89, Maipu",
            "Carmen Fuentes", "+56 9 6666 5555", LocalDate.of(2024, 2, 20)));
        adultoRepo.save(new AdultoMayor("Gloria Medina", 71, "+56 9 6666 7777", "Pasaje El Sol 12, La Florida",
            "Jorge Medina", "+56 9 4444 3333", LocalDate.of(2024, 3, 10)));
        adultoRepo.save(new AdultoMayor("Hector Navarro", 88, "+56 9 8888 9999", "San Martin 234, Providencia",
            "Isabel Navarro", "+56 9 2222 1111", LocalDate.of(2024, 4, 5)));
    }

    private void cargarSolicitudes() {
        AdultoMayor emilia = adultoRepo.findAll().get(0);
        AdultoMayor roberto = adultoRepo.findAll().get(1);
        AdultoMayor gloria = adultoRepo.findAll().get(2);

        solicitudRepo.save(new SolicitudServicio(emilia, "HOGAR",
            "Necesita ayuda con limpieza del hogar y preparacion de comidas diarias.", "PENDIENTE",
            LocalDate.of(2024, 5, 1)));
        solicitudRepo.save(new SolicitudServicio(roberto, "MEDICO",
            "Control de presion arterial y administracion de medicamentos.", "EN_PROCESO",
            LocalDate.of(2024, 4, 28)));
        solicitudRepo.save(new SolicitudServicio(gloria, "ALIMENTACION",
            "Preparacion de dieta especial para diabeticos, 3 veces al dia.", "PENDIENTE",
            LocalDate.of(2024, 5, 3)));
        solicitudRepo.save(new SolicitudServicio(emilia, "HOGAR",
            "Acompanamiento a cita medica en clinica.", "COMPLETADO",
            LocalDate.of(2024, 4, 15)));
    }

    private void cargarRegistrosSalud() {
        AdultoMayor emilia  = adultoRepo.findAll().get(0);
        AdultoMayor roberto = adultoRepo.findAll().get(1);
        AdultoMayor hector  = adultoRepo.findAll().get(3);

        saludRepo.save(new RegistroSalud(emilia, "130/85", 72, 65.5, 36.7,
            "Paciente estable, sin novedades.", LocalDate.of(2024, 5, 2)));
        saludRepo.save(new RegistroSalud(roberto, "150/95", 88, 80.0, 37.1,
            "Presion elevada, se indica reposo.", LocalDate.of(2024, 5, 3)));
        saludRepo.save(new RegistroSalud(hector, "120/80", 95, 73.2, 38.8,
            "Temperatura elevada, se genera alerta. Posible inicio de fiebre.", LocalDate.of(2024, 5, 4)));
    }

    private void cargarAlertas() {
        AdultoMayor hector  = adultoRepo.findAll().get(3);
        AdultoMayor roberto = adultoRepo.findAll().get(1);

        alertaRepo.save(new Alerta(hector, "SALUD",
            "Temperatura elevada detectada: 38.8C en Hector Navarro", LocalDate.of(2024, 5, 4)));
        alertaRepo.save(new Alerta(roberto, "SALUD",
            "Presion arterial alta: 150/95 mmHg. Requiere atencion.", LocalDate.of(2024, 5, 3)));
        alertaRepo.save(new Alerta(hector, "EMERGENCIA",
            "Paciente reporto dolor en el pecho. Contactar emergencias.", LocalDate.of(2024, 5, 4)));
    }
}
