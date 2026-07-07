package ar.edu.utn.climalert.alertas;

import ar.edu.utn.climalert.dominio.Clima;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;

class CriterioTemperaturaYHumedadTest {

    private final CriterioTemperaturaYHumedad criterio = new CriterioTemperaturaYHumedad();

    private Clima climaCon(double temperatura, double humedad) {
        return new Clima("Buenos Aires", temperatura, humedad, "Despejado", 10, temperatura, LocalDateTime.now());
    }

    @Test
    void unClimaCalurosoYHumedoEsPeligroso() {
        assertTrue(criterio.esPeligroso(climaCon(38, 70)));
    }

    @Test
    void unClimaCalurosoPeroSecoNoEsPeligroso() {
        assertFalse(criterio.esPeligroso(climaCon(38, 40)));
    }

    @Test
    void unClimaHumedoPeroFrescoNoEsPeligroso() {
        assertFalse(criterio.esPeligroso(climaCon(25, 80)));
    }

    @Test
    void losValoresJustosEnElLimiteNoSonPeligrosos() {
        assertFalse(criterio.esPeligroso(climaCon(35, 60)));
    }

}
