/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfaceDemo;

/**
 *
 * @author pc
 */
public class InterfaceClarificationInJava {

    /*
    Let's get atarted with "Interfaces" in java. 
    Now again let's understand what do we mean by an "Interfaces" in general,
    then we will see how do we apply  the concepts of "Interfaces" in java, 
    
    so, imagine, let's take the same example of electrical industry, 
    because that something we see everyday, around our self, we can relate to it, 
    
    so, imagine if all the ""Car Manufacturers", we also take this as an "Interface"
    ,  
    where they created a different way of "Driving A Car", 
    
    "That the Other Car Manufacturer Contract" - "Single Interface"
    what if in "One" Car, we have a Steearing, 
    
    "And That the Other Car Manufaucturer Contract", - "Single Interface"
    and Other Car we Do Not Have a Steearing, but we have something else, 
    
    "And That the Other Car Manufaucturer Contract", - "Single Interface"
    on Other Car we have a Gas Pedal, to SpeedUp  
    
    "And That the Other Car Manufaucturer Contract", - " Single Interface"
    and on Other Car we have a Button to SpeedUp, 
    
    "And That the Other Car Manufaucturer Contract", - "Single Interface"
    Similary in "One" Car we may have a different kind of those,
    and in Other Car, we may have different kind of those,
    
    which are completetly different looking, it's not even a simple ...hand... to open it,   
    
    so, we see the problem here, 
    the problem is that "All The Car Manufacturers Are Not Working On A Single Contract", 
    
    They are Not Respecting A "Single Interface"  which will create a poor user experience, 
    becuase when'ever the users have to buy a "New Car",
    they have to switch, From "One Manufacturer", To "Other Manufacturer", 
    then they are completely clueless as to, How to Drive that "Particular Class", 
    because the "Interface", the they were "Using" in the "Previous Car", 
    is Completely Different from the "Interface" they are being "Shown" in the "Other Car", 
    
    That the "Basic Need" for the Concept of "Interface", 
    Think of it's as an "Contract Agreement", if we apply the same kind of concept to a programming word, 
    Imagine if every Programmer was Writting They're Own Logic, in Thier Own Way, 
    without following a "Single Contract", or "Single Guidline",
    soon it's going to create a problem, 
    and that the kind of problem "Interface" try to solve,
    
    so, "Interface" again is a  "Key Word" in java, 
    and the "Basic Idea" or the "Basic Constructor", 
    is that the "Interfaces" are going to Define the "Specifications", of How the "Class" will Act,
    "Interfaces" are going to define the "Contract" or the "Specification",  
    which is going to Govern, How an Application or Code or Programming Logic will behave, 
    
    So, that the Basic Idea of "Interfaces"
    
    so, "Interface" have they're Own Type, 
    
    and the Basic Property of "Interface", is that it's can only Contain:
    
    "Constants", 
    
    "Method Signuture/Declerations", 
    
    similar to "Abstract Classes", 
    
    "Default Methods", 
    
    "Static Methods"
    
    and "Nested Type", 
    
    The Basic Idea is that when we create an "Interface" in java, 
    
    We Cannot Write Anything "Concrete" in terms of the Behavior of the "Interface", 
    when we say behaviour always think of that as "Method", 
    so, we cannot define a "Concrete Method" in a "Interface", 
    we can only we can only Declare Methods, and also Declare Constant, 
    
    We can Create a Particular Type of "Concrete Method" by Using the "Default Methods, 
    but we use it in a very special cercumtances, 
    
    We can also create a "Static Method" as well, which are only going belong to the "Interface",
    and nobody as well, 

    Before we go to the example, Let's phrase this here...
    
    if an "Interface" cannot define a "Concrete Implementation of the Method", 
    then Naturally the "Interface" is going to be extended by a "Child Class",
    a "Concrete Class" which is going to provide a implementation of the "Methods" declared in the "Interface", 
    
    It's does sound like "abstract" classes, 
    but the is a difference, Let's understand  the Different with the help of example: 
    
    This how the "nterface" will look like: 
    e.g. 
    
    " 
    
    Interface Bicycle
    {
        //Declaring Methods 
    
        void applyBrake(int decrement);
    
        void speedUp(int increment);
    
    }
    
    ", 
    
    we have used the a same "Construct Method" of Bicycle, and MountainBike, just to Maintain some Continuity
    e.g.
    
    "Inheritance Demo"
    
    "Bicycle Class" which is "no modifier" at Access Modifier"
    
    class Bicycle()
    {
        //declaring properties of objects
        protected int speed;
        prected int gear;
    
        //Creating a the initialized Constructor
        puclic Bicycle(int startSpeed, int startGear)
        }
            this.speed = startSpeed;
            this.gear = startGear;
        }
    
        //Mthod to change gear
        
        public void setGear(int newValue)
        {
            this.gear = newValue;
        }
    
        //Method to increase the speed
        
        public void speedUp(int increment)
        {
            this.speed += increment;
        }
    
        //Method t decrement/decrease the speed
    
        public void applyBrake(int decrement)
        {
            this.speed -= decrement;
        }
    
    }
    
    "MountainBike Inherintance Class"
    
    public class MountainBike extends Bicycle
    {
        //declaring the added feature properties of the objects
        
        public int seatHeight;
    
        //Declaring the Constructor Objects 
        
        public MountainBike(int startHeight, int startGear, int startSpeed)
        {
            super(startGear, startSpeed);
            this.seatHeight = startHeight;
        }
    
        //Concrete Method" 
    
        public void setHeight(int newHeight)
        {
            this.seaHeight = newHeight;
        }
    
        @Override
        public String toString()
        {   
            return("The height is: "+ this.seatHeight + " and the Gear is: " + this.gear + " as the Speed is "+ this.speed );
        ]
    }
    
    "MountainBike Result Connected With Bicycle on "Inheritance" Demo.
    
    "Inheritance" Example. 
    
    public class InheritanceDemo
    {
        //declaring the Objects with Values for MountainBike
    
        MountainBike mountainBike = new MountainBike(20, 10, 1);
    
        System.out,println(mountainBike.speed);
        System.out,println(mountainBike.gear);
        System.out,println(mountainBike.seatHeight);
    
    
        //Apply a brake on a bike by calling a the applyBrake Method
    
        mountainBike.applyBrake(2);
    
        //print to String that is on the Concrete Method of MountainBike  
        
        System.out.println(mountainBike.toString());
    
    }
    
    just to maintaince some continuity and less contact switchin, 
    
    But this how an "Interface" will look like,     
    
    We will Not Use the "Class" Key Word, 
    But Instead of that we Use the "Interface" Key Word, 
    
    e.g. 
    
    " Interface Bicycle()
      {
            //Declaring Methods
            
              e.g. 
    
              void applyBrake(int decrement);
              void speedUp(int increment);
            
    
            //But we cannot Define Concrete Methods
            
//            int x, y;
//        
//            void moveTo(int newX, int newY)
//            {
//                System.out.println("move to x :"+ x + " and y : " + y);
//            }
      }
    "
    
    We Can only "Declare Methods and Constant Methods", from "Interface"
    e.g.
    "
       //Declaring Methods 
    
        void applyBrake(int decrement);
    
        void speedUp(int increment);
    
    "
    We Cannot "Define Concrete Methods", inside this "Interface"
    e.g.
    "
        //Declaring a "Conrete Method"
        int x, y;
        
        void moveTo(int newX, int newY)
        {
            System.out.println("move to x :"+ x + " and y : " + y);
        }
    "
    Remember when we at the "abstract" Classes example, 
    we where able to "Define Concrete Method" as well,
    
    e.g.
    
    "
        public abstract class GraphicObject
        {
    
            // That the Concrete Method 
    
            int x, y;
    
            void moveTo(int newX, int newY)
            {
                System.out.println("move to x :"+ x + " and y : " + y);
            }
    
            //Instantiated 
    
            GraphicObject()
            {
                System.out.println(" Abstract Class");
            }
    
            //providing abstract propertiis method 
            abstract void draw();
            abstract void resize();
        }
    "
    but in "Interface" that must straight No..No.., 
    we Cannot "Define Concrete Methods", 
    
    Let's show the "abstract" class, in the case of "abstraction" which we used, 
    this was the "abstract" class, 
    and it's did have a "Concrete Method", 
    
    e.g. 
    "
    public abstract class GraphicObject 
    {
        //Declaring a "Concrete Method"
        int x, y;
        
        void moveTo(int newX, int newY)
        {
            System.out.println("move to x is :"+ x + " and is y : " + y);
        }
    
        //Instantiated Method, 
        GraphicObject()
        {
            System.out.println(" Abstract Class");
        }
    
        //providing abstract propertiis method 
        abstract void draw();
        abstract void resize();
    }
    "
    
    "Bicycle" with "Interface" 
    e.g. 
    
    " Interface Bicycle()
      {
            because of it's had an "Interface", 
            it's not going to allow us, to create a "Concrete Method", 
      }
    "
    
    But "Bicycle.java" here... which because of it's had an "Interface", 
    it's not going to allow us, to create a "Concrete Method", 
    
    Another thing, is that if try to, "Declare The Variable", inside this the "Class" of "Interface Bicycle", 
    They have to be "Contants", 
    
    Interface Bicycle
    {
           We Cannot just "Declare Them Without Any Variables, 
           e.g. 
    
            " int x;" - We Cannot Do This,
            it's is going to give an error, 
    
            it's say's initialized int x declaration, 
            
            " Something like this", 
            e.g. 
            
            " public static final int x = 0;
    
            so, "Interface" is going to force us, to declare all the variables, 
            as "public static final", with some "Values", 
    
            if we try to use them inside "Interface" Class, 
    }
    
    so, that is also something which "Interface" will mandate, 
    so, we see the "Interfaces" are more Strict, in terms of what's we can do. 
    
    we can only declare variables in this way:
    " public static final int = 0; " variables, 
    
    and and we can only "Declared Methods", 
    e.g.
     
    " void applyBrake(int decrement);"
    
    " void speedUp(int increment); "
    
    we Cannot Define/Concrete Methods
    
    e.g.
    
    "
        int x, y;
    
        void moveTo(int newY, int newX)
        {
            System.out.println(" move to x is :" + x + " and y is :" + y);
        }
    "
    
    So, "Abstract Class" is "Less Restricted", 
    
    "Interface" is "More Restricted", 
    
    and the is the Differentiation we have to keep in Mind, 
    weather to use "abstract" class or weather to use "Interfaces, 
    that is also a very common, confusing int the interviews as well, 
    
    and Remember that "Interfaces" are only for "Contract OR Specifications, 
    
    where incase of "Abstract" Class we can write a "Concrete" Behaviour as well, 
    in terms of a "Concrete" in the "Base Class",
    
    "Interfaces" there is " NO Concrete Implementation in the Base Class", 
    
    "Abstract Classes" Yes, They can be a "Concrete Implementation in the Base Class", 
    
    that the Basic Differents, 
    
    Moving On...... 
    
    From 
    
    Interface Bicycle
    {
        //declaring methods
    
        void applyBrake(int decrement);
        void speedUp(int increment);
    }
    
    
    We have created a "Child" Class here
    e.g.
    
    class MountainBike implements Bicycle
    {
        //it's has 3 property objects
        
        private int seatHeight;
        private int speed;
        private int gear; 
    
        //It's has a Constructor 
        
        public MountainBike(int startHeight, int startSpeed, int startGear)
        {
            this.seatHeight = startHeight;
            this.speed = startSpeed;
            this.gear = startGear;
        }
    
        This is the implementation of the "Base Class Implemented method"
        The "Base/Parent Class" it's " Interface Bicycle "
        e.g. 
    
        @Override  We are telling java that we are overiting this method into a base class, 
                   when we are using this annotation, 
        e.g. 
        " 
            @Override
            public void speedUp(int incrememt)
            {
                this.speed += increment;
            }
        ",
    
        @Override - We are telling java that we are overiting this method into a base class, 
                    when we are using this annotation, 
    
        public void applyBrake(int decrement)
        {   
            this.speed -= decrement;
        }
  
    }
   
    This "Child" Class which is again "MountainBike" 
    and it's, has 3/Three Different Properties, similar to the previous example, 
    it's has a "Constructor", 
    
    Remember again "Interfaces" Cannot be Initialized Directly, 
    so, we don't even have to call "super" Method here, 
    because, there is Nothing to Initialized, 
    
    We Initialize the Class to Print a State, which is where we are using "this." Key Word to get it from property
    State id denoted by the "properties", 
    But "Interfaces" will force us write a " public static final property and initialized it's value automatically
    So, we do not need a "Constructor" for "Interface", 
    becuase the is Nothing to Initialized, 
    
    Everything has been Initialized in terms of the variables;
    
    and the method are anywhere, just declared methods 
    e.g. 
    
      " void applyBrake(int decrement);"
    
      " void speedUp(int increment); "
    
    that why we don't need to call "super" here, 
    
    After that the moment we write this particular "Key Word" "implements" here..
    that How we will basically extend from the "Interface", 
    we use the "implements", 
    "Implements" is a Key Word 
    "Bicycle" is the Name of an "Interface", 
    if we write this here ... " implements Bicycle ", 
    then java is going to force us, to provide the "Implementation of these "Two" Methods,
    that are created method on MountainBike class, 
    
    On the "Bicycle Interface"
    e.g. 
    
    " void applyBrake(int drecement); "
    " void speedUp(int increment); "
    
    on the "Interface" Bicycle class,
    
    If we do this implements MountainBike: and we comment out these two methods:
    e.g. 
    
    "Defining Concrete Class Methods and this is a behaviour of the code, 
    
    "
    //    @Override  
    //    public void speedUp(int incrememt)
    //    {
    //        this.speed += increment;
    //    }
    
    //    @Override 
    //    public void applyBrake(int decrement)
    //    {   
    //        this.speed -= decrement;
    //    }
    "
    
    Which these methods it's comming from the "Base Class", a "Bicycle" Class
    and if we read out this error it's say's, 
    either we add and unimplemented method, or we make a MountainBike Class as "abstract" 
    there are two ways to fix this particular class, 
    
    similar to "abstract" class, 
    it's will force us to write the Implementation of the Base Class Declared methods, 
    
    Another thing which java will force us via some IDE as well, 
    is that we use this particular "Annotation"
    
    @Override - We are telling java that we are over writting this method from the "Base Class", 
                as they are on the "Child" Class" as "MountainBike" Class.
    e.g.
      "
        @Override   
        public void speedUp(int incrememt)
        {
            this.speed += increment;
        } 
    
        @Override - We are telling java that we are overiting this method into a base class, 
                    when we are using this annotation, 
    
        public void applyBrake(int decrement)
        {   
            this.speed -= decrement;
        }
      "
    
    Since "void applyBrake(int drecrement);" and "void speedUp(int increment);" Methods,
    where define here in the "Base Class" at a "Interface Bicycle",
    e.g.
    "
    Interface Bicycle
    {
        //declaring methods
    
        void applyBrake(int decrement);
        void speedUp(int increment);
        void setHeight(int newValue);
    }
    ",
    
    and this "Child" Class is suppose to provide the Implementation of the Methods by "@Overriding" them, 
    as we will talkt about "Annotations" in the next comming session.
    
    But for now, Remember that we need to this Annotation e.g. "@Override"
    on the Methods which has been taken from the "Base Class" such as "Bicycle" Interface" Class,
    to provide an Implementation. 
    
    e.g.
    
    public class MountainBike implements Bicycle 
    {
        //declaring property objects
    
        private int seatHeight;
        private int speed;
        private int gear;
    
        //declaring a constructor   
        public MountainBike(int startHeight, int startSpeed, int startGear)
        {
            seatHeight = startHeight;
            speed = startSpeed;
            gear = startGear;
        }
    
        //This are Concrete Implemation Methos 
    
        @Override
        public void seatHeight(int newValue)
        {
            seatHeighgt = startHeight;
        }
    
        "
        @Override   
        public void speedUp(int incrememt)
        {
            this.speed += increment;
        } 
    
        @Override - We are telling java that we are overiting this method into a base class, 
                    when we are using this annotation, 
    
        public void applyBrake(int decrement)
        {   
            this.speed -= decrement;
        }
    
        "Setter" Methods, if we want to Modify the Value or Change the Values on property Objects
    
        public void setGear(int newGear)
        {
            this.gear =  newGear; 
        }
    
        public void setHeight(int newHeight)
        {
            this.seatHeight = newHeight;
        }
        
        public void setSpeed(int speed)
        {
            this.speed = speed; 
        }
    
        "Getters" Method, we use it if we, want to retrieve the values from the properties objects
        
        public int getGear()
        {
            return gear; 
        }
    
        public int getSpeed();
        {
            return speed;
        }
    
        public int getSeatHeight()
        {
            return seatHeight; 
        }
    
    }
    
    and "Implementation" similar to what's we have seen before, 
    so, whats'ever "Value" we supply in the "applyBrake(int decrecrement);",
    the speed is going to get decrement by that particular "Value", 
    e.g.
    
    @Override
    public void applyBrake(int dercrement)
    {
        speed = speed - drecrement;
    }
    
    and incase of speed up, whats'ever "Value" we supply in the argument e.g. " int decrement ", 
    that Value is going to added to the Current Speed, and the speed is going to go up.
    
    e.g. 
    
    @Override
    public void speedUp(int decrement)
    {
        speed = speed - decrement;
    }
    
    Let's look at the Main Class" here,
    which is called "InterfaceDemo", 
    e.g.
    "
    public class InterfaceDemo
    {
            
    }, 
    
    it's has " public static void main" method, 
    
    " public static void main(String[] args)
      {
            
      }
    
    and here again we initializing a "Child" Class, 
    nothing strange here, 
    e.g.
    
    " MountainBike mountainBike = new MountainBike(20, 10, 1);"
    where we put the "Values" for: seatHeight is: 20, speed is: 10 and gear is 1;
    
    and we are using the "Getter Method" here 
    e.g. 
    
    " System.out.println(" The Gear is " + mountainBike.getGear()); "
    " System.out.println("  " + mountainBike.getSpeed()); "
    " System.out.println("  " +  mountainBike.getSeatHight()); "
    
    Because we have made everything as "private" on the "MountainBike" Class, 
    on Property Objects, Constructor,
    
    e.g. 
    
    //declaring property objects
    
        private int seatHeight;
        private int speed;
        private int gear;
    
    and Rest of the things are just here as is, we have the Getters" and "Setters"
    
    e.g. 
    
    We have "Setter" Methods, if we want to Modify the Value or Change the Values on property Objects
    
        //@param seatHeight the setGeat  to set
    
        public void setGear(int newGear)
        {
            this.gear =  newGear; 
        }
    
        //@param seatHeight the seatHeight to set
    
        public void setHeight(int newHeight)
        {
            this.seatHeight = newHeight;
        }
        
        //@param setSpeed the speed to set
    
        public void setSpeed(int speed)
        {
            this.speed = speed; 
        }
    
     We have "Getters" Method, we use it if we, want to retrieve the values from the properties objects
      
        // @return the seatGear
    
        public int getGear()
        {
            return gear; 
        }
    
        //@return the speed 
    
        public int getSpeed();
        {
            return speed;
        }
    
        //@return the Height
    
        public int getSeatHeight()
        {
            return seatHeight; 
        }
    
    We have Setters and Getters for all the properties, 
    and we are using those here, 
    so, we using just "Getter" methods to just get the "Values" of getGear(), getSeatHeight() and getSpeed(), 
    e.g. 
    
    e.g. 
    
    " System.out.println(" The Gear is " + mountainBike.getGear()); "
    " System.out.println("  " + mountainBike.getSpeed()); "
    " System.out.println("  " +  mountainBike.getSeatHight()); "
    
    and the we are applying the brake, 
    e.g. 
    
    " mountainBike.applyBrake(1);" 
    
    and then we are printing a current speed after applying the brake 
    
    Sytem.out.println("MountainBike after applying the brake is : " + mountainBike.getSpeed());
    
    and then we are using a "speedUp" method trying to increase the Current Speed MountainBike by 10, 
    and then printing the new getSpeed(); and trying to speed up again, 
    
    So, using the "applyBrake() and speedUp()" methods, 
    which are Concrete define in the Child as "MountainBike"
    by using this Override Annotations and these was the method which were "Declared" in the "Base Interface", 
    as "Interface Bicylcle", 
     
    and that all which is happening in the particular class, 
    
    
    
  
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
 
    
    
    
    
    
    
    
     
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
     
    
    
    
    
    
    
     */
}
