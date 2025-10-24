/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ComparableDemo;

import java.util.*;
import java.io.*;
/**
 *
 * @author pc
 */
class Student implements Comparable<Student>
{
    private final int RollNumber;
    private String name;
    private int age;
    
   // private static String  = "Mangouthu Students";
    
    public Student(int startRollNumber, String startName, int startAge)
    {
        this.RollNumber = startRollNumber;
        this.name = startName;
        this.age = startAge;
    }
    
    //@Param name the name set
    public void setName(String name)
    {
        this.name = name;
    }
    
    //@Param aga the age set
    public void setAge(int age)
    {
        this.age = age;
    }
    
    //@Return RollNumber
    public int getRollNumber()
    {
        return RollNumber;
    }
    
    //@Return Name
    public String getName()
    {
        return name;
    }
    
    //@Return age 
    public int getAge()
    {
        return age;
    }
    
    public int CompareTo(Student student)
    {
        return(this.RollNumber - student.RollNumber);
    }
    
    @Override
    public int compareTo(Student o)
    {
        return 0;
    }
    
   
}
