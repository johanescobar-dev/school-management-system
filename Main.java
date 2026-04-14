// Archivo: SistemaEscolarPasoAPaso.java
import java.util.Scanner;

// Clase Estudiante
class Estudiante {
    private String nombre;
    private String documento;
    private double nota1;
    private double nota2;
    private double nota3;

    public Estudiante(String nombre, String documento, double nota1, double nota2, double nota3) {
        this.nombre = nombre;
        this.documento = documento;
        this.nota1 = nota1;
        this.nota2 = nota2;
        this.nota3 = nota3;
    }

    public double calcularPromedio() {
        return (nota1 + nota2 + nota3) / 3;
    }

    public void mostrarInfo() {
        System.out.println("Estudiante: " + nombre);
        System.out.println("Documento: " + documento);
        System.out.println("Notas: " + nota1 + ", " + nota2 + ", " + nota3);
    }
}

// Clase Materia
class Materia {
    private String nombre;
    private String codigo;

    public Materia(String nombre, String codigo) {
        this.nombre = nombre;
        this.codigo = codigo;
    }

    public void mostrarInfo() {
        System.out.println("Materia: " + nombre + " (" + codigo + ")");
    }
}

// Clase Registro
class Registro {
    private Estudiante estudiante;
    private Materia materia;

    public Registro(Estudiante estudiante, Materia materia) {
        this.estudiante = estudiante;
        this.materia = materia;
    }

    public double calcularPromedio() {
        return estudiante.calcularPromedio();
    }

    public void mostrarResultado() {
        estudiante.mostrarInfo();
        double promedio = calcularPromedio();
        System.out.println("Promedio: " + promedio);
        if (promedio >= 3.0) {
            System.out.println("Resultado: APROBADO");
        } else {
            System.out.println("Resultado: REPROBADO");
        }
        System.out.println("-----------------------------");
    }
}

// Clase principal
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Datos de la materia
        System.out.print("Nombre de la materia: ");
        String nombreMateria = sc.nextLine();
        System.out.print("Código de la materia: ");
        String codigoMateria = sc.nextLine();
        Materia materia = new Materia(nombreMateria, codigoMateria);

        // Número de estudiantes
        System.out.print("¿Cuántos estudiantes desea registrar?: ");
        int n = sc.nextInt();
        sc.nextLine(); // limpiar buffer

        System.out.println("\n=== REPORTE DE NOTAS ===");
        materia.mostrarInfo();
        System.out.println("-----------------------------");

        // Ciclo más sencillo
        for (int i = 1; i <= n; i++) {
            System.out.println("\n--- Estudiante " + i + " ---");

            System.out.print("Nombre: ");
            String nombre = sc.nextLine();

            System.out.print("Documento: ");
            String documento = sc.nextLine();

            System.out.print("Nota 1: ");
            double nota1 = sc.nextDouble();

            System.out.print("Nota 2: ");
            double nota2 = sc.nextDouble();

            System.out.print("Nota 3: ");
            double nota3 = sc.nextDouble();
            sc.nextLine(); // limpiar buffer

            Registro reg = new Registro(new Estudiante(nombre, documento, nota1, nota2, nota3), materia);

            reg.mostrarResultado();
        }

        sc.close();
    }
}

