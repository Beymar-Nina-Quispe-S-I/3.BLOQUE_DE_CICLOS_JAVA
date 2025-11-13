package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_21 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero = 0;
        boolean hayNegativos = false;
        for(int i=0;i<10;i++){
            System.out.print((i+1)+". Ingrese numero: ");
            numero = entrada.nextInt();
            if(numero < 0){
                hayNegativos = true;
            }
        }if(hayNegativos == true){
                System.out.println("Si existe numeros negativos...");
            }else{
                System.out.println("No existen numeros negativos...");
                }
    }
    
}
