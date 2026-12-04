# Pruebas de la calculadora y distribución

## Entorno comprobado en desarrollo

- Fecha: 4 de diciembre de 2026.
- Java: OpenJDK 21.0.13; compilación con `javac 21.0.13.1`.
- Ant: 1.10.15.
- Construcción: `ant clean test jar`, terminada correctamente.
- JAR: `dist/calculadora-swing.jar`, abierto desde una terminal Linux con un JDK 21 completo y entorno gráfico. Se observaron la ventana, una suma por botones, una conversión hexadecimal y una suma por teclado.
- EXE: generado con Launch4j 3.50; su ejecución en Windows queda pendiente de la prueba de destino.

## Construcción y prueba automatizadas en Windows

La ejecución de GitHub Actions `47365454023` (commit `506d9de`) terminó correctamente en **Windows Server 2022 de 64 bits**. Usó Temurin JDK 21.0.13.1, Ant 1.10.18, Launch4j 3.50 e Inno Setup 6.7.1. Repitió las 21 pruebas del modelo, generó JAR, EXE e instalador y realizó una instalación y desinstalación silenciosas. Tras instalar verificó la presencia de EXE, JAR y desinstalador; tras desinstalar verificó la retirada del EXE. El artefacto `calculadora-swing-windows` contiene los tres archivos de distribución.

Esta automatización no muestra el asistente ni abre la interfaz gráfica en Windows 10/11. Por eso las capturas manuales del equipo de destino siguen pendientes.

La prueba inicial con el Java instalado de serie en el entorno Cloud falló porque era una instalación **headless**, sin soporte gráfico. Se repitió con un JDK 21 completo y la ventana se abrió correctamente. Este incidente no se atribuye al código de la calculadora.

## Tabla de pruebas funcionales

Resultados obtenidos por `ant test` y, donde se indica, observados también en la ventana Swing.

| Acción o entrada | Resultado esperado | Resultado obtenido | Supera |
|---|---|---|---|
| Básico: `12.5 + 0.75 =` | `13.25` | `13.25` | Sí |
| Básico: `9 − 4 =` | `5` | `5` | Sí |
| Básico: `−2 × 3 =` | `−6` | `−6` | Sí |
| Básico: `8 ÷ 2 =` | `4` | `4` | Sí |
| Básico: `8 ÷ 0 =` | Error comprensible | `Error: división entre cero` | Sí |
| Básico: escribir `42` y pulsar `C` | `0` | `0` | Sí |
| Avanzado: `1010` en base 2 | Decimal `10`; octal `12` | Decimal `10`; octal `12` | Sí |
| Avanzado: `2A` en base 16 | Decimal `42`; binario `101010` | Decimal `42`; binario `101010` | Sí |
| Avanzado: pulsar `2` en base 2 | Dígito rechazado | Rechazado; entrada preservada | Sí |
| Avanzado: cambiar `255` de base 10 a 16 | `FF` | `FF` | Sí |
| Historial: añadir 12 operaciones | Conservar las últimas 10 | 10 entradas; la última aparece primero | Sí |
| Interfaz: botones `2 + 3 =` | `5`, con historial | `5`, historial `2 + 3 = 5` | Sí |
| Interfaz: teclado `4 + 5 Intro` | `9`, con historial | `9`, historial `4 + 5 = 9` | Sí |
| Interfaz: `A` hexadecimal | Binario `1010`, octal `12`, decimal `10` | `1010`, `12`, `10` | Sí |

## Protocolo en Windows 10/11

Usar Windows de 64 bits con Java 21 compatible instalado. Anotar primero la salida real de `java -version`. Hacer las capturas con la aplicación abierta y sin datos privados visibles.

1. Desde PowerShell o Símbolo del sistema, ejecutar `java -jar calculadora-swing.jar` en la carpeta que contiene el JAR. Capturar la terminal y la ventana; probar ambos modos.
2. Ejecutar `CalculadoraSwing.exe` junto al JAR, fuera de NetBeans. Capturar la configuración de Launch4j y la ventana abierta.
3. Ejecutar `CalculadoraSwing-Setup.exe`, elegir una carpeta, terminar el asistente y capturar la pantalla final, el contenido de la carpeta y el acceso directo del menú Inicio.
4. Abrir la aplicación desde el acceso directo, comprobar ambos modos y capturar el resultado.
5. Ejecutar el desinstalador de Windows, comprobar que se retiran los archivos y el acceso directo, y capturar la comprobación.

| Comprobación en Windows | Resultado esperado | Resultado obtenido | Supera | Evidencia |
|---|---|---|---|---|
| Versión de Java | Java 21 compatible de 64 bits | Pendiente | Pendiente | Captura de `java -version` |
| JAR desde terminal | Se abre y funciona la calculadora | Pendiente | Pendiente | Terminal y ventana |
| EXE fuera de NetBeans | Se inicia con Java 21 disponible | Pendiente | Pendiente | Launch4j y ventana |
| Instalador | Copia EXE y JAR | Pendiente | Pendiente | Asistente y carpeta |
| Acceso directo | Abre ambos modos | Pendiente | Pendiente | Menú Inicio y ventana |
| Desinstalación | Retira aplicación y acceso directo | Pendiente | Pendiente | Desinstalador y carpeta |

Si aparece un error, registrar el mensaje literal, la versión de Java y los pasos usados para investigarlo. No marcar ninguna fila como superada sin ejecutar la comprobación.
