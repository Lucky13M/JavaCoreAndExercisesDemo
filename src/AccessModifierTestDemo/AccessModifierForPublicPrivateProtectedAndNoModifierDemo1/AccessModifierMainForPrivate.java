/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccessModifierTestDemo.AccessModifierForPublicPrivateProtectedAndNoModifierDemo1;

import AccessModifierTestDemo.AMTestWithPrivateDemo;
/**
 *
 * @author pc
 */

/*
    Let's see what's happen if we try to call this "Method" from the Main Class of "AccessModifierForPrivate",

    public static void main(String[] args)
    {
        AMTestWithPrivateModifierDemo test = new AMTestWithPrivateModifierDemo();
        test.
    }

    so, we have successfully initialized the "Class" of "AMTestWithPublicModifierDemo" with "test" variable name.

    if we say :

    " test. " and it's will look at the suggestions there.. 
    we do not get the suggestion of "display()" Method, 

    why because the "display() method" it's default,  

    and if we go back to the AMTestWithPrivateModifierDemo, 
    and make it "private" the "display()" Method

    before:

    public class AMTestWithPrivateModifierDemo
    {
        void display()
        {
            System.out.println("Hello World");
        } 

    }

    After 

    we just added put "private" Access Modifier" on our display() "Method"   

    public class AMTestWithPublicModifierDemo
    {
         "private" void display()
         {
            System.out.println("Hello World");
         } 
    }
    
    it's will be "NOT" be accessable within the "Package", "Subclass", or in the whole "World" or anybody outside,
    the "Package", 
    
    so, "private" is the list preveledge or the list access persmission we have in "Java", 
    want's we write "private" infront of any components, that only the "Classes" or the "variable,
    or the "Same Class" in which we declared this particular "private" variable, 
    only that "Class" it's self will be only be able to "Access" it, 
    and nobody else will be able to "Access" it,
*/

public class AccessModifierMainForPrivate {
    
    public static void main(String[] args)
    {
     //  AMTestWithPrivateDemo  privateTest = new AMTestWithPrivateDemo();
     //  privateTest.display();
     
     /*
     we have Not exposed this "display()" "Method" to used "Outside the Class", 

    Let's see what's happen if we try to call this "Method" from the Main Class of "AccessModifierMainForPublic",

    public static void main(String[] args)
    {
        AMTestWithPrivateModifierDemo test = new AMTestWithPrivateModifierDemo();
        test.
    }

    so, we have successfully initialized the "Class" of "AMTestWithPrivateModifierDemo" with "test" variable name.

    if we say :

    " test. " and it's will look at the suggestions there.. 
    we do not get the suggestion of "display()" Method, 

    why because the "display() method" it's default,  

    and if we go back to the AMTestWithPrivateModifierDemo, 
    and make it "private" the "display()" Method

    before:

    public class AMTestWithPrivateModifierDemo
    {
        void display()
        {
            System.out.println("Hello World");
        } 

    }

    After 

    we just added put "private" Access Modifier" on our display() "Method"   

    public class AMTestWithPrivateModifierDemo
    {
         "private" void display()
         {
            System.out.println("Hello World");
         } 
    }
    
    it's will be "NOT" be accessable within the "Package", "Subclass", or in the whole "World" or anybody outside,
    the "Package", 
    
    so, "private" is the list preveledge or the list access persmission we have in "Java", 
    want's we write "private" infront of any components, that only the "Classes" or the "variable,
    or the "Same Class" in which we declared this particular "private" variable, 
    only that "Class" it's self will be only be able to "Access" it, 
    and nobody else will be able to "Access" it,
    */
     
 
    }
    
}
