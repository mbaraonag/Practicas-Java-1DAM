package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal4 {
    static int segundos(int dias, int horas, int minutos){
        //Creo las variables para guardar los segundos
        int segDias = 0;
        int segHoras = 0;
        int segMin = 0;
        int segTotales = 0;
        
        //Calculo los segundos de los días
        segDias = ((dias * 24) * 60) * 60;
        
        //Calculo los segundos de las horas
        segHoras = (horas * 60) * 60;
        
        //Calculo los segundos de los minutos 
        segMin = minutos * 60;
        
        //Calculo los segundos totales
        segTotales = segDias + segHoras + segMin;
        
        //Devuelvo el resultado
        return segTotales;
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario los días, horas y minutos 
        System.out.println("Introduzca los días:");
        int dias = sc.nextInt();
        System.out.println("Introduzca las horas:");
        int horas = sc.nextInt();
        System.out.println("Introduzca los minutos:");
        int minutos = sc.nextInt();
        
        //Llamo a la función
        System.out.println("Los segundos totales son: " + segundos(dias, horas, minutos));
    }
}
