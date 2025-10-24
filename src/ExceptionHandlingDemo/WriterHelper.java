/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionHandlingDemo;

import java.util.*;
import java.io.*;
/**
 *
 * @author pc
 */
public class WriterHelper 
{
    
        public void writeList()
        {
            try
            {
                ArrayList<Integer> list  = new ArrayList<>(10);
                list.add(10);
            
                System.out.println("Entering" + "try statement");
                
                Integer a = list.get(0);
                System.out.println("Accessing the First Element : " + a);
            }
             catch(IndexOutOfBoundsException e)
            {
                System.err.println("Caught IndexOfBoundsException: " + e.getMessage());
            }
            finally
            {
                System.out.println("This will always be Execued");
            }
            
        }
}
