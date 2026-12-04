# Metrolist TV

Esqueleto de app de música para Android TV (Kotlin + Compose for TV + Media3).
Proyecto independiente: no contiene código de Metrolist. Si incorporás código de Metrolist, el resultado debe cumplir GPL-3.0.

## Compilar en tu PC
1. Instalá Android Studio (trae JDK 17 y Android SDK).
2. Abrí esta carpeta como proyecto y esperá la sincronización de Gradle.
3. Menú Build > Build APK(s). El APK queda en `app/build/outputs/apk/debug/`.

Por terminal (con Gradle 8.9 instalado): `gradle :app:assembleDebug`

## Subir a GitHub
```bash
git init
git add .
git commit -m "Initial commit"
git branch -M main
git remote add origin https://github.com/TU_USUARIO/TU_REPO.git
git push -u origin main
```
Subí el CONTENIDO de esta carpeta a la raíz del repo (no la carpeta contenedora).

## APK automático
El workflow `.github/workflows/build-apk.yml` compila el APK debug en cada push a `main`.
Descargalo desde Actions > ejecución > Artifacts. No requiere `gradlew`: instala Gradle 8.9 por sí mismo.

## Opcional: Gradle Wrapper
Con Gradle instalado: `gradle wrapper --gradle-version 8.9` y subí `gradlew`, `gradlew.bat` y `gradle/`.
