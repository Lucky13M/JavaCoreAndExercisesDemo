package AccessModifierTestDemo;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author pc
 */
public class AccessModifierDemo {
    
    /*
    Let's get started with "AccessModifier" in java, 
    
    so, when we talk about "Access Modifier", 
    let's understand what's is the underline philosphy, the reasoning behind this, 
    
    and the reasoning is very straight forward, 
    we can even wrapped into a single word, which is called "Security",
    
    the reason is that, we will be creating multiple kind of:
    Objects, and Variables when we writing our java program, 
    and we should always write our java program or any program in a manner that only the inttended, 
    Classes, Packages, Modules or Applications "Should be able to See what's they Are suppose to See, 
    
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
    also some people called it as "Default Modifier ", which is also type of "Access Modifier"

    so, let's understand theoritically how it's works, 
    and then we will look at the example, 
    
    Let's understand the first one, "Public" Modifier,
    
    first of all these "Modifiers" are "Key Words", 
    and we can we use these "Key Words" infront of "Classes", 
    infront of Variables and also infront of Methods,
    
    and we might have already notice that this particular "Key Word" calles "Public"
    infront of all the "Classes" that we created or even when we talked about the "public static void main method", 
    we saw this "public" as the "Key Word",
    it's is basically an "Access Modifier", 
    and when'ever we put "public" infront of a "Class" or "Variable" or "Method",
    that particular components, becomes available to whole of the program, 
    it's will be available to the whole "World" basically, 
    any "Subclass" or any "Package", or any other "Class", 
    which might have written on Java Program,
    will be able to Access that particular "Class", "Variable" or "Method"
    if we put "public" infront of that, 
    
    the Second Modifier Level is "Protected", 
    
    One of the other thing which we need to understand as we explain this, 
    as we move down in this particular table, 
    the "Access Level" will start getting more and more restricted, 
    and by restriction we mean that "Less and Less Components" will be able to get "Access to those Modifier",
    
    so, if we try "protected" infront of a "Class" or "Method" or infront of "Variable, 
    then everything will in the particular "Class" will be still available to access it, 
    
    everything thing within the "Package" will still be able to "Access" it, 
    
    we still haven't cover the whole concepts of "Package", 
    but we briefly test upon it, 
    showing when'ever we write a "Class", we have a "Package" infront of it, 
    and "Package" is technically, it's just an aggregation of a "Classes", 
    if we have to write "Multiple Classes" and wrapped all of those "Classes" into a Single Logical Bundle, 
    
    example.
    
    the logo/sign of "Package" is SquireBox, 
    and these "Packages" contains multiple "Classes", 
    
    and technically that is all the "Packages" mean, 
    we can wrapped multiple realated "Classes" into a "Single Package", 
    
    so, Comming to back to "Access Modifier", 
    
    When'ever we write "protected" infront of the "Class", or "Variable" or "Method", 
    then that "Particular Components" will be accessable to everybody within the "Same Class", 
    everybody within the "Same Package", 
    
    it's will also be accessable to everybody " which is a "Subclass" of the "Class", 
    which is again a " New Concepts " concepts, 
    which we have "Not Covered", 
    
    But basically means a "Subclass" as the "Child" of this "Class", 
    What's is the "Child" of a "Class", we will cover that concepts in details, 
    where we will talk about "Inheretence" 
    
    but for now we have to understand that it's is basically an "Extention of a Class", 
    
    so, when we have some thing is "protected" 
    it's can easly be accessable in the "Same Class", in which this "protected" components was declared, 
    it's can be "Accessed on the "Package" ", 
    it's can also be "Accessed on the "Subclasses" of the "Class" ", 
    
    But anything outside the "Package" will not be able to "Access" it which is "World",
    as that means "N" / "NO", 
    
    "no modifier"
    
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
    
    "Private"
    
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
    and nobody will be able to "Access" it. 
    
    
    we are going to check up the documentation of the "Access Modifiers"
    
    "Using Multiple Classes on the Same Package"
    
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
    
    Private Method
    
    So, Let's try to run one more variation of it, to understand the usage of "private", Method bettet, 
    going back to the "Test" class,
    this "display()" method, has the "Default preveledge" write now 
    
    e.g 
    
    class Test()
    {
        void display()
        {
            System.out.println("Hello World");
        }
    }
    
    so, going by that logic, if we say, 
    
    Test t = new Test();
    
    t.display()
    
    we should be able to get access to the "display" method, 
    and yes that is possible, 
    
    we will be to give, what'ever has been given out by the display method, 
    which is "Hello World" 
    
    and Let's try to make this particular method as "private"
    
    e.g 
    
    class Test()
    {
        private void display()
        {
            System.out.println("Hello World");
        }
    }
    
    and let's try to access this method, 
    from the one of the other "Class" in the same as "Package", as of the "Test" Class, 
    
    so, the "Class" is "Defaulf" 
    e.g. 
    
    "
    class Test
    {
    
    "
    
    and the "Method"
    e.g. 
    
    "
    private void display()
    {
        System.out.println("Hello World");
    }
    
    "
    
    and Let's try to "Access" this "Method" from one of the other "Class" in the same "Package", 
    as of the "Test" Class, 
    the "Class" is "Default" and the "Method is "private" 
    
    and if go back to a "TestDemo Class"
    
    publuic class TestDemo
    {
        public static void main(String[] args)
        {
            Test t = new Test();
            t.display();   "This display() method will turn "Red" underline color to show an error"
        }
    }
    
    there is a compilation error,
    because now the "display()" method is "NOT" accessable  to the "TestDome" Class, 
    even if it's was in the same "Package",
    it's "NOT" accessable because the "display()" method preveledge or access modifier has gone to "private" now,
    
    because it's has become "private", so the "package" level members cannot access it, 
    
    so, this was another variation to show us, 
    how we can properbly "protects" and "private" together, 
    to only expose the members, methods, and classes which are supposed to be exposed to the consumer.
    
    this is a very critical and a very important concepts, to be used in java,
    and it's used from a very simple program to highly complex application.
    
    it's a security level in a premise which we need to build in a application. 
    
  
    */
    
}
