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
  "no modifier" method of Access Modifier
    
   then we have a "Default Access Modifier" or " no modifier", 
   if we do not write anything infront of a "Class" or "Method", or "Variable", 
   it's get the "default access modifier preveledge" 
   and what's preveledge means,  
   and that preveledge means that anybody within this "Same Class", 
   will be able to "Access" that "default variable" or the "default components",
    
   and anybody within the "Package" will be also able to "Access" it, 
    
   The "Subclasses" of the "Class", 
   where the "default components"  was declared, 
   those "Subclasses" will not be able to "Access" it, 
   and anybody outside the "Package" will Not be able to "Access" it, 
   that is "World", 

   so, as a Consumer Application, 
   we should only able to Consume the Variables which we are expected to consume,
   we should Not get any variable or we should Not even have Access to Any variable, 
   which we are Not suppose Access, 
   so the idea is providing the "List" preveledge principle, 
   give access to different functions, different variables, different programs, 
   only by providing them the kind of Access which they need to run effiently, 
    
   and also do not give them complete access, 
   
   so, with that motion in mind, java created a concepts of "Access Modifiers", 
   and it's created these three/3 modidifiers, 
   which are called "Public", "Private", "No Modifier" and "Protected".
    
   if we Do Not provide any Modifier then it's goes to "no modifier",
   also some people called it as " Default Modifier ", which is also type of "Access Modifier"
*/

class AMTestWithNoModifierDemo {
   
    void display()
    {
        System.out.println("Hello World the method has no access modifier");
    }
    
    public static void main(String[] args)
    {
        AMTestWithNoModifierDemo demo = new AMTestWithNoModifierDemo();
        demo.display();
    }
}
 















