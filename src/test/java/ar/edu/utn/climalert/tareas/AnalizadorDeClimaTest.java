package ar.edu.utn.climalert.tareas;

import ar.edu.utn.climalert.alertas.CriterioTemperaturaYHumedad;
import ar.edu.utn.climalert.dominio.Alerta;
import ar.edu.utn.climalert.dominio.Clima;
import ar.edu.utn.climalert.notificaciones.Notificador;
import ar.edu.utn.climalert.repositorios.RepositorioDeClimas;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AnalizadorDeClimaTest {

    private static class NotificadorDePrueba implements Notificador {
        private int avisos = 0;

        @Override
        public void notificar(Alerta alerta) {
            avisos++;
        }
    }

    private Clima climaCon(double temperatura, double humedad) {
        return new Clima("Buenos Aires", temperatura, humedad, "Despejado", 10, temperatura, LocalDateTime.now());
    }

    @Test
    void cuandoElClimaEsPeligrosoSeAvisa() {
        RepositorioDeClimas repositorio = new RepositorioDeClimas();
        repositorio.guardar(climaCon(38, 70));
        NotificadorDePrueba notificador = new NotificadorDePrueba();

        AnalizadorDeClima analizador = new AnalizadorDeClima(repositorio, new CriterioTemperaturaYHumedad(), notificador);
        analizador.analizar();

        assertEquals(1, notificador.avisos);
    }

    @Test
    void cuandoElClimaNoEsPeligrosoNoSeAvisa() {
        RepositorioDeClimas repositorio = new RepositorioDeClimas();
        repositorio.guardar(climaCon(20, 50));
        NotificadorDePrueba notificador = new NotificadorDePrueba();

        AnalizadorDeClima analizador = new AnalizadorDeClima(repositorio, new CriterioTemperaturaYHumedad(), notificador);
        analizador.analizar();

        assertEquals(0, notificador.avisos);
    }

    @Test
    void sinRegistrosDeClimaNoSeAvisa() {
        RepositorioDeClimas repositorio = new RepositorioDeClimas();
        NotificadorDePrueba notificador = new NotificadorDePrueba();

        AnalizadorDeClima analizador = new AnalizadorDeClima(repositorio, new CriterioTemperaturaYHumedad(), notificador);
        analizador.analizar();

        assertEquals(0, notificador.avisos);
    }

}
