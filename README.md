# ReservasServiciosE2E: automatización E2E de la Plataforma de Reservas de Servicios

Proyecto del curso **Calidad de Software (UdeA)**, Grupo 08, Fábrica-Escuela 2026-2. Automatiza una prueba de extremo a extremo (E2E) sobre el frontend desplegado de la **Plataforma de Reservas de Servicios** con **Java + Serenity BDD + Cucumber**, usando el patrón **Screenplay**.

Sitio bajo prueba: <https://frontend-service-platform.vercel.app/> (la URL está en `src/test/resources/serenity.conf`, en `pages.reservationsPlatformUrl`).

## El flujo que se prueba

Un solo escenario recorre toda la reserva, con dos actores que comparten el mismo navegador: **Paula** (proveedora) y **Camilo** (cliente).

| Quién | Qué hace | Historias de usuario |
|---|---|---|
| Paula | Se registra, inicia sesión y completa su perfil profesional | HU-01, HU-03, HU-02 |
| Paula | Crea la categoría y el servicio, define el horario y fija el aforo; cierra sesión | HU-07, HU-08, HU-12, HU-21 |
| Camilo | Se registra, inicia sesión, busca el servicio, revisa la disponibilidad y reserva | HU-01, HU-03, HU-09, HU-14, HU-15 |
| Camilo | Ve sus reservas (estado *Active*) y cierra sesión | HU-16 |
| Paula | Inicia sesión, ve la notificación de nueva reserva, abre su agenda y confirma la reserva; cierra sesión | HU-03, HU-15, HU-16, HU-18 |

## Requisitos

- **JDK 17** (Temurin). Con Java 21 no compila: la versión de Lombok del proyecto no lo soporta.
- **Google Chrome** instalado. Serenity descarga el driver solo.
- Internet. El backend está en Render (plan gratuito): si estuvo inactivo, la primera petición tarda de 30 a 90 s. **Despiértalo antes de ejecutar** abriendo la plataforma y entrando al catálogo.
- No hace falta instalar Gradle: el proyecto trae el *wrapper* (`gradlew`).

## Cómo ejecutarlo

En PowerShell, desde la carpeta del proyecto (en Mac o Linux, `./gradlew`):

```powershell
.\gradlew clean test
.\gradlew clean test --tests "*ServiceReservationRunner"
```

El **reporte** queda en `target/site/serenity/index.html`: cada paso, con una captura de pantalla por acción.

### Pausa para la demostración

En `src/test/resources/serenity.conf`:

```hocon
demo {
    pause.milliseconds = 2000
}
```

- **2000**: pausa de 2 s entre acciones, para ver el paso a paso. Es el valor para exponer.
- **0**: sin pausas. Es el valor para trabajar.

## Estructura (capas de Screenplay)

| Capa | Carpeta | En una frase |
|---|---|---|
| Features | `src/test/resources/features/` | El escenario en Gherkin (inglés), como historia de usuario. |
| Runners | `src/test/java/.../runners/` | Le dicen a Cucumber qué feature ejecutar. |
| StepDefinitions | `src/test/java/.../stepdefinitions/` | Traducen cada paso del Gherkin a una acción o pregunta del actor, sin lógica. |
| Tasks | `src/main/java/.../tasks/` | Lo que el actor hace en lenguaje de negocio ("registrarse como proveedor"). Solo llaman Interactions. |
| Interactions | `src/main/java/.../interactions/` | Cómo se hace en la pantalla: clics, escritura, esperas y pausas. |
| Questions | `src/main/java/.../questions/` | Lo que el actor lee de la pantalla para verificar el resultado. |
| UserInterfaces | `src/main/java/.../userinterfaces/` | Dónde está cada elemento de la página. |
| Models | `src/main/java/.../models/` | Los datos de prueba. |
| Utils | `src/main/java/.../utils/` | Pausas, tiempo de espera y datos únicos. |

## Decisiones técnicas

- **Un solo escenario E2E.** Lo decidió el equipo: la reserva necesita el servicio, el horario y las cuentas de los pasos anteriores. Cada ejecución crea sus propios datos (correos, categoría y servicio con fecha y hora), así que se puede repetir.
- **La plataforma pide sesión para completar el perfil.** Por eso Paula inicia sesión y luego completa el perfil; la automatización abre `/dashboard/onboarding` de forma explícita (`OpenTheProfileForm`) sin depender de una redirección.
- **La reserva es para mañana.** El horario del proveedor y la reserva del cliente usan el día de mañana (`BookingDate`), calculado al ejecutar.
- **Fechas y horas con script.** Los campos `date` y `time` de Chrome dependen del idioma del sistema; `SetTheFieldValue` los llena con un script.
- **Esperas.** Siempre `WaitUntil...forNoMoreThan(MaximumWaitTime.inSeconds()).seconds()`. En Serenity 4.1.0, `forNoMoreThan(Duration)` revisa la condición una sola vez.
