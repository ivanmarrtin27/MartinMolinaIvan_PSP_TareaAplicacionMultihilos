# Tarea PSP: aplicación multihilos

Iván Martín. Tarea de Programación de Servicios y Procesos (2º DAM): dos ejercicios de hilos en Java, con Gradle.

El ejercicio 1 es una venta de entradas de un concierto. Tres taquillas atienden clientes a la vez y no se puede vender por encima del aforo.

El ejercicio 2 es un laboratorio de fotos. Un pool imprime seis encargos y un hilo monitor va recogiendo los justificantes. Uno de los encargos falla a propósito.

Hace falta un JDK (17 o superior) y el wrapper de Gradle que viene en el proyecto.

En Windows, desde la carpeta del proyecto:

```
gradlew.bat runEjercicio1
gradlew.bat runEjercicio2
```

El primero pide el aforo por teclado. El segundo espera a que pulses Enter.

En IntelliJ se puede ejecutar `ejercicio1.Principal` o `ejercicio2.Principal`, o lanzar las tareas de Gradle `runEjercicio1` y `runEjercicio2`.
