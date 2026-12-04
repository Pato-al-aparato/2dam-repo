---
title: "Calculadora Java Swing y distribución de aplicaciones"
subtitle: "Desarrollo de Interfaces · 2.º DAM · Tarea 1"
author: "Dragos Ionut Vasilache"
date: "4 de diciembre de 2026"
lang: es-ES
---

# 1. Objetivo y alcance

La práctica consiste en desarrollar una calculadora de escritorio y distribuirla para Windows 10/11 de 64 bits. El proyecto utiliza Java 21, Swing y Ant, sin bibliotecas externas. Se entrega como proyecto de Apache NetBeans con clase principal definida. La distribución consta de un JAR ejecutable, un EXE creado mediante Launch4j y un instalador creado mediante Inno Setup. El equipo de destino necesita un Java 21 compatible instalado; el EXE no incorpora Java.

El proyecto está dentro del módulo `desarrollo-interfaces` del repositorio académico `2dam-repo`. Los demás proyectos del repositorio permanecen intactos. Se separó el código de la interfaz, el modelo de cálculo, las pruebas, la configuración de distribución y la documentación para facilitar su mantenimiento y su evaluación.

**Estado de esta memoria.** Las pruebas de cálculo, compilación, ejecución gráfica del JAR en Linux, generación del EXE y generación, instalación y desinstalación silenciosas del instalador en Windows Server 2022 están realizadas. Las capturas y resultados manuales de Windows 10/11 deben incorporarse tras ejecutar la práctica en el equipo de destino. Las filas pendientes de `pruebas.md` se dejan deliberadamente sin resultado para no presentar verificaciones no realizadas.

# 2. Interfaz y funcionamiento

La ventana usa dos pestañas visibles: **Básico** y **Avanzado**. El historial aparece a la derecha y se puede borrar sin cerrar la aplicación. Cambiar de pestaña conserva por separado la operación básica en curso y la entrada del modo avanzado. El historial permanece visible en ambas pestañas y solo se conserva en memoria durante la sesión.

El modo básico permite introducir números decimales y ejecutar suma, resta, multiplicación y división. Incluye cambio de signo, borrado completo y retroceso. Los botones tienen etiquetas legibles y las operaciones usan símbolos matemáticos habituales. El teclado admite cifras, operaciones, separador decimal, Intro para calcular, Retroceso para corregir, Supr o Esc para borrar y F9 para el signo. Una división entre cero muestra «Error: división entre cero» y permite continuar escribiendo un nuevo número. El campo de resultado no admite edición libre: así se evita introducir caracteres ajenos al modo.

El modo avanzado es de **números enteros**. Sus botones de opción seleccionan binario, octal, decimal o hexadecimal. El teclado numérico y los botones solo aceptan los dígitos permitidos por la base; los demás botones quedan deshabilitados. Cuatro campos muestran simultáneamente el valor en las cuatro bases. Al cambiar de base, se conserva el valor y se reescribe la entrada en la nueva base. Por ejemplo, 255 decimal pasa a FF hexadecimal. También se aceptan enteros negativos mediante el botón de signo. Una indicación visible recuerda que este modo no trabaja con fracciones.

La lógica decimal usa `BigDecimal`, que evita errores habituales de representación binaria en cantidades decimales. La división utiliza `MathContext.DECIMAL128`; por tanto, un cociente periódico se muestra con precisión decimal finita. La conversión de bases usa `BigInteger`, sin un límite artificial de 32 o 64 bits. El historial mantiene como máximo diez operaciones, con la más reciente arriba.

# 3. Plataforma y estructura técnica

La propiedad `javac.source` y el nivel de salida se fijan en 21. El proyecto declara `platform.active=default_platform`; en NetBeans debe seleccionarse un JDK 21 en **Tools → Java Platforms** y comprobarse que sea la plataforma del proyecto. La clase principal `es.patoalaparato.calculadoraswing.app.Main` inicia la ventana mediante el hilo de eventos de Swing. La configuración de Ant genera `dist/calculadora-swing.jar` con `Main-Class` en el manifiesto.

Estructura principal:

| Ruta | Función |
|---|---|
| `src/.../app/Main.java` | Punto de entrada Swing. |
| `src/.../ui/CalculadoraFrame.java` | Pestañas, controles, historial visible y teclado. |
| `src/.../model/BasicCalculator.java` | Operaciones decimales y validación. |
| `src/.../model/BaseConverter.java` | Conversión de enteros entre bases. |
| `src/.../model/OperationHistory.java` | Diez entradas recientes en memoria. |
| `test/.../CalculatorTest.java` | Pruebas automáticas sin dependencias externas. |
| `nbproject/` y `build.xml` | Proyecto NetBeans y tareas de Ant. |
| `distribution/` | Configuración de Launch4j e Inno Setup. |

