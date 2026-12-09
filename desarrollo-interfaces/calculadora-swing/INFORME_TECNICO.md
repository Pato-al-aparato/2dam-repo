# Informe técnico del proyecto Calculadora Swing

**Ámbito:** `desarrollo-interfaces/calculadora-swing/` dentro de `Pato-al-aparato/2dam-repo`. **Estado analizado:** commit `aba3f96` de `main`. Este documento registra el estado y las evidencias disponibles; no atribuye a Windows 10/11 pruebas que solo se realizaron en Linux o Windows Server 2022.

## 1. Descripción y objetivo

Aplicación de escritorio para la tarea «Calculadora Java Swing y distribución de aplicaciones» de Desarrollo de Interfaces de 2.º DAM. El proyecto implementa una calculadora decimal, un conversor de enteros entre bases y un historial en memoria. La distribución prevista consta de JAR ejecutable, lanzador EXE y un instalador para Windows. El EXE requiere un Java compatible instalado; no lleva un entorno Java incorporado. Referencias: `README.md`, `docs/memoria.md`, `distribution/launch4j.xml`.

## 2. Tecnologías y versiones acreditadas

| Componente | Dato verificable | Fuente |
|---|---|---|
| Lenguaje | Java, nivel de compilación 21 | `nbproject/project.properties`, `nbproject/build-impl.xml` |
| Interfaz | Swing, bibliotecas estándar del JDK | `src/es/patoalaparato/calculadoraswing/ui/CalculadoraFrame.java` |
| Construcción local registrada | OpenJDK 21.0.13; `javac 21.0.13.1`; Ant 1.10.15 | `docs/pruebas.md` y registro de desarrollo |
| Construcción automatizada Windows | Temurin JDK 21.0.13.1; Ant 1.10.18; Windows Server 2022 x64 | ejecución de GitHub Actions `47365454023`, descrita en `docs/pruebas.md` |
| Lanzador | Launch4j 3.50 | `.github/workflows/calculadora-swing-windows.yml`, ejecución `47365454023` |
| Instalador | Inno Setup 6.7.1 en la ejecución registrada | `docs/pruebas.md`, ejecución `47365454023` |
| IDE | Metadatos de proyecto Java con Ant para Apache NetBeans; versión del IDE no acreditada | `nbproject/project.xml`; no hay registro de apertura del proyecto en NetBeans |

No consta ninguna biblioteca externa de la aplicación: `javac.classpath` está vacío en `nbproject/project.properties` y el código importa clases del JDK.

## 3. Estructura real y responsabilidades

```text
calculadora-swing/
├── README.md
├── build.xml
├── nbproject/
│   ├── project.xml
│   ├── project.properties
│   └── build-impl.xml
├── src/es/patoalaparato/calculadoraswing/
│   ├── app/Main.java
│   ├── model/BasicCalculator.java
│   ├── model/BaseConverter.java
│   ├── model/OperationHistory.java
│   └── ui/CalculadoraFrame.java
├── test/es/patoalaparato/calculadoraswing/model/CalculatorTest.java
├── distribution/
│   ├── launch4j.xml
│   ├── installer.iss
│   └── CalculadoraSwing-Entrega.zip
└── docs/
    ├── README.md
    ├── memoria.md
    ├── memoria.pdf
    └── pruebas.md
```

`Main` crea la ventana en el hilo de eventos de Swing. `CalculadoraFrame` monta las pestañas, teclados, campos de salida, historial visible y atajos. `BasicCalculator` conserva el estado de la operación decimal y calcula con `BigDecimal`. `BaseConverter` conserva base y entrada y convierte con `BigInteger`. `OperationHistory` almacena hasta diez expresiones recientes y permite borrarlas. `CalculatorTest` contiene las comprobaciones automáticas ejecutadas por Ant. La automatización de Windows se encuentra fuera de esta carpeta, en `.github/workflows/calculadora-swing-windows.yml` (ruta relativa a la raíz del repositorio).

`build/` y `dist/` son salidas de Ant ignoradas por Git; no forman parte del árbol fuente versionado. El ZIP de entrega sí contiene `dist/calculadora-swing.jar`, `dist/CalculadoraSwing.exe` y `dist/installer/CalculadoraSwing-Setup.exe`.

## 4. Funciones implementadas

