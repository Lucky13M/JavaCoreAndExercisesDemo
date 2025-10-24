/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EncapsulationDemo;

import java.util.*;
import java.io.*;
/**
 *
 * @author pc
 */
public class Student 
{
    
    //declaring property objects as "private" access modifier
    
    private String name;
    private int age;
    private String address;
    
    //creating a construction method to initialized property objects,
    //so that we will modify the values of property objects
    
    public Student(String name, int age, String address)
    {
        this.name = name;
        this.age = age;
        this.address = address;
    }
    
    //Let's inligitimate user to get only the values, of the property objects, 
    
    public String getName()
    {
        return name;
    }
    
    public int getAge()
    {
        return age;
    }
    
    public String getAddress()
    {
        return address; 
    }
    
    //Let's Ligitimate user to change only the values of the property objects
    
    public void setName(String name)
    {
        
        this.name = name;
    }
    
    public void setAge(int age)
    {
        this.age = age;
    }
    
    public void setAddress(String address)
    {
       this.address = address; 
    }
    
    //Combining all the Modify and Gettings Methods
    
    public String toString()
    {
        return("The Student name is: " + this.getName() + ", and the age is: "+ this.getAge() + " and the address is: "+ this.getAddress());
    }
    
    //Now are going to add the value into property Object, 
    //And print them 
    
    public static void main(String[] args)
    {
        Student student1 = new Student("Lucky", 35, "K458 Sigonyela Road, uMlazi");
        
        System.out.println("The details of the First Student is: ");
        System.out.println(student1.toString());
    }

    
    
    
    
    
    
}
