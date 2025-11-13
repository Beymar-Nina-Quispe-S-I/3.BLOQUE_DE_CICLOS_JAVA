package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_13 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int numero,
                sumaPos = 0,
                contPos = 0,
                sumaNeg = 0,
                contNeg = 0,
                contCeros = 0,
                mediaPos = 0,
                mediaNeg = 0;
        for(int i=0;i<=10;i++){
            System.out.print("Ingrese nuemro: ");
            numero = entrada.nextInt();
            if(numero == 0){
                contCeros++;
            }else if(numero > 0){
                sumaPos += numero;
                contPos++;
            }else{
                sumaNeg += numero;
                contNeg++;
            }           
        }
        if(contPos == 0){
            System.out.println("ERROR...");
        }else{
            mediaPos = sumaPos / contPos;
            System.out.println("la media de los numeros negativos es: "+mediaPos);
        }
        if(contNeg == 0){
            System.out.println("ERROR...");
        }else{
            mediaNeg = sumaNeg / contNeg;
            System.out.println("la media de los numeros negativos es: "+mediaNeg);
        }
        System.out.println("Conteo de ceros es: "+contCeros);             
    }
    
}