**Modo básico.** Entrada mediante cifras y separador decimal; suma, resta, multiplicación, división, cambio de signo, retroceso, borrado total y resultado con `=`. `BasicCalculator.java` calcula con `BigDecimal` y usa `MathContext.DECIMAL128` para divisiones. Tras una división entre cero muestra `Error: división entre cero`; al escribir una cifra nueva reinicia ese estado. Las operaciones correctas se incorporan al historial.

**Modo avanzado.** Entrada entera en bases 2, 8, 10 y 16. Los botones de opción cambian la base conservando el valor numérico; los cuatro campos presentan simultáneamente las conversiones. Se admiten dígitos ASCII `0`–`9` y `A`–`F` cuando corresponden a la base, cambio de signo, retroceso y borrado. `BaseConverter.accepts`/`append` rechazan un dígito inválido sin modificar la entrada. La interfaz deshabilita botones no válidos. El límite a enteros se indica en el texto de estado de `CalculadoraFrame.java`.

## 5. Interfaz, controles e historial

La ventana `JFrame` contiene `JTabbedPane` con «Básico» y «Avanzado», campos `JTextField` no editables, botones `JButton`, cuatro `JRadioButton` reunidos en `ButtonGroup`, una lista `JList` para el historial y un botón «Borrar historial». El estado de cada modo se mantiene en instancias separadas al cambiar de pestaña; el historial está fuera de las pestañas y permanece visible. La ventana se configura a 900 × 600 píxeles, con mínimo de 790 × 560 (`CalculadoraFrame.java`).

Los atajos definidos incluyen cifras de fila y teclado numérico, letras A–F, operaciones básicas, Intro, Retroceso, Supr/Esc y F9. La entrada directa en campos está deshabilitada; las acciones de botones y atajos pasan por los métodos del modelo. El texto inferior explica el modo entero o el error de división. `OperationHistory.java` conserva las diez operaciones más recientes, en orden inverso de inserción, y `clear()` las borra. No se guarda el historial en disco.

## 6. Java, NetBeans y Ant

`nbproject/project.xml` declara el tipo `org.netbeans.modules.java.j2seproject`, la raíz de fuentes `src.dir` y la de pruebas `test.src.dir`. `nbproject/project.properties` establece `platform.active=default_platform`, `javac.source=21`, `javac.target=21`, codificación UTF-8 y la clase principal `es.patoalaparato.calculadoraswing.app.Main`. La plataforma real depende del JDK seleccionado en NetBeans; **no consta una comprobación presencial de Tools → Java Platforms ni una captura de Clean and Build en NetBeans**.

`build.xml` importa `nbproject/build-impl.xml`. Este último define `init`, `compile`, `jar`, `run`, `compile-test`, `test` y `clean`. La tarea `javac` usa `release="${javac.source}"`; `jar` escribe `Main-Class` en el manifiesto; `test` ejecuta la clase `CalculatorTest` sin JUnit ni otra dependencia. Referencias: `build.xml`, `nbproject/build-impl.xml`, `nbproject/project.properties`.

## 7. Compilación y JAR: procedimiento y evidencia

El procedimiento ejecutado y registrado es `ant clean test jar` desde `calculadora-swing/` con un JDK 21. `clean` elimina `build/` y `dist/`; `compile` produce clases en `build/classes`; `compile-test` produce clases en `build/test/classes`; `test` ejecuta 21 aserciones; `jar` crea `dist/calculadora-swing.jar`. El manifiesto observado en el artefacto de Windows contiene `Main-Class: es.patoalaparato.calculadoraswing.app.Main`. La ejecución automatizada `47365454023` terminó correctamente. Las mismas pruebas se ejecutaron en el entorno Linux de desarrollo (`docs/pruebas.md`).

Según el registro de desarrollo en `docs/pruebas.md`, el JAR se abrió fuera de NetBeans desde una terminal Linux con un JDK 21 completo y entorno gráfico. Se observaron una suma con botones, otra por teclado y una conversión hexadecimal. No hay captura de esa ejecución en el repositorio. La ejecución del JAR desde terminal en Windows 10/11 y la generación del JAR mediante la interfaz de NetBeans siguen sin verificarse documentalmente.

## 8. Launch4j y EXE

`distribution/launch4j.xml` configura un lanzador `gui` llamado `dist/CalculadoraSwing.exe`. `dontWrapJar=true` y `<jar>calculadora-swing.jar</jar>` exigen que EXE y JAR estén juntos. `<path>%JAVA_HOME%;%PATH%</path>`, `<requires64Bit>true</requires64Bit>` y `<minVersion>21</minVersion>` delimitan el Java buscado, sin máximo explícito. Incluye nombre de producto y versión 1.0.0.

