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
class StudentInlegitimateChild  extends StudentLegitimateParent {
    
   
    public StudentInlegitimateChild(String name, int age, String address)
    {
        super(name, age, address);
    }
    
    //Create the Inlegitimate access modifier 
    
    public String getName()
    {
        return name;
    }
    
    public String getAddress()
    {
        return address;
    }
    
    public int getAge()
    {
        return age;
    }
    
    @Override
    public String toString()
    {
        return("The name of a student is: "+ this.getName()+" , the age is: "+ this.getAge()+" and the is address: " + this.getAddress());
    }
  
}
