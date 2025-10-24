/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionsDemo.ExceptionHandlingDemo;

import java.io.*;
/**
 *
 * @author pc
 */
public class CheckedException
{
   public void main(String[] args) throws FileNotFoundException, IOException
   {
        FileReader file = new FileReader("C:\\test\\a.text");
   
        BufferedReader fileInput = new BufferedReader(file);
   
        for (int counter = 0; counter < 3; counter++)
        {
            System.out.println(fileInput.readLine());
        }
             
        fileInput.close();
       
   }
 
}
