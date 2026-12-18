package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad4 {
    static void calculo(double radio, double altura, int n) {
        //Calculo la generatriz
        double generatriz = Math.sqrt((Math.pow(radio, 2)) + (Math.pow(altura, 2)));
        
        if (n == 1) {
            //Calculo y muestro el área lateral
            double areaLateral = Math.PI * radio * generatriz;
            //Redondeo el resultado a dos decimales
            areaLateral = Math.round(areaLateral * 100.0) / 100.0;
            System.out.println("El área lateral es: "+areaLateral);
        } else if (n == 2) {
            // Calculo y muestro el área total
            double area = Math.PI * radio * (generatriz + radio);
            //Redondeo el resultado a dos decimales
            area = Math.round(area * 100.0) / 100.0;
            System.out.println("El resultado del área total es: " + area);
        } else if (n == 3) {
            // Calculo y muestro el volumen
            double volumen = (Math.PI * Math.pow(radio, 2) * altura) / 3;
            //Redondeo el resultado a dos decimales
            volumen = Math.round(volumen * 100.0) / 100.0;
            System.out.println("El resultado del volumen es: " + volumen);
        }else{
            System.out.println("Opción no válida.");
        }
    }
    public static void main(String[] args) {
        // Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Muestro un mensaje inicial
        System.out.println("CALCULO DE UN CONO");
        System.out.println("------------------");
        
        // Pido al usuario el radio y la altura
        System.out.println("Introduce el radio:");
        double radio = sc.nextDouble();
        System.out.println("Introduce la altura:");
        double altura = sc.nextDouble();
        
        // Pregunto al usuario qué quiere hacer
        System.out.println("¿Qué deseas calcular?");
        System.out.println("1. Área lateral");
        System.out.println("2. Área total");
        System.out.println("3. Volumen");
        
        System.out.println("Selecciona una opción: ");
        int n = sc.nextInt();
        
        // Llamo a la función pasándole los datos necesarios
        calculo(radio, altura, n);
    }
}