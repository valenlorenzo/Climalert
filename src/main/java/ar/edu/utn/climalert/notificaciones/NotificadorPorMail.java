package ar.edu.utn.climalert.notificaciones;

import ar.edu.utn.climalert.dominio.Alerta;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Profile;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
@Profile("produccion")
public class NotificadorPorMail implements Notificador {

    private final JavaMailSender emisor;
    private final List<String> destinatarios;
    private final String remitente;

    public NotificadorPorMail(JavaMailSender emisor,
                              @Value("${climalert.destinatarios}") List<String> destinatarios,
                              @Value("${spring.mail.username}") String remitente) {
        this.emisor = emisor;
        this.destinatarios = destinatarios;
        this.remitente = remitente;
    }

    @Override
    public void notificar(Alerta alerta) {
        SimpleMailMessage correo = new SimpleMailMessage();
        correo.setFrom(remitente);
        correo.setTo(destinatarios.toArray(new String[0]));
        correo.setSubject("Alerta climatica");
        correo.setText(alerta.mensaje());

        emisor.send(correo);
    }

}
