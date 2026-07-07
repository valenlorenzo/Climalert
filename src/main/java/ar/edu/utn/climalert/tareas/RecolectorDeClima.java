package ar.edu.utn.climalert.tareas;

import ar.edu.utn.climalert.dominio.Clima;
import ar.edu.utn.climalert.meteorologia.ClimaNoDisponibleException;
import ar.edu.utn.climalert.meteorologia.ServicioMeteorologico;
import ar.edu.utn.climalert.repositorios.RepositorioDeClimas;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

@Component
public class RecolectorDeClima {

    private static final Logger logger = LoggerFactory.getLogger(RecolectorDeClima.class);

    private final ServicioMeteorologico servicioMeteorologico;
    private final RepositorioDeClimas repositorioDeClimas;

    public RecolectorDeClima(ServicioMeteorologico servicioMeteorologico,
                             RepositorioDeClimas repositorioDeClimas) {
        this.servicioMeteorologico = servicioMeteorologico;
        this.repositorioDeClimas = repositorioDeClimas;
    }

    @Scheduled(fixedRateString = "${climalert.frecuencia-recoleccion}")
    public void recolectar() {
        try {
            Clima clima = servicioMeteorologico.obtenerClimaActual();
            repositorioDeClimas.guardar(clima);
            logger.info("Se registro el clima de {}", clima.getUbicacion());
        } catch (ClimaNoDisponibleException e) {
            logger.error("No se pudo registrar el clima en este momento", e);
        }
    }

}
