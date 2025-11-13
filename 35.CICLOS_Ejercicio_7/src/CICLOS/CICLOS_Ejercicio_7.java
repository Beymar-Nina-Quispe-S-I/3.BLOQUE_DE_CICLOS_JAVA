package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_7 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, elemento = 0, suma = 0, promedio = 0;
        System.out.print("Ingrese numero: ");
        numero = entrada.nextInt();
        while(numero >= 0){
            suma += numero;
            elemento++;
            System.out.print("Ingrese otro numero: ");
            numero = entrada.nextInt();  
        }
        if(numero == 0){
            System.out.println("Error no divisible...");
        }else{
            promedio = suma / elemento;
        }
        System.out.println("promedio: "+promedio);
    }
    
}