La automatización `.github/workflows/calculadora-swing-windows.yml` descarga Launch4j 3.50 y comprueba el SHA-256 del paquete antes de invocar `launch4jc.exe`. El paso «Crear lanzador EXE» finalizó correctamente en la ejecución `47365454023`. Se verificó la existencia del EXE y se incorporó al artefacto. **No consta una prueba de arranque gráfico del EXE en Windows 10/11**, ni una captura de su ventana abierta.

## 9. Inno Setup e instalador

`distribution/installer.iss` define nombre «Calculadora Swing», versión 1.0.0, identificador `CalculadoraSwing-DAM2`, destino predeterminado `{autopf}\Calculadora Swing` y selección de carpeta habilitada. Usa compresión LZMA, limita la instalación a sistemas `x64compatible`, incluye EXE y JAR en `{app}`, crea accesos del programa y del desinstalador en el menú Inicio y permite abrir la aplicación al final del asistente. La salida configurada es `dist/installer/CalculadoraSwing-Setup.exe`.

La ejecución `47365454023` compiló el script con Inno Setup 6.7.1. Después realizó instalación y desinstalación **silenciosas** en Windows Server 2022: comprobó la presencia de EXE, JAR y `unins000.exe` tras instalar, y la ausencia del EXE tras desinstalar. Estos controles terminaron correctamente. No verificaron visualmente el asistente, el acceso directo, el funcionamiento de ambos modos tras instalar ni la desaparición del acceso directo en Windows 10/11.

## 10. Pruebas realizadas

La clase `test/.../CalculatorTest.java` define 21 comprobaciones; la tabla siguiente transcribe resultados registrados en `docs/pruebas.md` y `docs/memoria.md`. Los casos de interfaz proceden del registro de observación gráfica en Linux, no de `CalculatorTest`.

| Prueba y medio | Esperado | Obtenido | Estado |
|---|---|---|---|
| `12.5 + 0.75 =`, Ant | `13.25` | `13.25` | Superada |
| `9 − 4 =`, Ant | `5` | `5` | Superada |
| `−2 × 3 =`, Ant | `−6` | `−6` | Superada |
| `8 ÷ 2 =`, Ant | `4` | `4` | Superada |
| `8 ÷ 0 =`, Ant | Error comprensible | `Error: división entre cero` | Superada |
| Tras el error, introducir `3`, Ant | `3` | `3` | Superada |
| `1010` en base 2, Ant | Decimal `10`; octal `12` | `10`; `12` | Superada |
| `2A` en base 16, Ant | Decimal `42`; binario `101010` | `42`; `101010` | Superada |
| Dígito `2` en base 2, Ant | Rechazo sin cambiar la entrada | `false`; entrada preservada | Superada |
| `255` decimal → hexadecimal, Ant | `FF` | `FF` | Superada |
| 12 operaciones en historial, Ant | Solo las últimas 10 | 10 entradas, última primero | Superada |
| Botones `2 + 3 =`, interfaz Linux | `5` e historial | `5`; `2 + 3 = 5` | Observada según `docs/pruebas.md` |
| Teclado `4 + 5 Intro`, interfaz Linux | `9` e historial | `9`; `4 + 5 = 9` | Observada según `docs/pruebas.md` |
| `A` hexadecimal, interfaz Linux | Binario `1010`, octal `12`, decimal `10` | `1010`, `12`, `10` | Observada según `docs/pruebas.md` |

El flujo de Windows automatizado (`.github/workflows/calculadora-swing-windows.yml`) repite las 21 pruebas del modelo y verifica la instalación silenciosa. La tabla manual de Windows 10/11 permanece marcada «Pendiente» en `docs/pruebas.md`.

## 11. Incidencias documentadas

1. El primer intento de abrir Swing con el Java preinstalado en el entorno Cloud produjo `HeadlessException` por falta de soporte gráfico. Se repitió la ejecución con un JDK 21 completo y se observó la ventana (`docs/pruebas.md`, `docs/memoria.md`).
2. Durante la comprobación gráfica, los atajos de cifras no respondieron a las pulsaciones enviadas. Se sustituyeron las asociaciones de caracteres por asociaciones de códigos de tecla y se observó después `4 + 5 = 9` mediante teclado; esta solución está en `CalculadoraFrame.bindKeyboard` y registrada en `docs/pruebas.md`.
3. La primera ejecución de la automatización de Windows detuvo la descarga de Launch4j porque el hash recibido no coincidía con el esperado. El flujo pasó a usar `curl.exe` con reintentos y conservó la comprobación SHA-256. La ejecución posterior `47365454023` terminó correctamente (`.github/workflows/calculadora-swing-windows.yml`, `docs/memoria.md`).

