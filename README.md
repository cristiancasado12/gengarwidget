# Gengar Akatsuki Widget (Android APK)

Widget nativo para Android que muestra la **nube de Akatsuki en cristal negro translúcido** con la **hora y fecha en vivo** flotando en su interior.

## Qué incluye
- Widget redimensionable (`4x2`) con `TextClock` en tiempo real (consumo mínimo de batería).
- Al tocar el widget, abre directamente la app de Reloj/Alarmas.
- Pantalla inicial (`MainActivity`) con botón **"Añadir widget a la pantalla"** para fijarlo en un toque.

## Cómo generar el `.apk` sin instalar nada en tu PC (GitHub Actions)
1. Sube esta carpeta a un repositorio privado o público en **GitHub**.
2. Entra en la pestaña **Actions** de tu repositorio en GitHub.
3. Verás el workflow **Build Android APK** ejecutándose automáticamente (o pulsa **Run workflow**).
4. Cuando termine (~1–2 min), descarga **`GengarAkatsukiWidget-debug-apk`** desde la sección **Artifacts**, descomprime el `.apk`, pásalo a tu móvil e instálalo.

## Cómo generar el `.apk` en local (si instalas Android Studio)
1. Abre la carpeta `GengarAkatsukiWidget` con **Android Studio**.
2. Espera a que sincronice Gradle y pulsa **Build → Build Bundle(s) / APK(s) → Build APK(s)**.
