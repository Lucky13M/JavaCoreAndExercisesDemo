 /*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AccessModifierTestDemo;

/**
 *
 * @author pc
 *  
 */

/*
We have just return a very simple " Dynamic "Class" " here..

which is a "Class" called "AMTestWithPublicDemo"

and we have a Method here which is a "Display Method", 
is a way simple "Class", nothing fancy here..

and if we "Notice" we have not put anykind of "public", "private" or "protected" Modifier infront of the "Class"
so, this will get the "Default Preveledge",
if something has "Default Preveledge", 
then the whole "World": will "Not" be able to "Access" it, 

so, let's go to a different "Package" which is "AccessModifierMainForPublic".

so, we cannot "Access" it because it's "Not Default Access" the "AMTestWithPublicDemo", 
        
        Now, Let's go back to the "AMTestWithPublicDemo" Class and Let's make it "public" Modifier,
        
        as it's was like "Dynamic Class" or "Not Default Access" because the is no "public", "private", and "protected" Modifier infront of the "Class"
        e.g. "
        
        class AMTestWithPublicDemo()
        {
            void display()
            {
                System.out.println("Hello World");
            }
              
        }
        ", 
        
        Now we are adding/making it's a "public" Modifier into the Class called AMTestWithPublicDemo. 
        
        e.g 
        
        "public" class AMTestWithPublicDemo 
        {
        
            void display()
            {   
                System.out.println("Hello World");
            }
            
        }
*/

 public class AMTestWithPublicDemo {
     
     /* 
        */
        public void display()
        {
            System.out.println("Hello World the method was the public access modifier");
        }
    
        /*   
        and let's go back into a and make it "public" modifier,
        so that we will get the "display()" Method, 
        on "AccessModifierMainForPublic" to print the result of "display()" method 

        Before:

        public class AMTestWithPublicDemo
        {
                "public" void display()
                {
                    System.out.println("Hello World");
                } 
        }

        After: 

        and make it "public" modifier on display() method",

        public class AMTestWithPublicDemo
        {
                "public" void display()
                {
                    System.out.println("Hello World");
                } 
        }

        As we made just "public" modifier now, on diplay() method.
        and going back to the:

        public class AccessModifierMainForPublic
        {

            public static void main(String[] args)
            {
                AMTestWithPublicDemo test = new AMTestWithPublicDemo();
                test.display();
            }
        }

        Yes, it's is working, now we get the "display()" suggestion, 

        and now we able to use the "display()", want's we make it public,\\

        so, we see the moment we change the "Access Modifiers" the changes are propergated immediatly, 
        and we can see the "public void" is default verses "private".
     
        and now we are going to use this "display()" method and make it "public" modifier.
        */
        
        public static void main(String[] args)
        {
            AMTestWithPublicDemo demo = new AMTestWithPublicDemo();
            demo.display();
        }
        
}




