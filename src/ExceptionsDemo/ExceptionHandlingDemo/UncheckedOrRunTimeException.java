/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionsDemo.ExceptionHandlingDemo;

/**
 *
 * @author pc
 */
public class UncheckedOrRunTimeException 
{
    /*
        we can see that these Two Lines e.g. " int data = 100/0; " and " String a = null ", do "throws" "Exceptions", 
        But There is NO "Force" way by java, to tell us that we have to fix, 
        becuase java doesn't care "Unchecked Exception" at the Compile-Time, 
        it's will only "Encounter" those "Exceptions at The Run-Time", 
        That why they are called the "Run-Time Exceptions", 
    */
    public static void main(String[] args)
    {
            int data = 100/0;
            System.out.println(data);
            
            String a = null;
            System.out.println(a.charAt(0));
              
    }
}
