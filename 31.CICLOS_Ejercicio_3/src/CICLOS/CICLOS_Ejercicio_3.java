package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_3 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in); 
        int numero;
        System.out.print("Ingrese numero: ");
        numero = entrada.nextInt();
        while(numero != 0){
            if(numero%2 == 0){
                System.out.println("el nuemro es par: "+numero);  
            }else{
                System.out.println("el nuemro es impar: "+numero);
            }    
            System.out.print("Ingrese otro numero: ");
            numero = entrada.nextInt();
        }
    }
    
}
