package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Actividad7 {
    static int calculadora(int opcion, int n1, int n2){
        //Inicializo la variable del resultado
        int resul = 0;
        //Planteo un switch segun la opcion que a elejido el usuario
        switch(opcion){
            
            case 1 ->{
               //Calculo la suma
               resul = n1 + n2;
            }
            case 2 ->{
                //Calculo la resta
                resul = n1 - n2;
            }
            case 3 ->{
                //Calculo la multiplicación
                resul = n1 * n2;
            }
            case 4 ->{
               // Compruebo que no se divida entre 0 antes de calcular
                if (n2 != 0) {
                    //Calculo la division
                    resul = n1 / n2;
                } else {
                    System.out.println("Error: No se puede dividir entre cero.");
                }
            }
            default -> {
                //Muestro un mensaje de error
                System.out.println("¡¡¡No existe esta opcion!!!");
            }
        }
        //Devuelvo el resultado
        return resul;
    }
    public static void main(String[] args) {
        
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario que introduzca los dos números
        System.out.println("Introduzca el primer número:");
        int n1 = sc.nextInt();
        System.out.println("Introduzca el segundo número:");
        int n2 = sc.nextInt();
        
        //Muestro el "menu" de la calculadora
        System.out.println("--- CALCULADORA ---");
        System.out.println("1. Suma");
        System.out.println("2. Resta");
        System.out.println("3. Multiplicación");
        System.out.println("4. División");
        
        //Pido al usuario que quiere hacer
        System.out.println("Selecciona una operación");
        int opcion = sc.nextInt();
        
        //Llamo a la funcion para que calcule y me de el resultado
        int resultado = calculadora(opcion, n1, n2);
        //Muestro por pantalla el resultado
        System.out.println("El resultado es: " + resultado);

    }
}