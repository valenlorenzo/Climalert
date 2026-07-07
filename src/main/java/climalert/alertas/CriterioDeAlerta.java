package climalert.alertas;

import climalert.dominio.Clima;

public interface CriterioDeAlerta {

    boolean esPeligroso(Clima clima);

}
