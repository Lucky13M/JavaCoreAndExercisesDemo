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

"private" Access Modifier Method 

Then come the "Last One" which is the Most Restricted Preveledge, 
which is called "Private", 
    
so, if we put private infront of a "Class" or infront of "Method" or infront of "Variable", 
that "Components" will only be "Accessable" within the "Class" where it's was declared
    
it's will "Not be Accessable" into the "Package", 
it's will "Not be Accessable into the "Subclass",
and definetly "Not be Accessable into the "World", to any outside the "Package", 
    
so, "private" is the "List Preveledge or List Access Permission Level" we have in Java.  
    
want's we write "private" infront of any "Components", 
only the "Classes" or the very "Same Class", 
in which we declared this particular private variable,
only that "Class" it's self will be able to "Access" it, 
and nobody will be able to "Access" it 
        

we thing "private" will also have the same effect, 
because it's will still "Not be Accessable" from the "package", or from the "Subclass" and from the whole "World"

we already saw this partcular "no modifier" in effect, 

but we will see the private in a different way now, 

we have made the "AMTestWithPublicModifierDemo" Class, 

we have made the "Class" as public, 

e.g. "public class AMTestWithPublicModifierDemo
     {

     }"

but the "display()" "Method" here is "Default

    " void display()
      {
            System.out.println("Hello World");
      } "

*/
public class AMTestWithPrivateDemo {
    
    /*
    This is the most restricted preveledge, which is called "private"
    so, if we put "private" infront of a "class" or infront of "Method" or infront of "Variable",
    
    so, that "Component" will be accessable within the "Class" where it's was declared,
    
    e.g. 
    
    void display()
    {
    
    }
    
    when we put "private" infront of a components
    e.g. 
    
    private void display()
    {
    
    }
    
    it's will be "NOT" be accessable within the "Package", "Subclass", or in the whole "World" or anybody outside,
    the "Package", 
    
    so, "private" is the list preveledge or the list access permission we have in "Java", 
    want's we write "private" infront of any components, that only the "Classes" or the "variable,
    or the "Same Class" in which we declared this particular "private" variable, 
    only that "Class" it's self will be only be able to "Access" it, 
    and nobody else will be able to "Access" it, 
    
    */
    
   private void display() // The  "display() method" here is Default
    {
        System.out.println("Hello Word We are Under Private Set");
    }
    
    /*
    we have Not exposed this "display()" "Method" to used "Outside the Class", 

    Le t's see what's happen if we try to call this "Method" from the Main Class of "AccessModifierForPrivate",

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

    
    it's will be "NOT" be accessable within the "Package", "Subclass", or in the whole "World" or anybody outside,
    the "Package", 
    
    so, "private" is the list preveledge or the list access permission we have in "Java", 
    want's we write "private" infront of any components, that only the "Classes" or the "variable,
    or the "Same Class" in which we declared this particular "private" variable, 
    only that "Class" it's self will be only be able to "Access" it, 
    and nobody else will be able to "Access" it,
    */
    
         public static void main(String[] args)
         {
             AMTestWithPrivateDemo demo = new AMTestWithPrivateDemo();
             
             demo.display();
         }
    }

