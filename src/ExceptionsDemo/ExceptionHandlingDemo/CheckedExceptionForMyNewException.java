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
public class CheckedExceptionForMyNewException 
{
    public static void main(String[] args) throws MyNewException
    {
        //throwing MyNewException method here.. 
        throw new MyNewException();
    }
   
}
