package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal7 {  
    //Función auxiliar para calcular la suma de los divisores propios de un número
    static int sumaDivisoresPropios(int num){
        int suma = 0;

        //Recorro desde 1 hasta num - 1
        for (int i = 1; i < num; i++){
            if (num % i == 0){
                suma += i;
            }
        }
        return suma;
    }

    //Función que decide si dos números enteros positivos son amigos
    static boolean sonAmigos(int a, int b){
        boolean amigos = false;

        //Comprobo que la suma de divisores propios de a sea b y viceversa
        if (sumaDivisoresPropios(a) == b && sumaDivisoresPropios(b) == a){
            amigos = true;
        }

        return amigos;
    }

    public static void main(String[] args){
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);

        //Pido al usuario que introduzca los datos
        System.out.print("Introduce el primer número entero positivo: ");
        int num1 = sc.nextInt();
        System.out.print("Introduce el segundo número entero positivo: ");
        int num2 = sc.nextInt();

        //Determino si los dos números son amigos o no y lo muestro por pantalla
        if (sonAmigos(num1, num2)){
            System.out.println(num1 + " y " + num2 + " son números amigos.");
        } else{
            System.out.println(num1 + " y " + num2 + " NO son números amigos.");
        }
    }
}