package ar.edu.utn.climalert.alertas;

import ar.edu.utn.climalert.dominio.Clima;

public interface CriterioDeAlerta {

    boolean esPeligroso(Clima clima);

}
