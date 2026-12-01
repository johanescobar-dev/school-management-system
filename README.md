# School Management System

![Java](https://img.shields.io/badge/Java-ED8B00?style=flat-square&logo=openjdk&logoColor=white) ![POO](https://img.shields.io/badge/Paradigma-POO-blue?style=flat-square) ![CLI](https://img.shields.io/badge/Interfaz-CLI-555555?style=flat-square)

Aplicación académica de consola para registrar estudiantes y calcular sus calificaciones en una materia. Implementada en Java sin dependencias externas, con el objetivo de practicar programación orientada a objetos y estructuras de control.

## Funcionalidades

- Captura del nombre y código de una materia por ejecución.
- Registro del nombre, documento y tres notas de cada estudiante.
- Cálculo del promedio aritmético de las tres notas.
- Clasificación del resultado: aprobado si el promedio es mayor o igual a 3.0; reprobado en caso contrario.
- Reporte individual de resultados en consola.

## Tecnologías

| Tecnología | Uso |
| --- | --- |
| Java | Lógica de la aplicación |
| `java.util.Scanner` | Lectura de entradas desde consola |
| JDK | Compilación y ejecución |
| Git | Control de versiones |

## Diseño orientado a objetos

Las cuatro clases se encuentran en `Main.java`, sin paquetes personalizados. Los atributos de las clases de dominio son privados y se inicializan mediante constructores.

```mermaid
classDiagram
    class Main {
        +main(String[] args) void
    }
    class Estudiante {
        -String nombre
        -String documento
        -double nota1
        -double nota2
        -double nota3
        +calcularPromedio() double
        +mostrarInfo() void
    }
    class Materia {
        -String nombre
        -String codigo
        +mostrarInfo() void
    }
    class Registro {
        -Estudiante estudiante
        -Materia materia
        +calcularPromedio() double
        +mostrarResultado() void
    }
    Main ..> Estudiante : crea
    Main ..> Materia : crea
    Main ..> Registro : crea
    Registro --> Estudiante : referencia
    Registro --> Materia : referencia
```

- **Main:** coordina la lectura de datos y el ciclo de estudiantes.
- **Estudiante:** encapsula los datos personales y las notas; calcula el promedio.
- **Materia:** representa la asignatura y muestra su información.
- **Registro:** relaciona estudiante y materia, delega el cálculo del promedio y presenta el resultado. La materia se conserva como referencia, aunque no se utiliza directamente al mostrar el resultado individual.

El diseño demuestra encapsulación, constructores, asociación entre objetos y delegación de responsabilidades. No implementa una jerarquía de herencia propia.

## Estructura del repositorio

```text
school-management-system/
├── Main.java    # Punto de entrada y clases del dominio
├── .gitignore   # Exclusiones de compilación e IDE
└── README.md    # Documentación
```

## Instalación y ejecución

### Requisitos

- JDK instalado y disponible en PATH (verificado con OpenJDK 21).
- Git, si se desea clonar el repositorio.

```bash
git clone https://github.com/johanescobar-dev/school-management-system.git
cd school-management-system
javac -encoding UTF-8 Main.java
java Main
```

Si ya se dispone del código, basta con ejecutar los dos últimos comandos desde su carpeta. En caso de problemas con tildes, comprobar la codificación UTF-8 de la terminal. El archivo ejecutable de entrada es `Main.java`, independientemente del nombre mencionado en su comentario inicial.

## Ejemplo de resultado

Ejemplo con datos ficticios y notas 3, 4 y 5:

```text
Estudiante: Estudiante A
Documento: 001
Notas: 3.0, 4.0, 5.0
Promedio: 4.0
Resultado: APROBADO
-----------------------------
```

## Verificación

Se compiló el código original con OpenJDK 21 y se realizaron pruebas manuales mediante entradas de consola:

| Caso | Promedio | Resultado observado |
| --- | --- | --- |
| Notas 3, 3, 3 | 3.0 | APROBADO |
| Notas 2, 2, 2 | 2.0 | REPROBADO |
| Notas 6, 6, 6 | 6.0 | APROBADO (sin validación de rango) |

El repositorio no contiene una suite de pruebas automatizadas.

## Alcance y limitaciones

El proyecto es un ejercicio académico, no un sistema escolar integral. Procesa una materia por ejecución y muestra los resultados a medida que se ingresan los estudiantes. No guarda los registros de forma permanente, no valida el rango de las notas ni controla entradas no numéricas, y no incorpora autenticación, interfaz gráfica o base de datos. Se recomienda usar datos ficticios durante las demostraciones.

## Mejoras futuras

- Validar notas según la escala académica definida y controlar entradas inválidas.
- Separar las clases en archivos y paquetes independientes.
- Almacenar registros en colecciones para generar reportes consolidados.
- Incorporar múltiples materias y persistencia de datos.
- Añadir pruebas unitarias para el cálculo y los límites de aprobación.

## Autor

[Johan Escobar — GitHub](https://github.com/johanescobar-dev)

Proyecto de aprendizaje de Java y programación orientada a objetos.

## Licencia

El código fuente proporcionado no incluye un archivo de licencia. No se presupone una licencia de código abierto.
