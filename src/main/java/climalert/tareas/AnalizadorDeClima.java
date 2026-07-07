package climalert.tareas;

import climalert.alertas.CriterioDeAlerta;
import climalert.dominio.Alerta;
import climalert.dominio.Clima;
import climalert.notificaciones.Notificador;
import climalert.repositorios.RepositorioDeClimas;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;
import java.util.Optional;

@Component
public class AnalizadorDeClima {

    private static final Logger logger = LoggerFactory.getLogger(AnalizadorDeClima.class);

    private final RepositorioDeClimas repositorioDeClimas;
    private final CriterioDeAlerta criterioDeAlerta;
    private final Notificador notificador;

    public AnalizadorDeClima(RepositorioDeClimas repositorioDeClimas,
                             CriterioDeAlerta criterioDeAlerta,
                             Notificador notificador) {
        this.repositorioDeClimas = repositorioDeClimas;
        this.criterioDeAlerta = criterioDeAlerta;
        this.notificador = notificador;
    }

    @Scheduled(fixedRateString = "${climalert.frecuencia-analisis}")
    public void analizar() {
        Optional<Clima> ultimo = repositorioDeClimas.ultimoRegistrado();

        if (ultimo.isEmpty()) {
            return;
        }

        Clima clima = ultimo.get();
        if (criterioDeAlerta.esPeligroso(clima)) {
            Alerta alerta = new Alerta(clima, LocalDateTime.now());
            notificador.notificar(alerta);
            logger.warn("Se genero una alerta para {}", clima.getUbicacion());
        }
    }

}
