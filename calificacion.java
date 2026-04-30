
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author alumno
 */
public class calificacion {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
       Scanner scanner = new Scanner(System.in);
       double calif;
       double sum= 0;
       double media;
       double cal_b =9999;
      
       
       for(int n=1; n<= 10; n++){
        
        System.out.print("Teclee la calificacion:");
        calif= scanner.nextDouble();
       
       media= sum + calif;
       
      if (cal_b < media){
           
      
           cal_b= calif;
       
      }
    }
    media = sum/10;

    System.out.println("la media es:" + media);
    
    System.out.println("calificacion mas baja es:" + cal_b);
     
    
    }
}