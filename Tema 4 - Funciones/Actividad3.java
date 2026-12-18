package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad3 {
   static void calculo(double radio, double altura, int n) {
        if (n == 1) {
            // Calculo y muestro el volumen
            double volumen = Math.PI * (radio * radio) * altura;
            System.out.println("El resultado del volumen es: " + volumen);
        } else if (n == 2) {
            // Calculo y muestro el área (2 * PI * r * (r + h))
            double area = 2 * Math.PI * radio * (radio + altura);
            System.out.println("El resultado del área es: " + area);
        } else {
            System.out.println("Opción no válida.");
        }
    }

    public static void main(String[] args) {
        // Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        // Pido al usuario el radio y la altura
        System.out.println("Introduce el radio:");
        double radio = sc.nextDouble();
        System.out.println("Introduce la altura:");
        double altura = sc.nextDouble();
        
        // Pregunto al usuario qué quiere hacer
        System.out.println("¿Qué deseas calcular?");
        System.out.println("1. Volumen");
        System.out.println("2. Área");
        
        System.out.println("Selecciona una opción: ");
        int n = sc.nextInt();
        
        // Llamo a la función pasándole los datos necesarios
        calculo(radio, altura, n);
    }
}