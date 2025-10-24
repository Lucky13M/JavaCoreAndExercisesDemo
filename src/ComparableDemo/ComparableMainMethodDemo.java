/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ComparableDemo;

import java.util.*;

/**
 *
 * @author pc
 */
class ComparableMainMethodDemo 
{
    public static void main(String[] args)
    {  
            //Adding Students
            List<Student> list = new ArrayList<>();
           
            Student jane = new Student(3, "Lucky", 21);
            Student john = new Student(2, "Tholi", 18);
            Student tom = new Student(1,"Tiana", 21);
        
            //Adding these Student to the ArrayList
            list.add(jane);
            list.add(john);
            list.add(tom);
        
            //Collect these list of Student to Sort Them into a Custom Natural Sorting Ordering
            Collections.sort(list);
            
       
        
            //Printing the specific object property in using "ForEach" Streams 
            System.out.println("Student Result After Sorting");
            list.forEach(student -> System.out.println(student.getName()));
            
            }
            

    }

