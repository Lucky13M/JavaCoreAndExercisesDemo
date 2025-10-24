/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalculatorApplicationProjectDemo;

import java.util.*;

/**
 *
 * @author pc
 */
public class ReadInput 
{
    public static String read()
    {
        
        Scanner scanner = new Scanner(System.in);
            
        System.out.println("Enter the number/s, To perfom +/*- Operations on this Calculator");
            
        String inputLine = scanner.nextLine();
        
        scanner.close();
        
        return inputLine;
    }
   
}
