package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal1 {
    static void calculo(double radio){
        //Inicializo y calculo la variable de la superficie
        double superficie = 4 * Math.PI * Math.pow(radio, 2);
        //Muestro por pantalla el resultado de la superficie
        System.out.println("La superficie es de: " + superficie);
        
        //Inicializo y calculo la variable del volumen
        double volumen = ((4 * Math.PI) / 3) * Math.pow(radio, 3);
        //Muestro por pantalla el resultado
        System.out.println("El volumen es de: " + volumen);
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario el radio
        System.out.println("Introduce el radio de la esfera: ");
        double radio = sc.nextDouble();
        
        //Llamo a la función
        calculo(radio);
    }
}
