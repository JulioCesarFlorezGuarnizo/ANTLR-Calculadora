# Calculadora con ANTLR4 en Java

## Descripción

Este proyecto implementa una calculadora básica utilizando **ANTLR4** como generador de analizadores léxicos y sintácticos, y **Java** como lenguaje objetivo.

La implementación está basada en el ejemplo presentado en el capítulo 4 del libro de ANTLR, donde se construye un intérprete capaz de evaluar expresiones aritméticas y manejar variables.

El sistema permite:

* Evaluar expresiones matemáticas
* Definir variables
* Reutilizar valores almacenados
* Leer instrucciones desde un archivo de texto

---

## Objetivo

Desarrollar un intérprete sencillo que procese expresiones aritméticas utilizando técnicas de análisis léxico y sintáctico, aplicando el patrón **Visitor** para la evaluación semántica.

---

## Tecnologías utilizadas

* ANTLR 4.13.2
* Java (OpenJDK 25)
* macOS (Apple Silicon)
* Terminal (CLI)
* Homebrew

---

## Requisitos

Antes de ejecutar el proyecto, se debe tener instalado:

### 1. Java

Verificar instalación:

```bash
java -version
```

---

### 2. ANTLR4

Instalación con Homebrew:

```bash
brew install antlr
```

Verificar:

```bash
antlr4
grun
```

---

### 3. Configuración de entorno

Se recomienda tener definidos los alias:

```bash
alias antlr4='java -jar /opt/homebrew/Cellar/antlr/4.13.2/antlr-4.13.2-complete.jar'
alias grun='java org.antlr.v4.gui.TestRig'
```

---

## Estructura del proyecto

```text
CalculadoraANTLR/
│
├── Calc.g4                 # Gramática ANTLR
├── CalcLexer.java          # Lexer generado
├── CalcParser.java         # Parser generado
├── CalcBaseVisitor.java    # Visitor base
├── CalcVisitor.java        # Interface Visitor
├── EvalVisitor.java        # Implementación del visitor
├── Main.java               # Programa principal
├── entrada.txt             # Archivo de entrada
```

---

## Funcionamiento general

El sistema sigue las siguientes etapas:

1. **Lectura de entrada**

   * Se lee un archivo `entrada.txt` que contiene las instrucciones.

2. **Análisis léxico**

   * El `Lexer` convierte el texto en tokens.

3. **Análisis sintáctico**

   * El `Parser` valida la estructura según la gramática.

4. **Construcción del árbol de parseo**

   * Se genera un árbol sintáctico (Parse Tree).

5. **Evaluación**

   * Se recorre el árbol con un **Visitor** para calcular resultados.

---

## Gramática (Calc.g4)

Define la sintaxis del lenguaje:

* Expresiones aritméticas
* Variables
* Asignaciones
* Precedencia de operadores

Ejemplo simplificado:

```antlr
grammar Calc;

prog:   stat+ ;

stat
    : expr NEWLINE                # printExpr
    | ID '=' expr NEWLINE         # assign
    | NEWLINE                     # blank
    ;

expr
    : expr op=('*'|'/') expr      # MulDiv
    | expr op=('+'|'-') expr      # AddSub
    | INT                         # int
    | ID                          # id
    | '(' expr ')'                # parens
    ;

MUL : '*';
DIV : '/';
ADD : '+';
SUB : '-';
ID  : [a-zA-Z]+;
INT : [0-9]+;
NEWLINE:'\r'? '\n';
WS  : [ \t]+ -> skip;
```

---

## Lógica de evaluación (EvalVisitor.java)

Se utiliza el patrón **Visitor** para recorrer el árbol y evaluar las expresiones.

### Características:

* Uso de un `Map<String, Integer>` para almacenar variables
* Evaluación recursiva de expresiones
* Manejo de operadores aritméticos
* Impresión de resultados

Ejemplo:

```java
Map<String, Integer> memory = new HashMap<>();
```

Asignación:

```java
memory.put(id, value);
```

Evaluación:

```java
return left + right;
```

---

## Ejecución del programa

### 1. Generar código ANTLR

```bash
antlr4 -visitor Calc.g4
```

---

### 2. Compilar

```bash
javac *.java
```

---

### 3. Ejecutar

```bash
java Main
```

---

## Archivo de entrada

El archivo `entrada.txt` contiene las instrucciones a evaluar.

### Ejemplo:

```text
a = 5
b = 3
a + b
2 + 5
10 * 2
```

---

## Salida esperada

```text
8
7
20
```

---

## Características del lenguaje

El intérprete soporta:

* Suma (`+`)
* Resta (`-`)
* Multiplicación (`*`)
* División (`/`)
* Paréntesis
* Variables
* Asignaciones

---

## Precedencia de operadores

1. Paréntesis
2. Multiplicación / División
3. Suma / Resta

---

## Ejemplo avanzado

Entrada:

```text
a = 10
b = 5
a + b
a * b
(a + b) * 2
```

Salida:

```text
15
50
30
```

---

## Relación con el libro

Este proyecto es una implementación directa del ejemplo de calculadora descrito en el **Capítulo 4 de ANTLR**, donde se introduce:

* Construcción de gramáticas
* Generación de parsers
* Uso del patrón Visitor
* Evaluación de árboles sintácticos

Se realizaron adaptaciones para:

* Lectura desde archivo
* Uso de Java moderno
* Organización modular del código

---

## Problemas comunes

### Error: cannot find symbol

Causa:

* Nombres incorrectos de clases generadas

Solución:

* Verificar que coincidan con el nombre de la gramática (`Calc.g4`)

---

### Error: imports después de la clase

Causa:

* Estructura incorrecta del archivo Java

Solución:

* Los `import` deben ir al inicio

---

### No imprime resultados

Causa:

* Falta implementación de `visitPrintExpr`

---

## Conclusión

Este proyecto demuestra la construcción de un intérprete básico utilizando ANTLR4, aplicando conceptos de análisis léxico, sintáctico y evaluación semántica mediante el patrón Visitor.

Permite comprender cómo se procesan lenguajes formales y cómo se puede construir un lenguaje propio de manera estructurada.

---

## Autor

Proyecto académico desarrollado como práctica de procesamiento de lenguajes.
