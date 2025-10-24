/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolymorphismOrMethodOverloadingDemo;

import java.util.*;
/**
 *
 * @author pc
 */
public class MethodOverloadingDemo 
{
    //Implementing Concrete Class, that the first instance
    public int multiply(int x, int y)
    {
        return(x * y);
    }
    
    public int multiply(int x, int y, int z)
    {
        return(x * y * z);
    }
    
    public double multiply(double x, double y)
    {
        return(x * y);
    }
    
    public static void main(String[] args)
    {
        MethodOverloadingDemo demo = new MethodOverloadingDemo();
        
        System.out.println(demo.multiply(20, 10));
        System.out.println(demo.multiply(20, 10, 20));
        System.out.println(demo.multiply(2.3, 4.5));
        
    }
}
