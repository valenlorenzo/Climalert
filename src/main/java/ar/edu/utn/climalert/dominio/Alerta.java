package ar.edu.utn.climalert.dominio;

import java.time.LocalDateTime;

public class Alerta {

    private final Clima clima;
    private final LocalDateTime momento;

    public Alerta(Clima clima, LocalDateTime momento) {
        this.clima = clima;
        this.momento = momento;
    }

    public Clima getClima() {
        return clima;
    }

    public LocalDateTime getMomento() {
        return momento;
    }

    public String mensaje() {
        return "Se detectaron condiciones climaticas peligrosas.\n\n" + clima.detalle();
    }

}
