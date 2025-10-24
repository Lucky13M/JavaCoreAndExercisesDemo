/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccessModifierTestDemo;

/**
 *
 * @author pc
 */
public class TestDemo {
    
    public static void main(String[] args)
    {
        /*
    
            Let's also write an example for understanding a "no modifier" in a better sence, 
            because we can see that on the "Package" it's say's "Yes" they can get the "access",
    
            so, within the same "Package", 
            where we created "Test" class, 
            and let's create another "Class" let's call it "TestDemo"
        
            as we will get a new class, 
            we will write a public static void main method, 
    
            and let's try to "Access" the "Test" class on "TestDemo" class,
            whithin the Same Package "AccessModifierTestDemo"
            as we have a "Test" Class exercise as the "Default" Class, 
            on , 
    
            First of all, 
            let's confirm that "Test" class is a "Default" Access Class, 
            becuase there is no "public" or "private" or "protected" in front of the components,

            it's similar as "no modifier" access, 
            which will be accessable on "Class" and "Package" 
            but not on "Subclass" and the whole "World"

            Now can other "Classes" in the same "Package", Access the "Test" Class now?
    
            let's see, that, 
    
            if we go to "TestDemo" and here 
            and try to get a "Test" class initialized, 
            does it work, or does it's give me a compilation error?, 
            "Yes" it's works, 
    
            because the "Test" class and the "TestDemo" class are in the same "Package", 
            and the "Test" class has the "default access preveledge", 
        
            Going back to the "Test" class..... 
    
            */
        
            Test t = new Test();
            
    }
    
}
