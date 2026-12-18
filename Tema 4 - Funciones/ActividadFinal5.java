package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal5 {
    static int diferenciaMin(int hora1, int minuto1, int hora2, int minuto2){
        //Creo las variables necesarias para guardar los datos
        int minutos1;
        int minutos2;
        int diferenciaMinutos;
        
        //Primero calculo el total de minutos de cada instante
        //Instante 1
        minutos1 = (hora1 * 60) + minuto1;
        //Instante2
        minutos2 = (hora2 * 60) + minuto2;
        
        //Calculo cual es la diferencia de los minutos
        diferenciaMinutos = minutos1 - minutos2;
        //Si la diferencia da negativo la paso a positivo
        if(diferenciaMinutos < 0){
            diferenciaMinutos = -diferenciaMinutos;
        }
        
        return diferenciaMinutos;
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario las horas y minutos de los dos instantes
        System.out.println("Introduzca las horas del primer instante:");
        int hora1 = sc.nextInt();
        System.out.println("Introduzca los minutos del primer instante:");
        int minuto1 = sc.nextInt();
        System.out.println("Introduzca las horas del segundo instante:");
        int hora2 = sc.nextInt();
        System.out.println("Introduzca los minutos del segundo instante:");
        int minuto2 = sc.nextInt();
        
        //Llamo a la función y muestro el resultado en pantalla
        System.out.println("La diferencia de minutos entre los dos instantes es: " + diferenciaMin(hora1, minuto1, hora2, minuto2));
    }
}
