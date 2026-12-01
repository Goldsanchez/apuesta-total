# BetDay Lite

Aplicación Android de apuestas deportivas **simuladas**, desarrollada como reto técnico para
un rol de Android Senior. El objetivo no era solo cumplir el diseño: era demostrar
arquitectura, testabilidad y manejo de estado en producción.

> App de demostración. No procesa dinero real ni apuestas reales.

## Funcionalidades

- **Home (timeline)**: eventos del día ordenados cronológicamente, con selección de cuotas
  1X2 y feedback inmediato.
- **Colocación de apuestas**: validación del evento y la cuota, con estado resultante
  (`PENDING`, `WON`, `LOST`).
- **Perfil**: historial persistente de apuestas y opción de limpiar datos.
- **Detalle del ticket**: vista expandida con toda la información de la apuesta.
- **UX**: snackbars personalizados, estados de carga y soporte de modo claro/oscuro.

## Arquitectura

Clean Architecture en tres capas con MVVM en presentación. La regla de dependencia es
`ui → domain ← data`: el dominio no conoce ni Room ni Retrofit.

```
app/src/main/java/com/goldsanchez/apuestatotal/
├── data/
│   ├── local/        Room: BetDatabase, BetDao, BetEntity
│   ├── remote/       Retrofit: BetApiService
│   └── repository/   BetRepositoryImpl (implementa el contrato del dominio)
├── domain/
│   ├── model/        Bet, BetEvent, BetStatus, Odds
│   ├── repository/   BetRepository (contrato)
│   └── usecase/      GetEvents, PlaceBet, GetBets, DeleteAllBets
├── di/               Hilt: AppModule
├── ui/
│   ├── BetViewModel.kt
│   └── screens/      Home, Profile, BetDetail
└── ui/theme/         Material 3, light/dark
```

## Stack

| Capa | Tecnología |
|---|---|
| Lenguaje | Kotlin |
| UI | Jetpack Compose, Material 3, Navigation Compose |
| Presentación | MVVM, `StateFlow`, `SharedFlow` para eventos one-shot |
| Inyección de dependencias | Hilt |
| Persistencia | Room (KSP) |
| Red | Retrofit + OkHttp + Gson |
| Tests | JUnit, Mockito-Kotlin, `kotlinx-coroutines-test` |
| Build | Gradle Kotlin DSL + version catalog (`libs.versions.toml`) |

## Decisiones técnicas

- **Estado vs. eventos**: el estado de pantalla vive en `StateFlow`; los eventos que deben
  consumirse una sola vez (snackbar al colocar una apuesta) van por un `SharedFlow` con
  `sealed class BetUiEvent`. Así un snackbar no se repite al rotar la pantalla.
- **Casos de uso en lugar de repositorio directo en el ViewModel**: la lógica de negocio
  (validar evento, construir la apuesta, calcular estado) queda en el dominio y se testea
  sin Android.
- **Contrato de repositorio en `domain`**: permite cambiar la implementación (API real,
  fake para tests) sin tocar la UI.
- **Room como fuente de verdad del historial**: la API entrega eventos; las apuestas se
  persisten localmente y sobreviven al cierre de la app.
- **Test del ViewModel con `StandardTestDispatcher`**: `Dispatchers.setMain` + `advanceUntilIdle`
  para controlar la corrutina sin `Thread.sleep`.

## Tests

`BetViewModelTest` verifica la carga de eventos, el estado de loading y la colocación de
apuestas usando mocks de los casos de uso.

```bash
./gradlew test
```

## Ejecución

1. Abrir el proyecto en Android Studio (Ladybug o superior).
2. `minSdk 26`, `targetSdk 36`.
3. Compilar y ejecutar en emulador o dispositivo. Los eventos vienen de una API mock:
   `https://api.npoint.io/4f0bc55a3befd12a624d`.

## Autor

Santos Sánchez — Android Engineer
[LinkedIn](https://www.linkedin.com/in/goldsanchez/) · [GitHub](https://github.com/Goldsanchez)
