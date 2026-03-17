# BetDay Lite - Reto Técnico Android Senior ⚽️

**BetDay Lite** es una aplicación de apuestas deportivas simuladas. Permite visualizar eventos del día, realizar apuestas en mercado 1X2 y gestionar un historial persistente, todo con una interfaz inspirada en la identidad visual de Apuesta Total.

## 📱 Pantallas y Funcionalidades
- **Home (Timeline)**: Lista de eventos del día organizados cronológicamente. Incluye selección de cuotas (1X2) con feedback inmediato.
- **Perfil de Usuario**: Visualización de apuestas realizadas (historial) con estados dinámicos (PENDING, WON, LOST) y opción de limpieza de datos.
- **Detalle de Apuesta**: Vista expandida con toda la información relevante de un ticket de apuesta.
- **Feedback Visual**: Implementación de Snackbars personalizados y estados de carga (Loading states).

## 🏗️ Arquitectura y Patrones
Se ha implementado **Clean Architecture** junto con **MVVM** para garantizar la escalabilidad y testabilidad:
- **Domain Layer**: Modelos de negocio y Casos de Uso (Use Cases) que contienen la lógica central.
- **Data Layer**: Implementación de Repositorios, persistencia con **Room** y consumo de API con **Retrofit**.
- **UI Layer**: UI reactiva construida íntegramente con **Jetpack Compose** y gestión de estado mediante **StateFlow**.

## 🛠️ Stack Tecnológico
- **Kotlin**: Lenguaje principal.
- **Jetpack Compose**: Kit de herramientas moderno para la UI.
- **Hilt (Dagger)**: Inyección de dependencias (Dependency Injection).
- **Retrofit + OkHttp**: Consumo de servicios REST.
- **Room**: Base de datos local para persistencia de apuestas.
- **Navigation Compose**: Gestión de navegación entre pantallas.
- **Modo Claro/Oscuro**: Soporte nativo con paleta de colores corporativa.

## 🎨 Identidad Visual
La aplicación utiliza una paleta de colores personalizada:
- **Primario**: Rojo vibrante para acciones principales.
- **Fondo/Superficie**: Escala de grises moderna para legibilidad óptima en Light y Dark mode.

## 🚀 Ejecución
1. Clonar el repositorio.
2. Abrir con **Android Studio** (Ladybug o superior).
3. Asegurarse de tener conexión a internet para el consumo de la API mock.
4. Ejecutar el proyecto en un emulador o dispositivo real (Min SDK 24).

> **API Mock**: Los eventos se obtienen de `https://api.npoint.io/4f0bc55a3befd12a624d`.

## 🧪 Testing
Se incluyen pruebas unitarias para validar la lógica del negocio en los ViewModels utilizando **JUnit** y **Mockito**.
```bash
./gradlew test
```
