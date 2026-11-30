# CLAUDE.md — Automatización E2E de la Plataforma de Reservas (Serenity Screenplay)

## Contexto
- Proyecto académico del curso **Calidad de Software (UdeA)**, Grupo 08. Automatización E2E del frontend desplegado.
- Sitio bajo prueba: https://frontend-service-platform.vercel.app/ (frontend Astro; backend Spring Boot en Render).
- El profesor **exige Java + patrón Screenplay (Serenity BDD + Cucumber)**. No se aceptan otras herramientas (Cypress, Playwright, etc.).
- La **socialización vale mucho**: el equipo debe **entender cada línea**. Por eso:
  - **Responde siempre en español.**
  - Trabaja **un paso a la vez**. Antes de escribir código, explica brevemente el plan y espera confirmación.
  - Después de cada cambio, explica **qué hace cada clase nueva y por qué está en esa capa**, con palabras sencillas.

## Stack (NO cambiar versiones sin preguntar)
- Java **17** (Temurin). Lombok 1.18.22 no funciona con Java 21.
- Gradle Wrapper **8.14.x** (no subir a Gradle 9).
- Serenity **4.1.0**; plugin de reporte `net.serenity-bdd.serenity-gradle-plugin` **4.2.6**.
- Scaffold del profesor: `io.github.jumosqu12.screenplayarchitecture` 2.0.1 (solo aporta las tareas `gft` y `grun`).
- Cucumber + JUnit 4 (`@RunWith(CucumberWithSerenity.class)`).

## Comandos
- Todo y reporte: `.\gradlew clean test` (PowerShell) o `./gradlew clean test`.
- Un runner: `.\gradlew clean test --tests "*ServiceReservationRunner"`.
- Reporte: `target/site/serenity/index.html`.

## Paquete base
`co.com.udea.fabrica.reservas`

## Arquitectura Screenplay
| Capa | Regla |
|---|---|
| Features | Gherkin **en inglés**, sin tildes ni ñ. Historia de usuario `As a / I need / To`. Datos en DataTable. |
| Runners | `features` = ruta exacta del feature; `glue` = `co.com.udea.fabrica.reservas.stepdefinitions`. Nombre termina en `Runner`. |
| StepDefinitions | Solo traducen Gherkin → actor. Sin lógica ni localizadores. Un `@Managed(driver = "chrome") WebDriver herBrowser` compartido por Paula y Camilo (mismo navegador). Given → `wasAbleTo`, When → `attemptsTo`, Then → `should(seeThat(...))`. Nombre termina en `StepDefinition`. |
| Tasks | Acciones de **negocio**. `implements Task`. Método estático de lectura natural con `Tasks.instrumented`. **Solo llaman Interactions.** |
| Interactions | Acciones sobre la **pantalla** (clic, escribir, seleccionar, esperar). Llaman `WaitLittleBitTime.waitLittleBitTime()` entre acciones. |
| Questions | Boolean con `seeThat(q)` y String con `seeThat(q, equalTo(...))` o `containsString(...)`. Método estático que retorna `new Clase()`. |
| UserInterfaces | Solo `Target.the("descripción").located(By...)` o `.locatedBy("xpath con {0}")` para elementos dinámicos. Constantes en MAYÚSCULAS. Constructor privado. |
| Models | Lombok `@Getter @AllArgsConstructor`. |
| Utils | `WaitLittleBitTime` (pausa), `MaximumWaitTime` (espera máxima), `UniqueData` (datos únicos), `BookingDate` (fecha de mañana). |

## Reglas de calidad
- **Nada "quemado"**: textos esperados en el feature; URL en `serenity.conf` (`pages.reservationsPlatformUrl`).
- Nada de `Thread.sleep` fuera de `WaitLittleBitTime`.
- `WaitUntil` siempre como `.forNoMoreThan(MaximumWaitTime.inSeconds()).seconds()`.
- La pausa de demostración es `demo.pause.milliseconds` en `serenity.conf` (2000 para exponer, 0 para trabajar).
- Si un localizador falla, NO adivinar: abrir la plataforma, inspeccionar el elemento con Chrome (`Ctrl+F` en Elements debe dar "1 of 1") y pegar el HTML del elemento.
- **FIRST**: datos únicos con fecha y hora en cada ejecución; el escenario termina con Questions; los pasos no dependen de datos de otras ejecuciones.

## Decisiones acordadas
1. Un solo escenario E2E con dos actores: Paula (proveedora) y Camilo (cliente), mismo navegador.
2. La plataforma exige sesión para completar el perfil: Paula inicia sesión y luego completa el perfil.
3. La reserva se hace para mañana; el horario del proveedor se crea para ese mismo día de la semana.
4. Pausa de 2 s entre acciones, con fines académicos.
5. El perfil del proveedor se abre con `OpenTheProfileForm` (URL `/dashboard/onboarding`), sin depender de la redirección del login.