No consta en los archivos una incidencia adicional confirmada. La primera incidencia corresponde al entorno de prueba, y la tercera al proceso de descarga, no a fallos de cálculo.

## 12. Archivos de distribución disponibles

El archivo versionado `distribution/CalculadoraSwing-Entrega.zip` incluye el proyecto fuente NetBeans, `dist/calculadora-swing.jar`, `dist/CalculadoraSwing.exe`, `dist/installer/CalculadoraSwing-Setup.exe`, `docs/memoria.pdf` y los documentos fuente. El repositorio también conserva `docs/memoria.pdf` por separado. El artefacto `calculadora-swing-windows` de la ejecución `47365454023` contiene JAR, EXE e instalador. Para ejecutar el EXE deben permanecer juntos `CalculadoraSwing.exe` y `calculadora-swing.jar`; el instalador contiene ambos. Ni JDK ni IDE forman parte del ZIP de entrega, según su listado registrado.

El PDF tiene portada y cinco páginas de contenido según la comprobación local documentada durante su generación. Es una versión pendiente de las capturas manuales; su presencia no acredita que esas capturas ya existan.

## 13. Estado frente al enunciado

| Requisito | Estado acreditado | Límite de la evidencia |
|---|---|---|
| Java 21, Swing y Ant; clase principal | Configurado y compilado en Linux y Windows Server | No consta captura de plataforma en NetBeans |
| Dos modos y controles visibles | Implementados en `CalculadoraFrame.java` | La comprobación gráfica registrada es en Linux |
| Operaciones, validación y división entre cero | 21 pruebas automáticas superadas en conjunto | No hay prueba manual completa en Windows 10/11 |
| Conversiones 2/8/10/16 y dígitos válidos | Implementadas y probadas | Límite a enteros indicado en interfaz |
| Historial visible y borrable | Implementado; límite de diez probado | No persistente, según permite el enunciado |
| Tabla de seis o más pruebas | Disponible en `docs/pruebas.md` | Resultados manuales Windows pendientes |
| JAR ejecutable | Generado; arranque gráfico desde terminal Linux registrado | NetBeans Clean and Build y terminal Windows pendientes |
| EXE de Launch4j | Generado con versión mínima Java 21 x64 | Arranque del EXE en Windows no verificado |
| Instalador Inno Setup | Generado; instalación y desinstalación silenciosas superadas en Windows Server 2022 | Asistente y accesos directos sin prueba visual |
| Comparación Launch4j/Inno Setup | Redactada en `docs/memoria.md` | No requiere prueba adicional |
| Memoria PDF y ZIP | Archivos presentes | PDF y ZIP deben actualizarse con las evidencias manuales |
| Entrega en Aula Virtual | No consta | Acción externa pendiente del estudiante |

## 14. Capturas necesarias para completar la memoria

1. `java -version` y `javac -version` del equipo de destino; comprobar Java 21 de 64 bits.
2. Plataforma JDK 21 seleccionada en Apache NetBeans y propiedades del proyecto.
3. Resultado de **Clean and Build Project** en NetBeans y JAR localizado en `dist/`.
4. Terminal con `java -jar calculadora-swing.jar` y calculadora abierta fuera del IDE.
5. Configuración de Launch4j: JAR, salida EXE, modo GUI, Java mínimo 21 y 64 bits.
6. EXE funcionando junto al JAR, fuera de NetBeans.
7. Asistente de Inno Setup: selección de directorio y pantalla final.
8. Carpeta instalada mostrando EXE y JAR; acceso directo en el menú Inicio.
9. Aplicación abierta desde el acceso directo, con una operación básica y una conversión avanzada.
10. Desinstalación y comprobación de retirada de la aplicación y del acceso directo.

Al obtenerlas, completar con resultados reales la tabla de `docs/pruebas.md` y actualizar `docs/memoria.pdf` y `distribution/CalculadoraSwing-Entrega.zip`. No hay capturas manuales de Windows 10/11 en el estado analizado.
