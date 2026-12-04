# Metrolist TV

Cliente de música para Android TV, inspirado en la experiencia de Metrolist pero construido como proyecto base independiente.

> Este repositorio contiene un **esqueleto inicial**, no código de Metrolist. Antes de publicar una app que use código, assets o lógica de Metrolist, revisá su licencia GPL-3.0 y las obligaciones de código fuente derivadas.

## Objetivo

Crear una app de Android TV para explorar y reproducir música, optimizada para control remoto, reproducción en segundo plano y biblioteca local.

## Stack previsto

- Kotlin
- Jetpack Compose for TV
- Media3 / ExoPlayer
- Room
- DataStore
- WorkManager
- Hilt

## Estructura

```text
app/
  src/main/
    AndroidManifest.xml
    java/com/example/metrolisttv/
      MainActivity.kt
      ui/
        theme/
      tv/
        HomeScreen.kt
        SearchScreen.kt
        LibraryScreen.kt
        NowPlayingScreen.kt
      playback/
        MusicService.kt
      data/
        local/
          AppDatabase.kt
```

## Próximos pasos

1. Implementar navegación TV con foco por D-pad.
2. Agregar Media3 y un servicio de reproducción en segundo plano.
3. Definir modelos de canción, artista, álbum y playlist.
4. Implementar búsqueda por voz y teclado.
5. Agregar Room para favoritos, historial y descargas.
6. Crear pruebas para repositorios, reproductor y navegación.

## Licencia

Elegí una licencia para este scaffold antes de publicarlo. Si incorporás código de Metrolist, el proyecto resultante deberá cumplir GPL-3.0.
