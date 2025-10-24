 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionHandlingDemo;

import java.io.*;
import java.util.*;
/**
 *
 * @author pc
 */
public class NestedTryCatchDemo 
{
    public static void main(String[] args)
    {
        try //block 1
        {
            try //block 2
            {
                try //block 3
                {
                    Integer[] arr = {1,2,3,4};
                    
                    System.out.println(arr[10]);
                }
                catch(ArrayIndexOutOfBoundsException e)
                {
                    System.out.println("Array Index Is Out Of Bounds Exception in block 3");
                    throw e;
                }
            }
            catch(ArrayIndexOutOfBoundsException e)
            {
                System.out.println("Array Index Is Out Of Bounds Exception in block 2");
                throw e;
            }
        }
        catch(ArrayIndexOutOfBoundsException ex)
        {
            System.out.println("ArrayIndexOutOfBoundsException in block 1");
        }
        finally
        {
            System.out.println("End");
        }
    }
    
}
