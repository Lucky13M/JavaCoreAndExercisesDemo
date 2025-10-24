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
public class StudentLegitimateParent {
    
   //No new property objects of StudentLegitimateParent
    
    protected String name;
    protected int age;
    protected String address;
    
    
    public StudentLegitimateParent(String name, int age, String address)
    {
        
        this.name = name;
        this.age = age;
        this.address = address;

    }
    
    //Create the Legitimate access modifier 
    
    public String setName(String name)
    {
        return name;
    }
    
    public String setAddress(String address)
    {
        return address;
    }
    
    public int setAge(int age)
    {
        return age;
    }
   
}
