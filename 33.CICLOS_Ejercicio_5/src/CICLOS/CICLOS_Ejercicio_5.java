package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_5 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero, aleratorio, cont = 0;
        
        aleratorio = (int)(Math.random()*100);//hacemos que sea un rango de 0 a 100
        System.out.println("Numero aleratorio: "+aleratorio);
        do{
            System.out.print("Ingrese un numero: ");
            numero = entrada.nextInt();
            if(aleratorio > numero){
                System.out.println("Digite mayor...");
               
            }else{
                System.out.println("Digite menor...");  
            }
            cont++;
         
        }while(numero != aleratorio);
        System.out.println("El numero de intentos en adivinar el numero es: "+cont);
    }
    
}
