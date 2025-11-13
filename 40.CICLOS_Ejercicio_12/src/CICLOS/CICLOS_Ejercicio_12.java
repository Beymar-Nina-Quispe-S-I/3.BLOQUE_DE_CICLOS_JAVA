package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_12 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int num;
        long factorial = 1;
        System.out.print("Ingrese numero: ");
        num = entrada.nextInt();
        for(int i=1; num >= i ;i++){
            factorial *= i;
        }
        System.out.println("El factorial de N es: "+factorial);
    }
    
}
