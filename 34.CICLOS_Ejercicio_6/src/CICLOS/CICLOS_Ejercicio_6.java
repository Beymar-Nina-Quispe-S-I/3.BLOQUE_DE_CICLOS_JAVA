package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_6 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, suma = 0;
        do{
            System.out.print("Ingrese numero: ");
            numero = entrada.nextInt();
            suma += numero;
        }while(numero != 0);
        System.out.println("La suma de los  numeros digitados es: "+suma);
    }
    
}
