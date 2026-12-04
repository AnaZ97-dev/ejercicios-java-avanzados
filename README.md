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
*   **Ejemplo de ejecución:**

Introduce el 1 objeto de 8: perro
Introduce el 2 objeto de 8: mesa
Introduce el 3 objeto de 8: gato
...
--Array del usuario---
[perro, mesa, gato, silla, leon, tigre, oso, libro]
Total de animales encontrados: 4
--Array ordenado---
[perro, gato, leon, tigre, oso, mesa, silla, libro]


### 2. Validación de Identificadores de Empleado (Expresiones Regulares)
*   **Conceptos:** `Pattern`, `Matcher`, expresiones regulares.
*   **Descripción:** Utiliza regex para encontrar identificadores válidos (formato `EMP-XXX` + letra A-M) en una cadena de texto.
*   **Ejemplo de ejecución:**

Identificador 1: EMP-204A
Identificador 2: EMP-910D
Identificador 3: EMP-712M
Total validos: 3


### 3. Detector de Picos de Calor en un Invernadero (Matrices)
*   **Conceptos:** Matrices bidimensionales, números aleatorios, lógica de vecinos.
*   **Descripción:** Rellena una matriz 5x5 con temperaturas aleatorias y marca alertas en una segunda matriz cuando una celda supera los 30 grados y es mayor que su vecino superior.
*   **Ejemplo de ejecución:**

MATRIZ TEMPERATURAS
22 18 35 36 18 
26 35 29 33 24 
30 27 18 22 20 
35 38 17 25 21 
38 39 17 20 15 

MATRIZ ALERTAS
 -   -   -   -   -  
 -   A   -   -   -  
 -   -   -   -   -  
 A   A   -   -   -  
 A   A   -   -   -  

Total de alertas detectadas: 5


## 🚀 Cómo compilar y ejecutar
Al tratarse de archivos `.java` independientes, puedes compilarlos y ejecutarlos desde la terminal:

```bash
# Compilar todos los archivos
javac Ejercicio1.java Ejercicio2.java Ejercicio3.java

# Ejecutar cada ejercicio
java Ejercicio1
java Ejercicio2
java Ejercicio3
