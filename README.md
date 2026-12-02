# JFrom Mascotas

Aplicación Android desarrollada en Kotlin y Jetpack Compose para registrar mascotas, siguiendo como referencia de estructura e interacción el proyecto **Registro_de_Mascotas**.

## Datos académicos
- Alumna: Itzel Joseline Sánchez Hernández
- Matrícula: 250930
- Institución: Universidad Tecnológica de Xicotepec de Juárez
- Asignatura: Programación de Aplicaciones Móviles
- Grupo: C

## Formulario
- Nombre de la mascota.
- Nombre del dueño.
- Peso en kilogramos.
- Fecha de nacimiento mediante selector de fecha.
- Especie: Perro, Gato u Otro.
- Señas particulares.
- Casilla de aceptación del aviso de privacidad.

## Comportamiento
- Campos de texto reutilizables.
- Validación de nombre de mascota, nombre del dueño y peso mínimo de 1 kg.
- Límite de caracteres configurable desde `integers.xml`.
- Botón de registro que cambia de posición/visibilidad según el teclado.
- Indicador de progreso al guardar.
- Diálogo con los datos registrados y opción para limpiar el formulario.
- Impresión de los datos en Logcat con la etiqueta `JFromMascotas`.

## Tecnologías
- Kotlin
- Jetpack Compose
- Material 3
- Android Gradle Plugin

## Abrir el proyecto
Abre la carpeta raíz en Android Studio, espera a que termine Gradle Sync y ejecuta la aplicación en un emulador o dispositivo Android con API 26 o superior.

**Nota:** el proyecto está adaptado al repositorio y a los datos académicos de Itzel. La compilación final debe comprobarse en Android Studio; no se deben presentar capturas de ejecución o Logcat que no hayan sido tomadas de una ejecución real.
