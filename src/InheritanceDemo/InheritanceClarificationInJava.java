/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InheritanceDemo;

/**
 *
 * @author pc
 */
public class InheritanceClarificationInJava {
    
    /*
    Let's get started with "Inheritance"  in java, 
    so, "inheritance" basically is one of the most important "Properties",
    of any "Object Orientated Programming Language, 
    it's basically a "Concepts", and the "Concepts" say's that,
    what's we have a senarior, 
    where we want "Multiple Classes" to "Share" "Similar Behaviour" and "Similar Properties", 
    
    Let's understand this with the help of an example, 
    Let's take example of a Bank, 
    when we go into a Bank, To Open an Account, 
    we have "Multiple Types" of Acoounts, they can be a "Savings Account", it's can be a Type of Current Account, 
    or it's can be a different offering for "POST" an Account and Commicial Accounts such as for a Business, 
    then we may also have Loan Accounts, which are having different kind of "Properties", 
    
    so, all of these Typs of Accounts, are still Techically Accounts, 
    and they will "Share Some Similar Properties",
    
    for example,
    All of them will have to maintain, some sort of an "Interest Rate", for example, 
    all of them will be used to either "Deposit Money" or "Withdraw Money", 
    they will be some kind of similarity across all of these Types of Account Classses, 
    but at the same time, they will also be "Some sort of differentiality among these classes, 
    the way we will Calculate the Interest Rate for a Current Account, 
    will be different from the way we Calculating the Interest Rate for the Savings Account, 
    
    and same upplies for Promotion Accounts, Loan Accounts etc, 
    
    so, we see that we have "Some Common Behaviour", but at the very same time, 
    we also have "Some Different Behaviour", 
    
    so, when'ever we have such senarior, 
    always think about applying the "Concepts of Inheritants" on our Application.
    
    There is another simple way to sport wheather "Inheritance" can be used at the particular place or not, 
    "Inheritance" is also called " Is A RelationShip", 
    so, when'ever we read the Requirements from a cross talk, 
    just try to find the words which used these particular phrase "Is A", 
     
    for example,
    
    Car "Is A" Vehicle, 
    Savings Account "Is A" Type of a Account, 
    
    similary we will find many other types of similr examples, 
    so, when'ever we see that "Is A" RelationShip Between Two Different Kinds of Objects,
    Or Two Different Kind of Entities,
    that means they might be "Inheritance" RelationShip being applied Between Them.
    
    and that how we will sport the usage of "Inheritance" 
    
    so far, we understand this "Concepts" that they will be some sort of relationship between two classes, 
    what's will be the RelationShip?
    
    The RelationShip will be Of "Parent", "Child" Type, 
    they will be a "Parent" Class, some people called that as "Base/Super/Parent Class Type", 
    and then they will be a "Child" Class Type, 
    the "Child" Class will be "Inheriting" the "Properties" and the "Behaviours" From the "Base or Parent" Class, 
    
    we will be using "Base Class" and "Parent" Class terms interchangebly during the session,
    
    but the basic idea and the basic, it's that it's provides like that only, 
    that they will be a "Child" Class and the will be a "Parent" Class, 
     
    and the "Child" Class is "Extending" from the "Parent" Class, 
    we must remember the word "extends" because we going to use that, 
    
    The Java Plaform Class Hierachy
    This how we can conceptulized it, 
    
    to will have a "Base Class" or "Parent" Class or "Objects" 
    and then we can have "Multiple Childrens" of it, 
    then those "Children" can have again have thier "Own Childrens", 
    and so and so forth...
    
    so, this Hierachy, this whole "Inheritance Hierachy", can go as deep as want it to be, 
    
    "Parent Class" 
    
    Now Let's have a look at the "Parent Class"
    
    Let's understand this with the help of an example on "Bicycle Class"
    
    So, for this particular case, 
    we have created a simple class, which we will be using to Demonstrate the Relationship Inhreritance", 
    
    And we are taking this simple example of a "Bicycle", 
    so, a Bicycle again is a very generic definition of any two Wheels, 
    and Bicycles can have "Multiple Types", where we can have "MountainBike" or "CityBike", 
    or they can be "Multiple Different Types of Bikes", 
    but all of these "Bikes" will have "Some Similar Properties"
    
    For example, all of them will have " Two Wheels", all of them will have a "Seat", 
    all of them will have "Brake", and all of them will have some of sort "Speeding" Mechanism, 
    waether they can "Accerate" or "Deaccerate", so they will be some commonality, 
    
    but at the same time a "MountainBike" FeatureS might be very different from a "CityBkike" Features, 
    a "MountainBike" Features might have "gears" for example, 
    
    then the "CityBike" might not have "gears", because we don't need that much of a variation, 
    in inclenation and decleration when we drive down the road. 
    
    we are trying to conceptalized the same example here..
    where we created a Class called "Bicycle" 
    
    and we have define Two = "Properties", in the Bicycle Class, which is 
    
    protected int gear;
    protected int speed;
    
    we will come back to "protected" for a moment, 
    
    so, we have "Two Properties" which is "gear" and "speed"
    
    and we have a "Constructor" 
    
    public Bicycle(int startGear, int startSpeed)
    {
        gear = startGear;
        speed = startSpeed;
    }
    
    where we are initializing the " int startGear ", "int startSpeed", 
    
    and then we have implemented three/3 concrete methods here..
    
    
    public void setGear( int newValue)
    {
        gear = newValue;
    }
    
    public void applyBrake(int decrement)
    {
        speed -= decrement;
    }
    
    public void speedUp(int increment)
    {
        speed += increment;
    }
    
    when we apply brake, the speed is going to get reduced, 
    that why we see " minize equal to unit operator " e.g " -= ", 
    
    and we trying to speed up,the speed is going increased, 
    thay why we are using a " plus equal to unit operator" e.g " += ", 
    
    so, when we use the "Method" "speedUp", 
    the speed is going to be increased by the value we are supplying in the method e.g. "(int increment)"
    
    similary when we apply the brake, the speed is going to get reduced by the amount we supply in the method, 
    e.g (int decrement), 
    
    and that is our "Base Class" - Bicycle name of the class, 
    and we define two "Properties" in the Bicycle class, are:  protected int gear; and protected int speed,
    with the "Initialized Constructer" e.g. " public Bicycle(int startGear, int startSpeed)
                                             {
                                                gear = startGear;
                                                speed = startSpeed;
                                             }
                                              "
    and "Three Methods", 
    
    "Child Class"
    
    Now Let's have a look at the "Child Class", 
    
    e.g 
    
    class MontainBike extends Bicycle
    {
    
        protected int seatHeight;
    
        public MountainBike(int startHeight, int startSpeed, int startGear)
        {
            super(startGear, startHeight);
            seatHeight = startHeight;
        }
    }
    
    so, the way we will define the "Inheritance" Relationship in java, 
    is by using this "extends" Key Word, 
    
    remember we have told to remember the "extends" Key Word, 
    
    so, what's we will do, we will write our class name as usuall,
    e.g.
    
    "class MountainBike" and then we will use "extends" Key Word, and the we will use the "Parent Class" "Bicycle",
    or the "Base Class" name,
    e.g.
    
    " class MountainBike extends Bicycle
      {
    
      }
    "
    
    and here we are providing an "Additional Property", 
    
    Note: "Remember the whole Commonality verses Differentiality Equation", 
    
    so, a "MountainBike" might have an extra "property" to "adjust the Seat Height",
    
    so, that the extra "property" which "MountainBike" is having, 
    and then since This "MountainBike" is extending or "extends" the "Bicycle Class", 
    
    This "MountainBike" has the "Responsibility" to "Initialized" the as well "Bicycle Class", 
    and the way it's will full-fill that "Responsibility", 
    is by "Taking All the Arguments of Bicycle" Class, 
    plus the "MountainBike" Class and it's "Constructer",
    
    e.g. MountainBike Constructor Example
    
    public int seatHeight;
    
    " public MountainBike(int startHeight, int startGear, int startSpeed)
      {
    
            super(startGear, startSpeed);
            seatHeight = startHeight;
      }
    "
    
    and that why we see 3/Three Different "Properties" here..
    e.g " (int startHeight, int startSpeed, int startGear) ", 
    
    as "int startHeight" Property, which is the "Property" of This particular "MountainBike" class, 
    which is the " int seatHeight; " 
    
    and then we see the "int startSpeed, and int startGear" Properties,
    which directly are NOT available in this "MountainBike Class", 
    
    But This Class which is "MountainBike Class" is "Inheriting" Those "Properties" from the "Base Class",
    
    Remember the Key Word "Inheritance" here... 
    
    and then want's we do that,
    How do we do "Initialized" the "Base Class Constructer" or the "Parent Class Constructer"?
    
    is by calling the " super() " Method, 
    this is again a "Key Word" in java, 
    and we will use This " super Key Word", 
    to reffer to "Base Class Constructer" or the "Parent Class Constructer" in this ways, 
    e.g. " super(startGear, startSpeed); "
    so, what's we will do, is that we will write "super" 
    and supply the Arguments which is required by the "Base Class Constructer", 
    
    if we go beck to the "Bicycle Class"
    the "Base Class Constructer" Requires Two Arguments, it's "int startSpeed" and "int startGear", 
    e.g. 
    
    protected int gear;
    protecte int speed;
    
    " public Bicycle(int startSpeed, int startGear)
      { 
            speed = startSpeed;
            gear = startGear;
      }   
    "
    
    and come to to the "MountainBike" Class,
    to write "super(startSpeed, startGear) " in the "Child Class Constructer", 
    
    so, what'ever we got here.. in the Constructor From MountainBike, 
    e.g. " public MontainBike(int startHeight, int startSpeed, int startGear)"
    
    and java will automatically take care of invoking, 
    we are supplying those values as is.. To "super" e.g. "super(startSpeed, startGear), 
    
    
    this particular Bicycle Constructor,
    
     "
    public Bicycle(int startGear, int startSpeed)
    {
        gear = startGear;
        speed = startSpeed;
    } 
    "
    the Moments it's encounters this kind of statement,
    e.g. 
    
    super(startSpeed, startGear);
    
    another thing to notice is that, This "super" Key Word, or "super" statement, 
    Has to be the First Statement inside our Constructor, 
    we must remember that, whe'ever we are dealing with "Inherintance", 
    
    e.g. " class MountainBike extends Bicycle " 
    
    and when'ver we have to "Initialized" the "super" Class Constructor" or the "Base Class Constructor" 
    we must used a "super" constructor envocation, e.g. super(startSpeed, startGear);
    as the very First Statement inside our "Child Class Constructor", 
    otherwise Java will NOT compile the Program, 
    
    and then we will initialized the "Local Variable" of "Child" Class
    e.g. 
    
    seatHeight = startHeight;
    
    we can also should call this as "this.seatHeight = startHeight;"
    remember we discussed about "this" in this a proccess session. 
    
    and then it's just had a Method of setHeight:
    e.g 
    
    public void setHeight(int newValue)
    {
        seatHeight   = newValue;
    }
    
    and the is "No Extra Method" that this MountainBike is providing, 
    but this "MountainBike" will have an "Access" to all the "Methods" which have been provided here on Base Class,
    e.g. 
    "
      public void setGear( in newValue)
    {
        gear = newValue;
    }
    
    public void applyBrake(int decrement)
    {
        speed -= decrement;
    }
    
    public void speedUp(int increment)
    {
        speed += increment;
    }
    "
    
    and all the "Properties", 
    e.g. 
    "
    protected int gear;
    protecte int speed;
    "
    
    This "MountainBike" can "Access" everything from the "Bicycle Class", 
    and that the whole idea of "Inherintance", 
    that the "Child Class" can "Access" the "Properties" of the "Base Class" by "extends" the "Base Class", 
    
    "Invoke"
    
    Now Let's Look at how do we "Invoke" this Particular Child Class, called "MountainBike"
    
    so, for that wee have created a simple class name as "InheritanceDemo" 
    which has a public static void main method, 
    which will print the result from "Child and Parent Class" by using Objects.
    e.g.
    
    "Maon Method" 
    
    public class InheritanceDemo
    {
            public static void main(String[] args)
            {
    
            MountainBike montainBike = new MountainBike(20, 10, 1);
    
            System.out.println("The Gear is "+ moountainBike.gear);
            System.out.println("The Seat Height is  "+ mountainBike.seatHeight);
            System.out.println("The Speed is  "+ mountainBike.speed);
    
            mountainBike.applyBrake(1);
            System.out.println("Bike speed after applying brake is: "+ mountainBike.speed);
    
            }
    
    }
    
    and then we are "Initializing" the "MountainBike Class", 
    e.g.
    
    " MonuntainBike mountainBike = new MountainBike(20, 10, 1);"
    
    and we supplying 3/Three Values, 
    e.g. 
      " = new MountainBike(20, 10, 1); "
        20  - the 20 goes to startHeight, 
        10 - the 10 goes to Speed
        1 - the 1 goes to Gear
    
    and how we setting up the "Values", 
    so, when we call this Particular Constructor here, e.g. " MountainBike mountainBike = new MountainBike(20,10.1) ", 
    
    the "MountainBike Constructor" e.g. 
    
    " public MountainBike(int startHeight, int startGear, int startSpeed)
      {
    
            super(startGear, startSpeed);
            this.seatHeight = startHeight;
      }
    "
    
    is going to get called, 
    and which in term is going to call the "Base Class", or the "Bicycle Construtor as well,
    and everything will be set accordingly, 
    
    and the let's try to "Access" the "gear property", 
    remember "gear" is not directly available in the "MountainBike Class", 
    but we are still able to do "mountainBike.gear", because "Child Class" can "Access", "Parent" Class properties
    similary samething goes for "speed" as well, 
    and "seatHeight" is "Local Property" of this particular class which is "MountainBike" Class as "Child",
    so, it's it will any ways be accessable, 
    so, I can "Access" all the "Properties" of the "Base Class" and "Child Class" it's self, seemlessly without
    any differentiation, 
    
    Now Let's try to call a "Method" 
    
    so, here we are calling the "Method" "applyBrake( int value)",
    remember applyBrake was defined in the "Base Class", NOT in the "Child Class" 
     e.g. 
    "
    public void applyBrake(int decrement)
    {
        speed -= decrement;
    }
    "
    
    so, we are calling the applyBrake method, 
    and we want to "Reduce" the speed, the current speed by 1, e..g "applyBrake(1)"
    e.g 
    " mountainBike.applyBrake(1)",
    and then we printing the "Current Speed"
    and then when we apply the "Brake", 
    let's go back to the applyBrake() method, 
    the logic, 
    e.g. 
    "
    public void applyBrake(int decrement)
    {
        speed -= decrement;
    }
    "
    is that whats'ever is the "Current Speed", "Reduce" it by the "Value" we supply in the Method, 
    e.g. 
    " int decrement " 
    so, if we supply 1 the entered "Value", 
    it's goig to speed = speed - 1
                 speed = 10 - 1;
                 speed = 9;
    and the becomes the "Current Speed", 
    if we supply 5 here. then the current speed is going to be 5,
    and we saying that "System.out.ptintln(" Bike Speed afte applying Brake  is: " + maountain.speed);", 
    
    and similary we can "Access" method of the "Base Class" as well this is the Power of "Inheritance".
    
    and one more thing which we said we will come back to,  is around the usage of "protected" "Access Modfifier"
    rememeber when we discussed about the "Access Modifiers" in the previous session, 
    we said that "protected" is used when we are dealing with "Inheritance"
    that when'ever we define something as "protected" it's will be available, 
    to accessable in the child classes of the base class, 
    
    so, if we define this particular variable e.g. " int gear "  as "protected" 
    e.g. " protected int gear; " 
    then this particular property will be accessable in the "Child" class or "MountaiBike Class as well,
    
    Let's play around this, 
    " protected int gear; " 
    and make it "private" 
    e.g. 
    " private int gear; "
    and see what's happens, 
    
    so, if we make this "private" e.g. " private int gear; ", 
    now when we say " private " the scope of this particular variable is in within the "Class",
    and nobody outside the class will be able to see it, 
    
    and we can see the effect of it 
    e.g.
    
    "System.out.println("Gear is: "+ mountainBike.gear); " 
    we can see an error being comming here in "Inheritance" Demo class,
    because now " mountainBike Object" cannot access the gear property, 
    because the gear property is defined on the "Base Class" and it's is "private",
    that why the "Child" class now or "MountainBike" class cannot access the property gear, 
    and the moment we make it back to "protected",
    it's will be accessable the error is gone, so there is no red line, 
    
    so, that how we can use "protected" Access Modifier, 
    it's is always recommended to use them, when we write any kind of "Inheritance" Logic, 
    and an "Inheritance" Logic as well intentionally, if we want to hide a particular property
    from the child classes, just make it "private", 
    
    and that all we want to cover in this particular session, 
    where we dive deep into the concepts of "Inheritance", 
    we had a look at an example using bicycle and mountain bike kind of constructor, 
    and we can apply the very same kind of constructor of other kind of business requirements.
    remember the "Is Relationship",     
    
    */
    
}