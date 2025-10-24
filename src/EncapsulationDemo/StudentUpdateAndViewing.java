/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EncapsulationDemo;

import java.util.*;

/**
 *
 * @author pc
 */
public class StudentUpdateAndViewing {
    
    public static void main(String[] args)
    {
        StudentInlegitimateChild student1 = new StudentInlegitimateChild("Lucky", 35, "K458 Sigonyela Road");
    
        System.out.println("The details of the student its:");   
        System.out.println(student1.toString());
        
    }

    
}
