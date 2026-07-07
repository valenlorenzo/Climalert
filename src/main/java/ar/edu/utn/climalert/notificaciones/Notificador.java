package ar.edu.utn.climalert.notificaciones;

import ar.edu.utn.climalert.dominio.Alerta;

public interface Notificador {

    void notificar(Alerta alerta);

}
