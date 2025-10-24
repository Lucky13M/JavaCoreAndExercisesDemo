/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalculatorApplicationProjectDemo;

import java.util.*;
import java.lang.Double;

/**
 *
 * @author pc
 */
public class MainApp
{
    public static void main(String[] args)
    {
        /*
        final String inputExp = ReadInput.read();
        
        Queue<String> numbers;
        Queue<String> operations;
        
        String numbersArr[] = inputExp.split("[-+/*]");
        String operArr[] = inputExp.split("[0-9] +");
        
        numbers = new LinkedList<>(Arrays.asList(numbersArr));
        operations = new LinkedList<>(Arrays.asList(operArr));
        
        Double res = Double.valueOf(numbers.poll());
             
        if(!numbers.isEmpty())
        {
            
            String opr = operations.poll();
            
            final Operate operate; // = new Operate(operations) {};
            
            switch(opr)
            {
                case "+":
                    operate = new Add();
                break;
                
                case "-":
                    operate = new Subtract();
                break;
                
                case "*":
                    operate = new Multiply();
                break;
                
                case "/":
                    operate = new Divide();
               break; 
                default:
                            
            }
            
            Double num = Double.valueOf(numbers.poll());
            
            res = operate.getResult(res, num);
            
            /*continue; 
        }
   
        System.out.println(res);
        */
        
    }
    
}
