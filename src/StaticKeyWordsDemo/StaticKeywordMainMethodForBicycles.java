/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StaticKeyWordsDemo;

/**
 *
 * @author pc
 */
public class StaticKeywordMainMethodForBicycles
{
    public static void main(String[] args)
    {
        Bicycle bicycle = new Bicycle(50, 50);
        System.out.println();
        System.out.println("The First Details of the Bicycle");
       
        System.out.println(bicycle.toString());
        System.out.println();
   
         bicycle.SpeedUp(10);
         System.out.println("The New Speed of the Bicycle is " + bicycle.getSpeed());
         
         bicycle.applyBrake(1);
         System.out.println("The Bicycle applied the Brake with : " + bicycle.getSpeed());
         System.out.println();
         
         System.out.println("The Second Details of the Bicycle");
         Bicycle bicycle1 = new Bicycle(10,20);
         System.out.println(bicycle.toString());
         System.out.println();
         
         bicycle.SpeedUp(10);
         System.out.println("The New Speed of the Bicycle is " + bicycle.getSpeed());
         
         bicycle.applyBrake(1);
         System.out.println("The Bicycle applied the Brake with : " + bicycle.getSpeed());
         
         System.out.println();
         System.out.println(bicycle1.toString());
         System.out.println();
         System.out.println("The Total Number of Added Bicycles is :  "+ Bicycle.NumberOfBicycles);

    }
   
    
}
