/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccessModifierTestDemo;

/**
 *
 * @author pc
 */

/*
This is a "Default" Access Class, 
becuase there is no "public" or "private" or "protected" in front of the components,

it's similar as "no modifier" access, 
which will be accessable on "Class" and "Package" 
but not on "Subclass" and the whole "World"

Now can other "Classes" in the same "Package", Access the "Test" Class now? 

"Yes" it's works, 
    
because the "Test" class and the "TestDemo" class are in the same "Package", 
and the "Test" class has the "default access preveledge", 



*/
class Test {
    
    void display()
    {
        System.out.println("Hello World");
    }
    
}
