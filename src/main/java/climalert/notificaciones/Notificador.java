package climalert.notificaciones;

import climalert.dominio.Alerta;

public interface Notificador {

    void notificar(Alerta alerta);

}
