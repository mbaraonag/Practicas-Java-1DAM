package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal2 {
    static double distancia(double x1, double y1, double x2, double y2){
        //Inicio la variable del resultado y la calculo la distancia euclídea
        double resultado = Math.sqrt(Math.pow((x1 - x2), 2) + Math.pow((x2 - y2), 2));
        //Devuelvo el resultado
        return resultado;
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario que introduzca todos los datos
        System.out.println("Introduce x1:");
        double x1 = sc.nextDouble();
        System.out.println("Introduce y1:");
        double y1 = sc.nextDouble();
        System.out.println("Introduce x2:");
        double x2 = sc.nextDouble();
        System.out.println("Introduce y2:");
        double y2 = sc.nextDouble();
        
        //Muestro por pantalla el resultado llamando a la función
        System.out.println("La distancia euclídea es: " + distancia(x1, y1, x2, y2));
    }
}
