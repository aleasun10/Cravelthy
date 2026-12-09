# Cravelthy

Aplicación Android de recetas saludables desarrollada en Java y XML como proyecto académico de Desarrollo de Aplicaciones Multiplataforma.

## Funcionalidades
- Registro e inicio de sesión local.
- Catálogo de 24 recetas: desayunos, almuerzos, cenas y snacks.
- Recetas recomendadas, búsqueda por nombre o ingrediente y filtros.
- Detalle con ingredientes, preparación, dificultad y tiempo estimado.
- Favoritos, perfil y preferencias de alergias.

## Tecnologías y arquitectura
Java 11 (compatibilidad del código), Android SDK 36, Gradle 8.13, AndroidX y Material Components. La aplicación organiza el código en activities, fragments, models, data y utils. Los datos se gestionan localmente.

## Ejecución
1. Abrir la carpeta raíz en Android Studio con un JDK compatible con AGP 8.13.2 (JDK 17 o superior compatible) y Android SDK 36.
2. Sincronizar Gradle.
3. Ejecutar en un emulador o dispositivo Android (API 24 o superior).

También se puede compilar con `gradlew.bat assembleDebug` en Windows, una vez configurado el SDK.

## Estado y limitaciones
Prototipo académico. La autenticación local guarda contraseñas sin cifrar en SharedPreferences; no utilizar credenciales reales. Antes de una publicación para usuarios finales debe sustituirse por un mecanismo de autenticación seguro. Los avisos de alergias son orientativos, no garantizan la ausencia de alérgenos ni sustituyen la comprobación de ingredientes.

Autor: Alejandro Muñoz Paredes.

## Derechos de autor

Copyright © 2026 Alejandro Muñoz Paredes. Todos los derechos reservados sobre el código original de Cravelthy.

El repositorio se publica con fines académicos y de portfolio profesional. No se concede una licencia de código abierto ni autorización adicional para reproducir, modificar, redistribuir o explotar el código original sin permiso previo del titular, sin perjuicio de los derechos reconocidos por la legislación aplicable y las condiciones de GitHub. Las dependencias y los recursos de terceros conservan sus respectivas licencias y derechos.
