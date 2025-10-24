/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EqualsAndHashcodeDemo;

import java.io.*;
/**
 *
 * @author pc
 */
public class EqualsAndHashCodeMain
{
    public static void main(String[] args)
    {
       
            Student john = new Student(1, "Lucky", 35, "23 East, California");
            Student john2 = new Student(1, "Lucky", 35, "23 East, California");
            Student john3 = new Student(3, "Lucky", 35, "23 East, California");
        
            System.out.println(john.equals(john2));
            
            System.out.println(john3); 
      
    }
}
