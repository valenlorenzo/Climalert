package climalert.alertas;

import climalert.dominio.Clima;
import org.springframework.stereotype.Component;

@Component
public class CriterioTemperaturaYHumedad implements CriterioDeAlerta {

    private static final double TEMPERATURA_MAXIMA = 35;
    private static final double HUMEDAD_MAXIMA = 60;

    @Override
    public boolean esPeligroso(Clima clima) {
        return clima.getTemperatura() > TEMPERATURA_MAXIMA && clima.getHumedad() > HUMEDAD_MAXIMA;
    }

}