La separación entre modelo e interfaz permite probar cálculos y conversiones sin abrir una ventana. No se incluyen JAR de terceros ni se exige una ruta externa para ejecutar la aplicación.

# 4. Construcción y prueba del JAR

En el entorno de desarrollo se comprobó `java -version`: OpenJDK 21.0.13. La compilación se ejecutó con `javac 21.0.13.1` y Ant 1.10.15. El comando `ant clean test jar` terminó correctamente, ejecutó 21 comprobaciones y creó el JAR. El manifiesto declara la clase principal y las clases compiladas tienen versión 65, correspondiente a Java 21.

El JAR se ejecutó fuera de NetBeans desde una terminal con `java -jar dist/calculadora-swing.jar`, usando un JDK 21 completo y un entorno gráfico Linux. Se observó la ventana y se comprobaron en pantalla `2 + 3 = 5` por botones, `4 + 5 = 9` por teclado y la entrada hexadecimal `A`, cuyos campos mostraron 1010 en binario, 12 en octal y 10 en decimal. Este registro demuestra el arranque desde terminal, pero la captura requerida en NetBeans y la repetición en Windows se adjuntarán después de hacerlas en el equipo de destino.

En NetBeans, el procedimiento de evidencia es abrir la carpeta del proyecto, revisar la plataforma Java 21, ejecutar **Clean and Build Project**, localizar el JAR en `dist` y abrirlo desde una terminal separada. Una ejecución desde el botón **Run** de NetBeans por sí sola no acredita la distribución.

# 5. EXE con Launch4j

El archivo `distribution/launch4j.xml` selecciona `gui` como tipo de lanzador, `dist/CalculadoraSwing.exe` como salida y `calculadora-swing.jar` como archivo a iniciar. Se utiliza `dontWrapJar=true`: el EXE y el JAR se distribuyen juntos en la misma carpeta. La configuración exige Java 21 como versión mínima y un entorno de 64 bits, sin fijar una versión máxima injustificada. El nombre del producto y la versión 1.0.0 aparecen en la información del ejecutable.

Launch4j 3.50 generó el archivo PE `CalculadoraSwing.exe` tanto en el entorno de desarrollo como en la automatización de Windows. Esta comprobación confirma la generación del lanzador, no su funcionamiento gráfico en Windows. En el equipo de destino se debe abrir el XML en Launch4j, capturar sus ajustes relevantes, ejecutar el EXE junto al JAR fuera de NetBeans y capturar la calculadora abierta. Si Java no está disponible o no cumple la versión, se debe conservar el mensaje exacto y verificar la salida de `java -version`.

# 6. Instalador con Inno Setup

El script `distribution/installer.iss` define **Calculadora Swing**, versión 1.0.0, y una carpeta de instalación bajo Program Files. La página de destino está habilitada para permitir elegir otra carpeta. La sección de archivos incluye el EXE y el JAR en la misma ubicación, preservando la ruta relativa que necesita Launch4j. El instalador crea un acceso directo en el menú Inicio y una entrada para desinstalar. La página final ofrece abrir la aplicación; el desinstalador lo proporciona Inno Setup.

El archivo generado es `dist/installer/CalculadoraSwing-Setup.exe`. La automatización en Windows Server 2022 compiló el script con Inno Setup 6.7.1 e instaló y desinstaló en modo silencioso. Tras instalar comprobó que estaban el EXE, el JAR y el desinstalador; tras desinstalar comprobó que el EXE había desaparecido. La prueba manual del asistente, del acceso directo y del funcionamiento tras instalar debe completarse en Windows 10/11 con Java 21. Se guardarán capturas del asistente finalizado, de la carpeta instalada, del menú Inicio, de ambos modos abiertos y del resultado de la desinstalación.

# 7. Pruebas y resultados

La suite de Ant ejecuta 21 aserciones. La siguiente selección cumple la tabla mínima de seis pruebas exigida; `docs/pruebas.md` contiene más casos y el protocolo de Windows.

| Acción o entrada | Resultado esperado | Resultado obtenido | Supera |
|---|---|---|---|
| `12.5 + 0.75 =` | 13.25 | 13.25 | Sí |
| `−2 × 3 =` | −6 | −6 | Sí |
| `8 ÷ 0 =` | Error claro | «Error: división entre cero» | Sí |
| `42`, luego `C` | 0 | 0 | Sí |
| `1010` en base 2 | Decimal 10, octal 12 | 10 y 12 | Sí |
| `2A` en base 16 | Decimal 42, binario 101010 | 42 y 101010 | Sí |
| `2` mientras está seleccionada base 2 | Rechazo | Rechazado; entrada sin cambios | Sí |
| 255 decimal, cambiar a base 16 | FF | FF | Sí |
| 12 operaciones en el historial | Solo últimas 10 | 10, con la última primero | Sí |

