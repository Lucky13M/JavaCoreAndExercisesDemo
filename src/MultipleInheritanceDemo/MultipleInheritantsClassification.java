/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MultipleInheritanceDemo;

/**
 *
 * @author pc
 */
public class MultipleInheritantsClassification 
{
    /*
    Let's get started with "Multiple Inheritants" in java Using "Interfaces",
    
    If we remember in the previous sessions, we said that "Multiple Inheritants, 
    is NOT possible in java, 
    and it's is NOT possible because of the "Diamond" problem, 
    or simple put a "One" "Child" cannot have two "Parents Classes",
    that, What's Java said.
    
    and let's understand Why This is a Problem.
    so, we have created a very simplistic Diagram to Demosntrate the Problem of "Multiple Inheritance, 
    and then we will see how we can solve that.
    
    
                            
                                                 SuperClass
    
                    
   error is going down                                                              error is going down
                                                    
    
    
                       ClassA                                                       ClassB
    
    
    
   error is goind down                                                              error is going down 
    
    
                                                 ClassC
    
    
    So, let's say we have a "ClassC" a Noble "Class" as a "Child Class",
    
    Then we Created Two "Parents" of "ClassC",
    
    So, basically "ClassC" is "extending" "ClassA", 
    
    And We also want the "ClassC" to "extend" "ClassB"
    
    " First of all it's Not possible in java. ", 
    and why it's Not possible, 
    
    It's because of that it's Can be a "SuperClass", 
    which is "extending" "ClassA" and "ClassB" as well, 
    
    So, we started with "ClassC", 
    we wanted "ClassC" to have to Two "Parents", which is A and B, 
    
    But A and B also had a "Common Parent" which is "SuperClass", 
    
    So, Now as we know that the "Child Classes", which is "ClassC" can see "Properties" of "Base Classes" as well, 
    which is "SuperClass", 
    
    Then if "ClassC", want's to Access Something from "SuperClass", 
    which "Router" should it's takes,
    
    should it's take this "Route" From "ClassC" to "ClassA to the "SuperClass", 
    Or
    should it's take this "Route" From "ClassC" to "ClassB" to the "SuperClass", 
    
    Thats is the "Problem" which do we call as the "Diamond" Problem,
    and that is the reason why java, prohebits using "Multiple Inheritance" Using "Classes", 
    
    So, that the "Problem Statement", that we don't have a clear Route, 
    to reach to the "SuperClass" from "Class",
    
    AND WE TRY TO SOLVE IT USING "INTERFACES" 
    
    Let's jump out to understand how do we solve it, 
    
    Here we have a prepared example for this particular problem and the solution it, 
    so, again we are using the "Same Bicycle and MountainBike" example for the sake of continuety, 
    
    we have creatted an "Interface" of "Bicycle" which is a "Base/Parent Class" as an Object,
    e.g.
    
    " Interface Bicycle()
      {
    
      }
    ", 
    
    which has two "Declaration Methods" which for:
    applying brake, 
    e.g. 
    
    " void applyBrake(int decrement); ", 
    and 
    " void speedUp(int increment); ", 
    
    This is a very simple "Interface", 
    
    and then we have a "MountainBike" "Class" which is a "Child Class, 
    
    which is implementing the "Bicycle" 
    e.g. 
    
    " class MountainBike implements Bicycle
      {
        
      }
    ",
    
    and providing and define the "Implementation Method" of "applyBrake()"
    and speedUp,
    e.g.
    
    "
    @Override
    public void applyBrake(int decrement)
    {
        this.speed -= decrement
    }
    
    @Override
    public void speedUp(int increment)
    {
        this.speed += increment;
    }
    ", 
    
    so, this is something which we have already seen in the previous example, 
    so nothing new here, 
    
    and then we have Setters and Getters of this "MountainBike" "Child Class", 
    
    The "Getters Methods", Getting the Values from the Constructor Method,
    within the property objects of the "MountainBike" 
    e.g. 
    
    "
    
    //@Return the seatHeight
    public int getSeatHeight()
    {
        return geatHeight;
    }
    
    //@Return the speed 
    public int getSpeedUp()
    {
        return speed;
    }
    
    //@Return the gear
    public int getGear()
    {
        return gear;
    }
    
    ", 
    
    The "Setters Method" 
    
    "
    
    //@Param seatHeight the SeatHeight to set 
    
    public void setSeatHeight( int seatHeight)
    {
        this.seatHeight = seatHeight;
    }
    
    //@Param speed the speed to set
    
    public void setSpeed(int speed)
    {
        this.speed = speed; 
    }
    
    //@Param gear the gear set 
    
    public void setGear(int gear)
    {
        this.gear = gear;
    }
    
    ", 
    
    It's has got Propeties of the Object which is "MountainBike, the Child Class, 
    e.g. 
    
    " 
    
    private int gear;
    private int speed;
    private int seatHeight;
    
    ", 
    
    and it's also have the Constructor Method, that will be used by the main method to provide values, 
    e.g.
    
    " 
    
    public MountainBike(int startSpeed, int startGear, int startSeatHeight)
    {
        this.gear = startGear;
        this.speed = startSpeed;
        this.seatHeight = starSeatHeight;
    }
    
    ", 
    
    And we have a "Main Class" 
    
    Where we can Initialized the "MountainBike"     
    
    e.g. 
    
    " 
    
    public class MultipleInheritantsDemo
    {
        //Initializing the values to the MountainBike Object 
    
        MountainBike mountainBike = new MountainBike(20, 10, 1);
    
        //Printing the values from the User, that stored object using the Getters method 
        System.out.println("The Gear is : " + mountainBike.getGear());
        System.out.println("The Speed is : "+ mountainBike.getSpeed());
        System.out.println("The Seat Height is : "+ mountainBike.getSeatHeight());
    
        //apply brakes to the MountainBike 
    
        mountainBike.applyBrake(2);
        System.out.println("The speed of the MountainBike after applying the brake is :" + mountainBike.getSpeed());
    
        //Increase the speed of the MountainBike 
    
        mountainBike.speedUp(10);
        System.out.println("The MountainBike new  Speed after incrementing is : " + mountainBike.getSpeed())
    }
    
    ", and get the gear, get the speed and get the seat height, 
    we have covered all of this, there is nothing new here,
    
    BUT NOW 
    
    " 
    
    Let's say we have a requirement, 
    That we have another "Interface" which is called "Vehicle", 
    
    e.g. 
    
    "
    
    public Interface Vehicle
    {
    
    }
    
    ",
    
    Our "MountainBike" - a " Child " Class, 
    
    Should "Extend" or "Implement" This "Interface" as well, which is "Vehicle" "Interface" Class, 
    
    e.g.
    
    "
    public Interface Vehicle
    {
        //A declared method called "canDrive();"
    
        void canDrive();
    }
    
    "
    
    Is that Possible?, 
    
    Let's try that, 
    
    Remember "MountainBike", was already implementing "Bicycle" "Interface", 
    e.g. 
    
    " class MountainBike implements Bicycle
      {
    
      }
    ", 
    
    What's if we want to have "Two Parents" of this "MountainBike" "Child Class", 
    
    Like we said previously that 
    "Interfaces"
    Does " SOLVE THE PROBLEM OF MULTIPLE INHERITANTS ", 
    
    So, let's see if it's does solve the "Problem", 
    
    so, we csn just say: 
    
    Vehicle here... 
    on
    
    " class MountainBike implements Bicycle, Vehicle
     {
    
     }
    ", 
    
    and see if the code compiles, 
    the code doesn't compile here, and the reason is pretty expected,  
    it's because Vehicle has a " Declared Method ",
    e.g. 
    
    " void canDrive(); "
    
    which is called " canDrive(); ", 
    and MountainBike Now Needs To Provide The "Implementation of that Particular Method
    e.g. 
    "
    @Override
    public void canDrive()
    {
        
    }
    ", 
    
    so, if we click on this ballon on " Add Implemented Method", just double click on that, 
    and we will get an empty method definition, 
    e.g. 
    
    "
    public void canDrive()
    {
        System..out.println("Mountain Bike can be driven");
    }
    ", 
    and let's put a sysout for "simplicity" and say mountain bike can be driven, 
    
    so, Code Now is Working Fine, 
    
    Now This Particular "Child Class" which is "MountainBike" has "TWO PARENTS",
    
    Which has a "Bicycle" Parent and it's also has a Vehicle Parent, 
    
    So, if "Bicycle" and "Vehicle", 
    would have been "Concrete Classes" that this would have caused an error, 
    because if we convert Vehicle Interface and Bicycle Interface into Class, 
    and if we go to MountainBike and change "implements" into "extends", 
    we get a whole lot's of errors, 
    Becuase we cannot extends from "Two Concrete Classes", 
    
    Now Bicycle and Vehicle are both Classes, 
    and MountainBike cannot do that because becuase java does "Not Support Multiple Inheritants From Classes", 
    
    But if we go back to the previous state, 
    To convert them back into "Interfaces" and "Implements" back here.. 
    everything goes fine, 
    so, using "Interfaces", We Can Implements Multiple Inheritance, 
    But using "Classes" We cannot do that.
    
    Let's Cover One More Interesting Senairo
    
    "
    What's if we have a Need to Extend From, 1 Interface and One More Class, 
    
    Is that Possible?
    
    Because we saw the Combination of Two Classes that was Not Possible, 
    
    We have seen the Combination of Two Interfaces which is Possible, 
    
    Now is its Possible to "extends" from the "Base/Parent" Class and implement an "Interface"?
    Let's see what's Happen if we try to do that, 
    
    "
    
    And we have Another Class, 
    This is not an "Interface", this is a called "TwoWheeler", 
    so technically speaking "MountainBike" is a Two Wheeler, 
    and at the same time "MountainBike" is also a "Vehicle", and "MountainBike" is also a "Bicycle", 
   
    e.g. 
    
    puclic class TwoWheeler
    {
        //Defining a Concrete Method 
    
         void canRotateTwoWheeler()
        {
            System.out.println("two wheeler can Rotate Two Wheels Together");
        }
    }
    
    ",
    
    So, what's if we have a Requirement that Our "MountainBike", 
    should also "extends" from "TwoWheeler" Class, 
    
    Can we do that? 
    
    Let's  see if we can do that, 
    
    we will just write "extends" TwoWheeler from the "MountainBike" Child Class,
    e.g.
    "
    class MountainBike implements Bicycle, Vehicle extends TwoWheeler
    {
    
    }
    ", 
    
    and Let's see if that works, Well it's Doesn't Work here.... 
    
    But Let's put it here... 
    e.g.
    "
    class MountainBike extends TwoWheeler implements Bicycle, Vehicle
    {
    
    }
    ", 
    
    Deos it's Work Now, Yes It's Works, 
    
    the is no compilation error here.. 
    which means java deos exept this particular construct 
    
    so, What's happen's here.. 
    
    first thing when we put this " extends TwoWheeler " after "implements"  java did not allow,
    which means that the "extends" Key Word  has to come right after the "Child Class", 
    it's cannot come after the "implements" Key Word, it's has to come right after the "Child Class", 
    That first thing,
    
    The second thing, 
    is a "Noble Class" a "Child Class" which is "MountainBike, 
    can "extends" from 1 Concrete Class and Can also "Implements" any number of "Interface", 
    as we see we have two "Interfaces", 
    so, now technically this "MountainBike" has Three/3 PARENTS, 
    
    It's Has "Concrete Class" "TwoWheeler" as the "PARENT", 
    It's has "Bicycle Interface" as a "PARENT", 
    And it's also has a "Vehicle Interface" as a "PARENT", 
    So, "3/Three PARENTS", 
    
    This basically justifies the "philosophy" or justify the concepts that a "Class" can "extends" from, 
    only and only one "Base Class" / "Parent Class", 
    But we can "implements" a number of "Interfaces", we can "Interfaces" as many as we want, 
    
    Number of "Interfaces is not a Restiction but Number of Conrete Classes is Restriction, 
    
    "Child Class" will have only one "Concrete Class", but can have number of "Interfaces" being implemented from,
    this particular class, 
    
    And then the " main method " 
    we can "Access" any of the "Vehicle" or "TwoWheeler" or "Bicycle" "Interfaces" and "Classes" Methods as well if we want to, 
    so, for example, 
    
    just type this variable name of the Object "MountainBike"
    as
    e.g. 
    "
    mountainBike.
    
   ", 
    
    we, can Access "canDrive()" method as well, 
    Now "canDrive()" was "implemented" in the "Vehicle" Interface or "Declared in the Vehicle Interface, 
    similary if we look for a "TwoWheeler" method, 
    Yes, we can see a "TwoWheeler" Class Method which say's it can Rotate Two Wheels,
    e.g.
    "
    mountainBike.canRotateTwoWheels();
    "
    
    so, we can call this particular method, which is coming from the "TwoWheeler" Class, 
    we can call e.g. MountainBike,canDrive();
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
                            
    
    
    */
    
}
