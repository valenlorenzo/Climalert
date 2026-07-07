package ar.edu.utn.climalert.meteorologia;

import ar.edu.utn.climalert.dominio.Clima;
import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.time.LocalDateTime;

@Service
public class ServicioMeteorologicoWeatherApi implements ServicioMeteorologico {

    private final RestClient cliente;
    private final String url;
    private final String clave;
    private final String ubicacion;

    public ServicioMeteorologicoWeatherApi(@Value("${weatherapi.url}") String url,
                                           @Value("${weatherapi.key}") String clave,
                                           @Value("${climalert.ubicacion}") String ubicacion) {
        this.url = url;
        this.clave = clave;
        this.ubicacion = ubicacion;
        this.cliente = RestClient.create();
    }

    @Override
    public Clima obtenerClimaActual() {
        try {
            JsonNode respuesta = cliente.get()
                    .uri(url + "/current.json?key={clave}&q={ubicacion}&aqi=no", clave, ubicacion)
                    .retrieve()
                    .body(JsonNode.class);

            return convertir(respuesta);
        } catch (Exception e) {
            throw new ClimaNoDisponibleException("No se pudo obtener el clima desde WeatherAPI", e);
        }
    }

    private Clima convertir(JsonNode respuesta) {
        JsonNode ubicacionActual = respuesta.get("location");
        JsonNode actual = respuesta.get("current");

        return new Clima(
                ubicacionActual.get("name").asText(),
                actual.get("temp_c").asDouble(),
                actual.get("humidity").asDouble(),
                actual.get("condition").get("text").asText(),
                actual.get("wind_kph").asDouble(),
                actual.get("feelslike_c").asDouble(),
                LocalDateTime.now()
        );
    }

}
