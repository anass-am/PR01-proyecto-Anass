# Proyecto Calculadora Interactiva en Java

Este proyecto consiste en una aplicación de consola desarrollada en Java que permite gestionar múltiples calculadoras de forma simultánea, permitiendo realizar operaciones aritméticas básicas de manera independiente en cada una de ellas.

## 1. Descripción del Proyecto
La aplicación permite al usuario:
* Definir cuántas calculadoras desea manejar.
* Inicializar cada calculadora con valores específicos.
* Realizar operaciones de **suma, resta, multiplicación y división**.
* Gestión de errores básica (como evitar la división por cero).

## 2. Estructura del Código
El código está organizado dentro del paquete `Pr625` y se divide en dos clases principales:

* **`Calculadora.java`**: Es la clase de modelo. Contiene los atributos privados (`primerNumero` y `segundoNumero`), el constructor para inicializar los valores y los métodos (getters, setters y métodos de cálculo) que realizan las operaciones matemáticas.
* **`mainCalculadora.java`**: Es la clase controladora. Gestiona la interfaz de usuario por consola mediante dos menús concéntricos:
    * **Menú Principal**: Controla la creación del array de objetos y la selección de la calculadora con la que se quiere trabajar.
    * **Menú de Operaciones**: Gestiona las operaciones específicas del objeto `Calculadora` seleccionado.

## 3. Diagramas

### Diagrama de Clases
El siguiente diagrama muestra la relación entre la clase principal y la clase de lógica, así como sus atributos y métodos.

![Diagrama de Clases](clases%20uml.PNG)

> **Nota para el alumno:** Puedes generar esta imagen usando herramientas como Lucidchart o StarUML. La relación es de "Agregación" (mainCalculadora tiene un array de Calculadora).

### Diagrama Entidad-Relación (Base de Datos)
*Nota: Este proyecto actualmente funciona en memoria volátil (RAM) y no utiliza una base de datos persistente. Sin embargo, si se implementara una base de datos, la estructura lógica sería la siguiente:*

![Diagrama ER](diagrama%20e-r.PNG)

## 4. Manual de Usuario (Funcionamiento)

A continuación se detalla cómo utilizar el programa paso a paso:

### Paso 1: Inicializar el sistema
Al ejecutar el programa, lo primero que debemos hacer es seleccionar la **opción 1** para indicar cuántas calculadoras vamos a necesitar. Esto crea un espacio en memoria para ellas.

![Captura Pantalla 1](paso1.PNG)

*Explicación: Introducimos el número de instancias de calculadora que queremos manejar.*

### Paso 2: Configurar una calculadora
Usamos la **opción 2** para seleccionar una posición del array (por ejemplo, la 0) y asignarle los dos números con los que queremos trabajar.

![Captura Pantalla 2](paso2.PNG)

*Explicación: Se instancia el objeto `Calculadora` en la posición elegida con los valores introducidos.*

### Paso 3: Realizar operaciones
Seleccionamos la **opción 3** e indicamos qué calculadora queremos usar. Se abrirá un nuevo menú donde podemos elegir la operación aritmética deseada.

![Captura Pantalla 3](paso3.PNG)

*Explicación: El sistema llama a los métodos internos de la clase Calculadora y muestra el resultado por pantalla.*

### Paso 4: Salida segura
Para cerrar los menús, seleccionamos las opciones de "salir" (4 en el menú principal, 5 en el de operaciones) para finalizar la ejecución del programa correctamente.