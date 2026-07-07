package ar.edu.utn.climalert.dominio;

import java.time.LocalDateTime;

public class Clima {

    private final String ubicacion;
    private final double temperatura;
    private final double humedad;
    private final String estadoDelCielo;
    private final double viento;
    private final double sensacionTermica;
    private final LocalDateTime momento;

    public Clima(String ubicacion, double temperatura, double humedad, String estadoDelCielo,
                 double viento, double sensacionTermica, LocalDateTime momento) {
        this.ubicacion = ubicacion;
        this.temperatura = temperatura;
        this.humedad = humedad;
        this.estadoDelCielo = estadoDelCielo;
        this.viento = viento;
        this.sensacionTermica = sensacionTermica;
        this.momento = momento;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public double getTemperatura() {
        return temperatura;
    }

    public double getHumedad() {
        return humedad;
    }

    public String getEstadoDelCielo() {
        return estadoDelCielo;
    }

    public double getViento() {
        return viento;
    }

    public double getSensacionTermica() {
        return sensacionTermica;
    }

    public LocalDateTime getMomento() {
        return momento;
    }

    public String detalle() {
        return "Ubicacion: " + ubicacion + "\n"
                + "Fecha y hora: " + momento + "\n"
                + "Temperatura: " + temperatura + " C\n"
                + "Sensacion termica: " + sensacionTermica + " C\n"
                + "Humedad: " + humedad + " %\n"
                + "Viento: " + viento + " km/h\n"
                + "Estado del cielo: " + estadoDelCielo;
    }

}
