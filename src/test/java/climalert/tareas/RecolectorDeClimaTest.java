package climalert.tareas;

import climalert.dominio.Clima;
import climalert.meteorologia.ClimaNoDisponibleException;
import climalert.meteorologia.ServicioMeteorologico;
import climalert.repositorios.RepositorioDeClimas;
import org.junit.jupiter.api.Test;

import java.time.LocalDateTime;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class RecolectorDeClimaTest {

    @Test
    void elClimaObtenidoSeGuardaEnElRepositorio() {
        Clima clima = new Clima("Buenos Aires", 30, 55, "Despejado", 10, 30, LocalDateTime.now());
        ServicioMeteorologico servicio = () -> clima;
        RepositorioDeClimas repositorio = new RepositorioDeClimas();

        RecolectorDeClima recolector = new RecolectorDeClima(servicio, repositorio);
        recolector.recolectar();

        assertEquals(1, repositorio.todos().size());
        assertEquals(clima, repositorio.ultimoRegistrado().orElseThrow());
    }

    @Test
    void siElProveedorFallaNoSeGuardaNadaYNoSePropagaElError() {
        ServicioMeteorologico servicio = () -> {
            throw new ClimaNoDisponibleException("proveedor caido", null);
        };
        RepositorioDeClimas repositorio = new RepositorioDeClimas();

        RecolectorDeClima recolector = new RecolectorDeClima(servicio, repositorio);
        recolector.recolectar();

        assertTrue(repositorio.todos().isEmpty());
    }

}
