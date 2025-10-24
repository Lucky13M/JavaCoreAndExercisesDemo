/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AbstractionDemo;

/**
 *
 * @author pc
 */
public class AbstractClarificationDemo {
    
    /*
    Let's first understand the definition of "Abstract" before we released this to java, 
    Abstraction generally it's means, "Hidding" Something, 
    when we want to "Hide" some details of a particular "Objects", from the "OutSide World", 
    we apply the Concepts of "Abstraction", 
    for example:
    " when we drive a particular "Car", 
      we just hit the Acceralator and the Car Speeds Up, 
      now it's not only one action, when we hit the Acceralator, the whole mechinery of the Car, or 
      on the Components, the different parts of the Car, Works together to SpeedUp the Car,
      they will be engine, they will be fuel, etc, 
      it's not only a single components, it's lot's of different components under the "Hood", 
      and that the Concepts of "Abstraction",
      
      That we only "Show" the relevant part of the "User", 
      and we "Hide" all the "Internal Details" from the "User", 
      that the basic idea of "Abstraction", 
    "
    
    so, a Car Manufacturer, "Abstract" a way, all the "Inner Technical Details" from the Driver, 
    and just give a driver a single pedal, to speedup the Car, 
    for a User it's a very good experience, 
    because they doesn't need to know about all the internals of the Car, 
    
    but the Car Manufacture can Hide on the Details,
    and provide a very simple "Interface" for the Driver to Interact With, which is just a "Gas pedal / Acceralate", 
    and that the Basic Idea of Abstraction". 
    
    and we try to apply a very same kind of Concepts to into java, in the form of "Abstraction",
    and java provide this kind of concepts implementation with help of Key Word which called "Abstract", 
    Now, "abstract" is a Key Word, which can be used "Infront" of a "Class" or "Method", 
    when we use it "Infront" of a "Class", the "Whole Class", becomes "abstract", 
    so, "abstract class" is a "Type of Class", 
    e.g. 
    "
    If a "Class" includes "abstract methods", then the "Class" itself must be declared "abstract" as in: 
    
    public abstract class GraphicObject
    {
        //declare fields;
        //declare nonabstract methods;
        abstract void draw();
    }
    
    so, the "Class" itself, it's get's in the "abstract class", 
    one of the things to remember is that, "abstract" class cannot be instantiated, 
    but can be "subclassed", 
    remember we talk about the concepts of the "Subclass" and "Parent" class, when talked about the "Iheritance", 
    so, if we make a "Class" as a "abstract" class, we cannot call the "Constructor" Of the Class, 
    because we cannot instantiated, 
    but we can extend the "abstract" class and create a "Child" class out of it, 
    that the concepts of "abstract" class, 
    
    Another Concepts it's "abstract" method
    
    We can also use a "abstract" Key Word "Infront of a Method, 
    and when we use "abstract" Key Word "Infront" of a method,
    then that Method is only declared withiout an implementation, 
    we are not going to privide any implementation of the Method, 
    and we just going to declare the Method, 
    e.g.
     
    " abstract void moveTo(double deltaX, duble deltaY); " 
    
    we will see the similar example in the hands on as well, 
    but that the basic idea, that we just declare the method, 
    we are NOT providing an implementation as to what's deosn't move to method, to ectually does.....,
    because that the whole concepts of "abstraction", 
    
    and it's is the Responsibility of the "Child" Classes,
    which "Inherit" the particular "Class", in which the "abstract" method will be sitting, 
    so that the "Child", so the "Child Class will be having a responsibity, 
    to provide a "Concrete Implementation" of the declared method.
    e.g.
    
    " abstract void moveTo(double deltaX, duble deltaY); " 
    
    Let's understand this Better with the Help of an example:
    
    Here we have created a called "GraphicObject", 
    and we have made the "Class" as "abstract class", 
    this is the "Key Word" which we need to use in infront,
    before the "Class" Key Word, 
    and the "Class" becomes an "abstract class",
    
    e.g. 
    "
    public abstract class GraphicObject
    {
        
    }
    ", 
    
    Now when we create an "abstract" class, 
    it's automatically get's some "properties", 
    
    The first property is that this particular "Class" must have atleast one "abstract method", 
    and this is how we define the "abstract method" 
    e.g. 
    " abstract void draw(); "
    " abstract void resize(); ", 
    
    it's where we just provide the declaration, 
    but we do not provide the implementation of the " draw() method" or the " resize() method", 
    and the way we will create the "abstract method", is by using the "abstract" Key Word, 
    before the acutally method declaration starts, 
    
    so general declaration method will look like this,
    e.g. " void draw() ", and if we use "abstract infront of it, 
    this will be come an "abstract method declaration", 
    
    "abstract class" can also have a "Concrete Method", 
    so, that is the liberity which is "abstract class" gives us, 
    that we can have "abstract method" which we just declared,
    
    But we can also have "Norble Methods" 
    which where we provide an implementation, 
     e.g. 
    "
     int x, y;
    
     void moveTo(int newX, int newY)
     {
           System.out.println("move to x : " + x + " and y : "+ y); "
     }
    
    ",
    
    so, we can have "Norble Methods, and Abstract Methods as well in an "abstract class", 
    so, this is the "abstract class", 
    
    now if we want to provide an implementation of the draw() and resize() methods, 
    we have to "extends" this "abstract class", 
    so, we "extending" this "abstract class", 
    by creating Two "Child" Classes, out of this particular  this particular, "abstract class", 
    which "Circle.java", where we can see, 
    that we created a normal class e.g.
    
    " public class Circle extends GraphicObject
      { 
        
      }
    "
    and we used the "extends" Key Word for "Inheritance", 
    saying that Circle Class is "Inheriting" from the GraphicObject Class, 
    which was my "abstract class", 
    and want's we used this "extends" Key Word, 
    then we have the responsibility of providing the implementation of the "abstract" methods,
    e.g.
    "
    abstract void draw(); 
    abstract void resize();
    
    ", 
    actually, java we force us to provide the implementationof these two methods, 
    
    if we do not provide all the declared methods, 
    so, there are two declared methods here, 
    e.g.
    implementation of both "abstract methods",
    
    "
    void draw()
    {
        System.out.println("Drawing a Circle");
    }
    "
    
    "
    void resize()
    {
        System.out.println("Resizing a Circle");
    }
    "
    
    so, if the "Circle" Class deos not provide the implementation for both draw() and resize() methods, 
    then java will throw an error, 
    it's will ask us to take an action, 
    which can be either define all the methods, 
    meaning providing implementation for all the methods, 
    or make the "Circle" Class it's self as "abstract", 
    
    let's see if we just "Comment" this particular out
    e.g.
    "
    //  void resize()
    //   {
    //      System.out.println("Resizing a Circle");
    //   }
    //
    "
    
    we get an error, 
    we see a "red line" on "Circle" class name, 
    and if we click on this particular ballon here...
    it's will say either, we can add the an implemented method, 
    or we can make the Circle Type as "abstract", 
    so, these are the two options, 
    which we will get to fix this particular error, 
    
    so, and "abstract" class can be extended by another "abstract" class, 
    if the "Child" "abstract" class is NOT implementing all the methods of the "Parent", 
    
    if we want to implement all the methods, and just implement them,
    and keep it as a normal class, 
    e.g. 
    "
    public class Circle extends GraphicObject
    {
         void draw()
        {
            System.out.println("Drawing a Circle");
        }
    
         void resize()
        {
            System.out.println("Resizing a Circle");
        }
    }
    "
    And that what's we have done here...
    we just created a normal class, 
    and provided the implementation, 
    and once we provide the implementation of both of the method, the error is gone, 
    
    Similary we also provided another "Child" Class, 
    becuase it's can be "Multiple Childrens" of a particular "Parent", 
    so, "Rectangle" also "extends" from the "GraphicObject, 
    and it's also provide it's own implementation of drawing every size,
    becuse generaly the way, we will draw a Rectangle and Resize a Ractangle, 
    will be different then Drawing or Resizing a Circle, 
    
    as we are not doing anything on the methods, 
    because this is just to show us the demonstration, 
    we just print a sis-out, saying Drawing a Rectangle and Resizing a Rectangle, 
    
    and in the Circle Class, 
    Drawing a Circle and Resizing a Circle, 
    
    so, One "Abstract" Class, 
    is the "Parent" "Class" which is the "GrpahicObject", 
    and Two "Childrens" Circle and Rectangle, 
    both providing the implementation of the "abstract" method, 
    which where declared in the "Base Class", 
    
    Now Let's go to the  "Main Class", 
    where we have define the public void main method, 
    and here we have created Two Different Kind of Blocks of Codes here... 
    e.g. 
    "
    GraphicObject circle = new Circle();
    circle.draw();
    circle.resize();
    
    GraphicObject rectangle = new Rectangle();
    rectangle.draw();
    rectangle.resize();
    ",
    
    One Block is where, we are saying "GraphicObject" and creating a refference of a "GraphicObject",
    e.g. 
    
    " GraphicObject circle =", named as "circle",
    
    and initializing the "Circle" Object,
    e.g. 
    
    " = new Circle(); ", 
    
    we see a Difference here, 
    here is the "abstract" class which is "GraphicObject()", 
    and here is the "Concrete Class" which is "Circle()",
    
    so, whats'ever we define on the Right-Hand-Side, whats'ever is the Type of Object, 
    will be the Type of Method being called, 
    so, if we created a "Circle" Object, 
    and then if we call the "draw()" method, 
    and "resize()" method, 
    these methods will be called from the "Circle" Class, 
    
    and if we initialized it in "Recatngle" Class, 
    then we are implementing a "Rectangle" Class Object, 
    and then then, the "draw()" and "resize()" method will be called from the "Rectangle" Class, 
    e.g. 
    "
    GraphicObject rectangle = new Rectangle();
    rectangle.draw();
    rectangle.resize();
    "
    
    That the basic constract, and that how we will initialized a particular class, 
    which is using an "abstract" class,
    
    There is another Interesting Thing, 
    which is going here..
    
    Remember we have told that, if we do this, 
    from the "GraphicObject" "abstract" Class",     
    
    " GraphicObject()
    {
         System.out.println("Base Abstract Class ");
    }
    ",
    
    if we still write a "Constructor" to java, 
    which say's that it's cannot be instantiated, 
    if we still write a "Constructor" of it, 
    
    and we do not do any changes, and run this particular program, 
    we will see a " Base Abstract Class" being called, 
    
    this "Base Abstract Class" is getting printed some how, 
    even though we said "abstract" it's cannot be instantiated, 
    but still the constructor of this e.g.
    e.g.
    "
    GraphicObject()
    {
        System.out.println("Base Abstract Class");
    }
    ",
    
    when we create a "Circle" Class, the "Base Constructor" is get's called, 
    
    and when we create a "Rectangle" Class,
    again the "Base Constroctor" is get's called, 
    This is the Power of "Inheritance", 
    because in "Inheritance",  remember how it's works, 
    
    when we initialized a particular "Child" Object, e.g. "Circle" Object, 
    Refferencing it, with a "Parent" Class e.g. " GraphicObject" Object, 
    see the Refferences of the "Parent" e.g. " GraphicObject circle ", 
    and the Object of the "Child" Clas e.g. " = new Circle();"
    
    so, when'ever we do it like this, 
    first the default constructor e.g. "Circle", 
    because we are calling the default constructor here... e.g. " = new Circle(); ", 
    the default constructor of the "Circle" class will get called, 
    which will go here e.g.
    
    "
    public class Circle extends GraphicObject
    {
         void draw()
        {
            System.out.println("Drawing a Circle");
        }
    
         void resize()
        {
            System.out.println("Resizing a Circle");
        }
    }
    ", 
    
    Remember we have told that java will provide the default constructor automatically if we don't provide it, 
    so, the default constructor of "Circle" gets callec, 
    but java sees that we are writting this code here..
    which say's " Circle extends GraphicObject ", 
    so java is automatically going to call the "Parent" class, 
    and going to initialized as well, 
    because how it's will be able to see these methods, 
    so, that why it's will automatically call the base class cosntructor, 
    even if we don't call it explecitly, 
    infact we cannot call it expecilitly, 
    java will not allow us, to inilitialized the graphics object class explicitly,  
    it's can only and only be called by java it'self, indirectly via the concepts of "Inheritance", 
    
    if we try to do this, 
    
    so, Let's try to do this, for better understanding, 
    so, if we write 
    e.g. so this is explicitly
    
    "
        GraphicObject go = new GraphicObject(); 
    ", 
    
    it's give's specifically an error, because is not able to find the constructor of the GraphicObject Class, 
    though wev have define the default constructor, 
    but still java is not able to find it, 
    because this class is "abstract", 
    
   so, hence proved the "abstract" classes cannot be instantiated explicitly, 
   
   They can only be "instantiated" by "Child" classes through the internal mechanisims of java, it'self, 
    
   and that all we want to talt about, int this particular session, 
   where we looked in detail about the concepts of abstraction, 
    
   Java Does Not Support Multiple "Inheritance", 
    
   when we say "Multiple Inheritance", 
   what's its means that, we will not have a senarior, 
   where a child will be extending from two base class, 
   java does not support it, 
   it's will support it, with the help of "Interfaces", 
    we cannot use Multiple Inheritance with Classes in java, 
    
    A Child cannot have Two Parent, 
    or Two Base Classes in java, 
    java will not allow that, 
    it's also cslled a diamon problem, 
    because the "child class" deos not know weather to follow the route of base 1 class,
    or the route of base 2 class, if its extending from the different base 1 and base 2 classes, 
    so a class can only extend from 1 class in java, 
    
    Another thing to understand is that, when we create an "abstract" class, 
    here these variables, 
    we can declare these variables as well, 
    e.g. 
    
    " int x, y; "
    
    and these variables will be accessably by all the "Child" classes as we access them.
     
    
    */
    
}
