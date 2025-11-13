package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_10 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num , suma = 0;
        for(int i=0; i<10; i++){
            System.out.print((i+1)+". Ingrese numero: ");
            num = entrada.nextInt();
            suma += num;
        }
        System.out.println("La suma es: "+suma);
    }   
}
