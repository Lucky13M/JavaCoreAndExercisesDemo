/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newprojectplan;
import java.util.Scanner;


/**
 *
 * @author pc
 */
public class BoilingAndFreezing {

    public static void main(String[] args)
    {
        System.out.println("Please give in the temperarure");
        
        Scanner sc = new Scanner(System.in);
        int temp = sc.nextInt();
       
        if(temp >= 100)
        {
            System.out.println("The water is Boiling");
        }
        
        if(temp <= 0)
         {
            System.out.println("The water is Freezing");
         }
         
        if(temp > 0 && temp < 100)
         {
            System.out.println("The water is Normal");
         }
    }
}
