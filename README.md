# Climalert

Servicio de monitoreo climatico y envio automatico de alertas.

Cada 5 minutos se consulta el clima actual a WeatherAPI y se guarda para tener un
registro historico. Cada 1 minuto se analiza el ultimo clima registrado y, si la
temperatura supera los 35 grados y la humedad supera el 60%, se genera una alerta y
se avisa por correo a los destinatarios configurados.

## Como correrlo

1. Cargar la API key de WeatherAPI y los datos de correo en
   `src/main/resources/application.properties`.
2. Levantar la aplicacion desde IntelliJ (clase `ClimalertApplication`) o con Maven:

```
mvn spring-boot:run
```

Por defecto el envio de correos se simula por consola. Para enviar correos reales por
SMTP se activa el perfil `produccion`:

```
mvn spring-boot:run -Dspring-boot.run.profiles=produccion
```

## Herramientas

- Java 21
- Spring Boot 3.3
- Maven
