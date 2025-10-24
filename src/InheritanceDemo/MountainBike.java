/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InheritanceDemo;

import java.util.*;

/**
 *
 * @author pc
 */
class MountainBike extends Bicycle {
    
    public int seatHeight; 
    
    public MountainBike(int startHeight, int startGear, int startSpeed)
    {
        super(startGear,startSpeed);
        this.seatHeight = startHeight;
        
    }
    
    //As we edit the MountainBike a Seat Height, and we will allow the user to udjust the seat height.
    //Defining Implementation Concrete Method, 
    
    public void setHeight(int newHeight)
    {
        seatHeight = newHeight; 
    }
    
      @Override
      public String toString()
      {   
            return("The height is: "+ this.seatHeight + " and the Gear is: " + this.gear + " as the Speed is "+ this.speed );
      }
    
    /*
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
    
    we are supplying those values as is.. To "super" e.g. "super(startSpeed, startGear), 
    and java will automatically take care of invoking, 
    
    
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
    
    
    */
    
}
