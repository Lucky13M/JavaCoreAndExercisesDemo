/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccessModifierTestDemo.AccessModifierForPublicPrivateProtectedAndNoModifierDemo1;

import AccessModifierTestDemo.AMTestWithPublicDemo;



/**
 *
 * @author pc
 */
public class AccessModifierMainForPublic {
    
    /*
    Now on this "AccessModifierMainForPublic" Class, 
    let's try to "Access" this particular "Test" Class here in the Main Class, 
    */
    
    public static void main(String[] args)
    {
        //Access this particular "Test Class", 
        //so we will write this "AMTestWithPublicDemo" here in the Main Class. 
        
        //We are just initializing the "Same Class" 
      //  AMTestWithPublicDemo test = new AMTestWithPublicDemo();
        //test.display();
        
        /*
        so, what's do we get, 
        we get a compiler here.. let's try to fix it, if we can, and we cannot fix it, 
        
        if we see, we are trying to use this "particular AMTestWithPublicDemo Class", 
        into a Different "Package", 
        But that package is not able to see that "Class" at all, 
        as we are getting a compilation error, 
        and if we try to "click on the error" generally NetBeans/Eclipse provide us suggestions, 
        to import this "Particular Class" of which is "AMTestWithPublicDemo", 
        
        But NetBeans/Eclipse will not able to find any "Class" with the name of "AMTestWithPublicDemo", 
        which can be "imported" in this "Package",  "that we are working on/ the one with an compilation error"
        which is the different "Package", than the one from the "AMTestWithPublicDemo" class,
        
        so, we cannot "Access" it because it's "Not Default Access" the "AMTestWithPublicDemo", 
        
        Now, Let's go back to the "AMTestWithPublicDemo" Class and Let's make it "public" Modifier,
        
        as it's was like "Dynamic Class"
        
        class AMTestWithPublicDemo
        {
        
        }
        
        Now we are adding/making it's a "public" Modifier, 
        
        e.g 
        
        "public" class AMTestWithPublicDemo
        {
        
            void dispaly()
            
        }
        
        when we added the "public" Modifier, 
        if we check the error, it's getting us the suggestion, 
        that import "AMTestWithPublicDemo" from the "AccessModifierTestDemo;
        
        e.g. 
        
        import AccessmodifierTestDemo.AMTestWithPublicDemo;
        
        to fix this. and everything is good. 
        
        so, we can see the whole "Access Modifier" inefact here... the "Default wan'ts its "public"", 
        
        we can also try the other kind of "Access Modifiers".

        */
        
        
    }
    
}
