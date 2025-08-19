package Ejercicio3;

import java.util.Scanner;

public class calculadora {

    public static void calcular(){
        Scanner scanner = new Scanner(System.in);

            System.out.println("------CALCULADORA CIENTIFICA----");
            System.out.println("Ingrese la opcion que necesite" +
                    "\n1.Sumar" +
                    "\n2.Restar" +
                    "\n3.Multiplicar" +
                    "\n4.Dividir" +
                    "\n5.Potencia" +
                    "\n6.Porcentaje" +
                    "\n7.Raiz Cuadrada" +
                    "\n8.Salir");
            int opcion = 0;
            if (scanner.hasNextInt()) {
                opcion = scanner.nextInt();
            } else {
                System.out.println("Debes escribir un numero entero");
            }


            switch (opcion) {
                case 1:
                    System.out.println("Ingrese dos números para sumar:");
                    if (scanner.hasNextDouble()) {
                        double num1 = scanner.nextDouble();
                        double num2 = scanner.nextDouble();
                        System.out.println("La suma de los numeros es: " + num1 + num2);

                    } else {
                        System.out.println("Debes escribir un numero entero");
                    }

                    break;
                case 2:
                    System.out.println("Ingrese dos números para restar:");
                    if (scanner.hasNextDouble()) {
                        double num1 = scanner.nextDouble();
                        double num2 = scanner.nextDouble();
                        System.out.println("Resultado: " + (num1 - num2));
                    } else {
                        System.out.println("Debes escribir un numero entero");
                    }
                    break;
                case 3:
                    System.out.println("Ingrese dos números para multiplicar:");
                    if (scanner.hasNextDouble()) {
                        double num1 = scanner.nextDouble();
                        double num2 = scanner.nextDouble();
                        System.out.println("Resultado: " + (num1 * num2));
                    } else {
                        System.out.println("Debes escribir un numero entero");
                    }
                    break;
                case 4:
                    System.out.println("Ingrese dos números para dividir:");
                    if (scanner.hasNextDouble()) {
                        double num1 = scanner.nextDouble();
                        double num2 = scanner.nextDouble();
                        if (num2 != 0) {
                            System.out.println("Resultado: " + (num1 / num2));
                        } else {
                            System.out.println("No se puede dividir por 0");
                        }
                    } else {
                        System.out.println("Debes escribir un numero entero");
                    }

                    break;
                case 5:
                    System.out.println("Ingrese la base y el exponente:");
                    if (scanner.hasNextDouble()) {
                        double base = scanner.nextDouble();
                        double exponente = scanner.nextDouble();
                        System.out.println("Resultado: " + Math.pow(base, exponente));
                    } else {
                        System.out.println("Debes escribir un numero entero");
                    }
                    break;
                case 6:
                    System.out.println("Ingrese el número y el porcentaje:");
                    if (scanner.hasNextDouble()) {
                        double numero = scanner.nextDouble();
                        double porcentaje = scanner.nextDouble();
                        System.out.println("Resultado: " + (numero * porcentaje / 100));
                    } else {
                        System.out.println("Debes escribir un numero entero");
                    }
                    break;
                case 7:
                    System.out.println("Ingrese un número para calcular su raíz cuadrada:");
                    if (scanner.hasNextDouble()) {
                        double numero = scanner.nextDouble();

                        if (numero >= 0) {
                            System.out.println("Resultado: " + Math.sqrt(numero));
                        } else {
                            System.out.println("Error: No se puede calcular la raíz cuadrada de un número negativo.");
                        }
                    } else {
                        System.out.println("Error: La entrada no es un número válido.");
                        scanner.next();
                    }
                    break;
                case 8:
                    System.exit(0);
                default:
                    System.out.println("Opción no válida.");
            }


        scanner.close();

    }
}
