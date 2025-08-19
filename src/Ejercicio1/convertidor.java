package Ejercicio1;

import java.util.Scanner;

public class convertidor {

    public static void convertirCentimetos(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de metros a convertir: ");
        double metros = scanner.nextDouble();
        double centimetros = metros * 100;
        System.out.println(metros + " metros son " + centimetros + " centimetros.");
    }

    public static void kilogramosALibras(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la cantidad de kilogramos a convertir: ");
        double kilogramos = scanner.nextDouble();
        double libras = kilogramos * 2.20462;
        System.out.println(kilogramos + " kilogramos son " + libras + " libras.");
    }

    public static void celciusAFahrenheit(){
        Scanner scanner = new Scanner(System.in);
        System.out.println("Ingrese la temperatura en grados Celsius a convertir: ");
        double celsius = scanner.nextDouble();
        double fahrenheit = (celsius * 9/5) + 32;
        System.out.println(celsius + " grados Celsius son " + fahrenheit + " grados Fahrenheit.");
    }
}
