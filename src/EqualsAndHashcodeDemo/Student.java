/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EqualsAndHashcodeDemo;

import java.util.*;
import java.io.*;
/**
 *
 * @author pc
 */
public class Student 
{
 
      
          //declaring property objects as "private" access modifier
            private int rollNumber;
            private String name;
            private int age;
            private String address;
    
            //creating a construction method to initialized property objects,
            //so that we will modify the values of property objects
    
            public Student(int rollNumber, String name, int age, String address)
            {
                this.rollNumber = rollNumber;
                this.name = name;
                this.age = age;
                this.address = address;
       
            }
    
            //Let's inligitimate user to get only the values, of the property objects, 
    
            //@Return name 
            public String getName()
            {
                return name;
            }
    
            //@Return age
            public int getAge()
            {
                return age;
            }
    
            //@Return address
            public String getAddress()
            {
                return address; 
            }
    
            //@Return  rollNumber
            public int getRollNumber()
            {
                return rollNumber;
            }
    
            //Let's Ligitimate user to change only the values of the property objects
    
            //@Param name the name set 
            public void setName(String name)
            {
                this.name = name;
            }
    
            //@Param age the age set
            public void setAge(int age)
            {
                this.age = age;
            }
            
            //Equals Contract Method 
            
            @Override
            public boolean equals(Object obj)
            {
                if(this == obj)
                {
                    return true;
                }
            
                if(obj == null || obj.getClass() !=  this.getClass())
                {
                    return false;
                }
  
                Student student = (Student) obj;
                
                return(student.rollNumber == this.rollNumber);
                
            }
            
            // HashCode Methods
            @Override
            public int hashCode()
            {
                return this.rollNumber;
            }
    
            //@Param address the address set 
            public void setAddress(String address)
            {
            this.address = address; 
            }
    
            //Combining all the Modify and Gettings Methods
            
            //@Return toString 
            public String toString()
            {
                return("The Roll Number of a Student is  : " +  this.rollNumber + ",  Name is: " + this.getName() + ", and the age is: "+ this.getAge() + " and the address is: "+ this.getAddress());
            }
            
     
  
}
