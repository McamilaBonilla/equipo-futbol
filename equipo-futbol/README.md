# Equipo Fútbol 5 — API REST

Sistema para registrar 3 entrenamientos semanales y calcular los 5 titulares según puntaje ponderado.

## Requisitos

- Java 21
- Maven (incluido `mvnw`)

## Ejecutar

```bash
cd equipo-futbol
.\mvnw.cmd spring-boot:run
```

La API queda en `http://localhost:8080`.

## Endpoints

### 1. Registrar entrenamiento

`POST /api/trainings`

```json
{
  "weekStart": "2026-06-02",
  "sessionNumber": 1,
  "results": [
    { "playerId": 1, "shotPower": 80, "speed": 70, "effectivePasses": 90 },
    { "playerId": 2, "shotPower": 75, "speed": 72, "effectivePasses": 85 },
    { "playerId": 3, "shotPower": 70, "speed": 68, "effectivePasses": 88 },
    { "playerId": 4, "shotPower": 65, "speed": 60, "effectivePasses": 80 },
    { "playerId": 5, "shotPower": 90, "speed": 85, "effectivePasses": 92 },
    { "playerId": 6, "shotPower": 60, "speed": 55, "effectivePasses": 70 },
    { "playerId": 7, "shotPower": 85, "speed": 80, "effectivePasses": 87 }
  ]
}
```

Repite con `sessionNumber` 2 y 3 para la misma `weekStart`.

### 2. Consultar titulares

`GET /api/lineup?weekStart=2026-06-02`

Respuesta exitosa (5 mejores):

```json
{
  "weekStart": "2026-06-02",
  "starters": [
    { "playerId": 5, "name": "Jugador 5", "finalScore": 89.5 }
  ]
}
```

Si faltan entrenamientos:

```json
{ "message": "no hay suficiente información" }
```

## Fórmula

- Por sesión: `0.20 × tiro + 0.30 × velocidad + 0.50 × pases`
- Semanal: promedio de las 3 sesiones
- Titulares: top 5 (configurable en `AppConstants`)

## Tests

```bash
.\mvnw.cmd test
```

## Base de datos

H2 en memoria. Consola: `http://localhost:8080/h2-console`  
JDBC URL: `jdbc:h2:mem:equipodb` — usuario `sa`, sin contraseña.
