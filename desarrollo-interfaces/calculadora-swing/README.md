# Calculadora Swing

Práctica individual de Desarrollo de Interfaces (2.º DAM) basada en **Java 21**, **Swing** y **Ant**, lista para abrirse como proyecto Java con Ant en Apache NetBeans. Incluye modo básico, conversión de bases e historial en memoria.

## Organización

- `src/`: aplicación y lógica de cálculo.
- `test/`: pruebas automáticas sin bibliotecas externas.
- `nbproject/`: metadatos de NetBeans y tareas de Ant.
- `distribution/`: configuración de Launch4j e Inno Setup.
- `docs/`: memoria y pruebas de la práctica.

## Compilación y ejecución

Comprobar el JDK 21 y ejecutar desde esta carpeta:

```sh
java -version
javac -version
ant clean test jar
java -jar dist/calculadora-swing.jar
```

En NetBeans: **Archivo → Abrir proyecto**, seleccionar esta carpeta, comprobar **Tools → Java Platforms** y las propiedades del proyecto, y usar **Clean and Build Project**. La clase principal es `es.patoalaparato.calculadoraswing.app.Main` y el JAR queda en `dist/`.

El modo avanzado acepta únicamente enteros. Al elegir otra base conserva el valor y reescribe la entrada en esa base. Los campos muestran las cuatro conversiones. Los controles deshabilitan dígitos no válidos; el teclado también los rechaza. El historial conserva las últimas diez operaciones mientras la aplicación está abierta.

## Distribución para Windows 10/11 de 64 bits

1. Construir el JAR con NetBeans o `ant clean test jar`.
2. Abrir `distribution/launch4j.xml` en Launch4j 3.50 o superior y generar `dist/CalculadoraSwing.exe`. El EXE y `calculadora-swing.jar` deben permanecer juntos.
3. Abrir `distribution/installer.iss` en Inno Setup 6 y compilar. El instalador se genera en `dist/installer/`.
4. Probar JAR, EXE, instalación, acceso directo y desinstalación en Windows con Java 21 de 64 bits. Registrar los resultados reales y las capturas indicadas en `docs/pruebas.md`.

El EXE es un lanzador, no contiene Java. No se utilizan bibliotecas externas.

## Archivo para la entrega

`distribution/CalculadoraSwing-Entrega.zip` reúne el proyecto fuente, el JAR, el EXE, el instalador y `docs/memoria.pdf`. La memoria y la tabla de pruebas distinguen las comprobaciones realizadas de las capturas manuales pendientes en Windows 10/11. Antes de enviarlo al Aula Virtual, incorporar esas capturas, actualizar la tabla y regenerar el PDF y el ZIP.
