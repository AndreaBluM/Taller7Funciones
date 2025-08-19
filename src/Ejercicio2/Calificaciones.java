package Ejercicio2;


import java.util.Scanner;

public class Calificaciones {
    public static double promedio(double c1, double c2, double c3) {
        return (c1 + c2 + c3) / 3;
    }
    public static char calificacion(double promedio){
        if (promedio >= 90) {
            return 'A';
        } else if (promedio >= 80) {
            return 'B';
        } else if (promedio >= 70) {
            return 'C';
        } else if (promedio >= 60) {
            return 'D';
        } else {
            return 'F';
        }
    }
    public static String estado(char calificacion) {
        if (calificacion == 'A' || calificacion == 'B' || calificacion == 'C') {
            return "APROBADO";
        } else {
            return "REPROBADO";
        }
    }
    public static void reporte(){
        Scanner scanner = new Scanner(System.in);

        System.out.println("Apellido del estudiante: ");
        String apellido= scanner.nextLine().toUpperCase();

        System.out.println("Nombre del estudiante: ");
        String nombre= scanner.nextLine().toLowerCase();

        System.out.println("Ingrese el usuario del estudiante (apellido.nombre): ");
        String usuario= scanner.nextLine().toLowerCase();

        System.out.println("Ingrese la primera nota: ");
        double c1 = scanner.nextDouble();

        System.out.println("Ingrese la segunda nota: ");
        double c2 = scanner.nextDouble();

        System.out.println("Ingrese la tercera nota: ");
        double c3 = scanner.nextDouble();

        double promedio = promedio(c1, c2, c3);
        char calificacion = calificacion(promedio);
        String estado = estado(calificacion);

        System.out.println(" === REPORTE DE ESTUDIANTE ===");
        System.out.println("Estudiante: " + apellido + ", " + nombre);
        System.out.println("Usuario: " + usuario);
        System.out.println("Calificaciones: " + c1 + ", " + c2 + ", " + c3);
        System.out.println("Promedio: " + promedio);
        System.out.println("Calificación: " + calificacion);
        System.out.println("Estado: " + estado);

    }
}
