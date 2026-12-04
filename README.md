# Ejercicios Avanzados de Java (Arrays, Regex y Matrices)

Proyecto que evalúa la manipulación de tipos avanzados de datos: arrays, cadenas y expresiones regulares.

## 🛠️ Tecnologías y Herramientas
*   **Lenguaje:** Java (JDK 17)
*   **Entorno:** Consola de texto
*   **Librerías:** `java.util.Scanner`, `java.util.regex.Pattern`, `java.util.regex.Matcher`

## 🎯 Ejercicios Incluidos

### 1. Clasificación de Animales (Arrays)
*   **Conceptos:** Arrays, bucles, lógica de reordenación.
*   **Descripción:** El programa pide 8 palabras, las compara con un array de animales predefinido y genera un nuevo array con los animales encontrados primero.

### 2. Validación de Identificadores de Empleado (Expresiones Regulares)
*   **Conceptos:** `Pattern`, `Matcher`, expresiones regulares.
*   **Descripción:** Utiliza regex para encontrar identificadores válidos (formato `EMP-XXX` + letra A-M) en una cadena de texto.

### 3. Detector de Picos de Calor en un Invernadero (Matrices)
*   **Conceptos:** Matrices bidimensionales, números aleatorios, lógica de vecinos.
*   **Descripción:** Rellena una matriz 5x5 con temperaturas aleatorias y marca alertas en una segunda matriz cuando una celda supera los 30 grados y es mayor que su vecino superior.

## 🚀 Cómo compilar y ejecutar
Al tratarse de archivos `.java` independientes, puedes compilarlos y ejecutarlos desde la terminal:

```bash
# Compilar todos los archivos
javac Ejercicio1.java Ejercicio2.java Ejercicio3.java

# Ejecutar cada ejercicio
java Ejercicio1
java Ejercicio2
java Ejercicio3
