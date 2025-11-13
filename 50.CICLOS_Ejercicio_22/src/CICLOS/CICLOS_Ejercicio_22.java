package CICLOS;

import java.util.Scanner;

public class CICLOS_Ejercicio_22 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int nota ;
        boolean suspenso = true;
        for(int i=0;i<5;i++){
            do{
                System.out.print((i+1)+". Ingrese nota: ");
                nota = entrada.nextInt();
            }while(nota < 0 || nota > 10);
            if(nota > 0 && nota < 3){
                suspenso = true;
            }else{
                suspenso = false;
            }   
        } if(suspenso == true){
                System.out.println("Si hay alumnos en suspenso...");
            }else{
                System.out.println("No hay alumnos en suspensos...");
            }
    }
    
}
