package Actividades;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class ActividadFinal3 {
    static void muestraPares(int n){
        //Planteo un bucle for para recorrer 
        for(int i = 1; i <= n; i++){
            //Imprimo solo los pares
            System.out.println(i * 2);
        }
    }
    public static void main(String[] args) {
        //Creo el objeto scanner para leer los datos 
        Scanner sc = new Scanner(System.in);
        
        //Pido al usuario un número
        System.out.println("Introduce un número:");
        int n = sc.nextInt();
        
        //Llamo a la función
        muestraPares(n);
    }
}
