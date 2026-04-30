
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */

/**
 *
 * @author alumno
 */
public class Llant_Ecc {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
         Scanner scanner = new Scanner (System.in);
        double Total_p;
                
      System.out.print("Total de llantas:");
      double llanta = scanner.nextDouble();
      
      if (llanta >= 5) {
          Total_p = llanta*800;
          
      } else{
          Total_p = llanta*700;
          
          System.out.println("ingresa el total a pagar:" + Total_p);
      }
    }
    
}
