# Calculadora Swing

Proyecto de Desarrollo de Interfaces de 2.º DAM. Usa Java 21, Java Swing y Apache Ant; se puede abrir en Apache NetBeans como proyecto Java con Ant existente.

## Estructura

- `src/`: punto de entrada y ventana inicial de Swing.
- `nbproject/`: metadatos de NetBeans y configuración de Ant.
- `test/`: raíz reservada para las pruebas.
- `docs/`: documentación de la práctica.

## Requisitos para trabajar

Se necesitan un JDK 21 y Apache Ant. Desde esta carpeta:

```sh
ant jar
ant run
ant test
ant clean
```

En NetBeans, usar **Archivo → Abrir proyecto** y seleccionar esta carpeta. La clase principal configurada es `es.patoalaparato.calculadoraswing.app.Main`.

La aplicación muestra actualmente una ventana provisional. Los modos básico y avanzado, las conversiones y el historial se desarrollarán cuando esté disponible el documento de instrucciones.
