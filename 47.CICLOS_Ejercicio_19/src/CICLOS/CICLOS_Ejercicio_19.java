package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_19 {

    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int nota, aprobados = 0, condicionados = 0, suspensos = 0;
        for(int i=0; i<6;i++){
            do{
                System.out.print((i+1)+". Ingrese nota no mayor de 10: ");
                nota = entrada.nextInt();
            }while(nota < 0 || nota > 10 );
            if(nota == 4 ){
                condicionados++;
            }else if(nota == 5){
                aprobados++;
            }else{
                suspensos++;
            }
        }
        System.out.println("Numero de aprobados: "+aprobados);
        System.out.println("Numero de suspensos: "+suspensos);
        System.out.println("NUmero de condicionados: "+condicionados);
    }
    
}
