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
class Bicycle {
  
    //Created the proteties of the Bicycle 
    protected int gear;
    protected int speed;
    
    
    //Creating a Consttruction that will be initialized with variable of the created proteties
    public Bicycle(int startGear, int startSpeed)
    {
        speed = startSpeed;
        gear = startGear; 
    }
    
    
    //Creating Two Implementation Concrete Methods that give the performance of a Bicycle
    
   //Apply the brakes of the bicycle 
    public void applyBrakes(int decrement)
    {
        speed -= decrement; 
    }
    
    //We apply the speed to increase the speed of the bicyle
    public void speedUp(int increment)
    {
        speed += increment;
    }
    
    /*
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
    
    and then we have three/3 methods here..
    
    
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
    */
    
    //Setters
    
    //@return gear
    public int getGear()
    {
        return gear;
    }
    
    //@Return speed
    public int getSpeed()
    {
        return speed;
    }
    
    //Getters 
    
    //@Param gear set 
    public void setGear(int gear)
    {
        this.gear = gear;
    }
    
    public void setSpeed(int speed)
    {
        this.speed = speed;
    }
}
