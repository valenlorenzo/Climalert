package ar.edu.utn.climalert.notificaciones;

import ar.edu.utn.climalert.dominio.Alerta;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("!produccion")
public class NotificadorSimulado implements Notificador {

    private static final Logger logger = LoggerFactory.getLogger(NotificadorSimulado.class);

    private final List<String> destinatarios;

    public NotificadorSimulado(@Value("${climalert.destinatarios}") List<String> destinatarios) {
        this.destinatarios = destinatarios;
    }

    @Override
    public void notificar(Alerta alerta) {
        logger.warn("Se enviaria un correo a {} con el siguiente detalle:\n{}",
                destinatarios, alerta.mensaje());
    }

}