La comprobación de Windows debe registrar de forma independiente la versión de Java, la ejecución del JAR desde terminal, el EXE, el instalador, el acceso directo, ambos modos instalados y la desinstalación. En el momento de redactar esta versión, esos resultados manuales siguen pendientes. No se les asigna «Sí» hasta observarlos.

La ejecución automatizada `47365454023` de GitHub Actions terminó correctamente con Temurin JDK 21.0.13.1 y Ant 1.10.18 sobre Windows Server 2022 de 64 bits. Se generaron los tres archivos de distribución y se verificó la instalación y desinstalación silenciosas. La ejecución no sustituye las capturas del asistente ni prueba visualmente el acceso directo en Windows 10/11.

# 8. Incidencias y comparación de herramientas

El primer intento de ejecutar el JAR en el entorno Cloud produjo `HeadlessException` porque el Java instalado era una variante sin soporte gráfico. Se instaló un JDK 21 completo en un directorio de trabajo temporal, se repitió `java -jar` y la interfaz se abrió. Este incidente confirma que para usar Swing no basta un runtime sin componentes de escritorio.

La primera ejecución de la automatización de Windows detuvo la descarga de Launch4j porque el archivo recibido no coincidía con el SHA-256 oficial. Se cambió el comando de descarga y se mantuvo la verificación del hash. La siguiente ejecución obtuvo el ZIP correcto y completó la compilación, el empaquetado y la instalación de prueba.

Launch4j e Inno Setup resuelven tareas distintas. Launch4j produce un **EXE lanzador**: localiza una versión compatible de Java e inicia el JAR. No instala los archivos ni aporta por sí mismo el entorno Java. Inno Setup produce un **instalador**: copia el EXE y el JAR, ofrece la carpeta de destino, crea accesos directos y registra la desinstalación. Por eso se necesitan ambas etapas en esta práctica. `jpackage` existe como alternativa de empaquetado, pero no se utiliza porque los requisitos piden específicamente Launch4j e Inno Setup. La ampliación voluntaria de incluir un entorno Java propio tampoco se realiza.

# 9. Conclusiones y cierre de la entrega

La calculadora cumple la parte funcional con operaciones decimales, conversiones enteras, restricciones de entrada, controles por teclado e historial en memoria. El proyecto compila con Java 21 y Ant, y el JAR se abrió desde terminal fuera del IDE. Launch4j produjo el EXE e Inno Setup generó un instalador que superó una instalación y desinstalación silenciosas en Windows Server 2022. La validez final de la distribución depende de repetir y documentar las pruebas manuales en Windows 10/11, especialmente la ejecución del EXE, el asistente, el acceso directo y ambos modos instalados.

Antes de subir el ZIP al Aula Virtual se deben incorporar las capturas y resultados reales de Windows, comprobar que el instalador está dentro del ZIP junto al proyecto fuente, JAR, EXE y recursos necesarios, y excluir JDK, IDE, carpetas de compilación intermedias y archivos temporales. La demostración práctica puede repetir la misma secuencia documentada.

# 10. Evidencias que faltan para cerrar la memoria

La memoria final debe incluir capturas legibles y próximas al paso que acreditan. Para **Java y NetBeans**, una captura debe mostrar el JDK 21 seleccionado en la plataforma del proyecto y otra la salida de **Clean and Build Project** con el JAR en `dist`. La ejecución del JAR debe hacerse en una terminal independiente y la captura debe mostrar la ventana abierta al mismo tiempo. Conviene conservar el comando escrito y la versión de Java para que el resultado pueda repetirse.

Para **Launch4j**, la captura debe permitir leer el tipo `gui`, el JAR seleccionado, la ruta de salida del EXE y la versión mínima 21 de 64 bits. Otra captura debe demostrar que el EXE abre la calculadora junto al JAR, fuera de NetBeans. Un archivo EXE presente en una carpeta por sí solo no prueba que arranque. En caso de fallo, hay que anotar si el JAR estaba en la misma ubicación y si el Java instalado cumple los requisitos.

Para **Inno Setup**, las capturas deben documentar la carpeta elegida, la página de finalización, la presencia conjunta de EXE y JAR en la carpeta instalada, y el acceso directo en el menú Inicio. Después se debe abrir ese acceso directo, probar una operación básica y una conversión avanzada y mostrar los resultados. Finalmente se ejecutará el desinstalador y se comprobará que el programa y el acceso directo han desaparecido. Cada fila de `pruebas.md` debe recoger el resultado realmente observado, también si alguna prueba falla. Solo después de incorporar estas evidencias y regenerar el PDF y el ZIP se considerará cerrada la entrega individual.

## Referencias técnicas

- Launch4j: <https://launch4j.sourceforge.net/docs.html>
- Inno Setup: <https://jrsoftware.org/inno-setup/documentation/contents.htm>
