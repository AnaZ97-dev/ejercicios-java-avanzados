# Ejercicios Avanzados de Java (Arrays, Regex y Matrices)

Proyecto que evalúa la manipulación de tipos avanzados de datos: arrays, cadenas y expresiones regulares.

## 🛠️ Tecnologías y Herramientas
*   **Lenguaje:** Java (JDK 17)
*   **Entorno:** Consola de texto
*   **Librerías:** java.util.Scanner, java.util.regex.Pattern, java.util.regex.Matcher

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
*   **Conceptos:** Pattern, Matcher, expresiones regulares.
*   **Descripción:** Utiliza regex para encontrar identificadores válidos (formato EMP-XXX + letra A-M) en una cadena de texto.
*   **Ejemplo de ejecución:**

Identificador 1: EMP-204A
Identificador 2: EMP-910D
Identificador 3: EMP-712M
Total validos: 3


### 3. Detector de Picos de Calor en un Invernadero (Matrices)
*   **Conceptos:** Matrices bidimensionales, números aleatorios, lógica de vecinos.
*   **Descripción:** Rellena una matriz 5x5 con temperaturas aleatorias y marca alertas en una segunda matriz cuando una celda supera los 30 grados y es mayor que su vecino superior.
*   **Ejemplo de ejecución:**

Matriz Temperaturas:
22 35 18 31 29
19 38 33 25 34
28 21 36 39 20
32 29 17 31 35
24 33 30 28 37

Matriz Alertas:
- - - - -
- A A - A
- - A A -
A - - - A
- A - - A

Total de alertas detectadas: 8


## 🚀 Cómo compilar y ejecutar
Al tratarse de archivos .java independientes, puedes compilarlos y ejecutarlos desde la terminal:

javac Ejercicio1.java Ejercicio2.java Ejercicio3.java
java Ejercicio1
java Ejercicio2
java Ejercicio3


También puedes abrirlos en cualquier IDE (NetBeans, IntelliJ, Eclipse) creando un proyecto nuevo y copiando los archivos dentro de la carpeta src.

## 📁 Estructura del repositorio

├── Ejercicio1.java
├── Ejercicio2.java
├── Ejercicio3.java
└── README.md
