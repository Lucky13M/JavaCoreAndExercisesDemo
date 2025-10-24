/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InheritanceDemo;

/**
 *
 * @author pc
 */
public class InheritantsMountainBikeResultConnectedWithBicycleDemo {
    
    public static void main(String[] args)
    {
        MountainBike mountainBike = new MountainBike(20, 10, 1);
        System.out.println("The Gear number is: "+ mountainBike.gear);
        System.out.println("The Speed of the Mountain Bike is: "+ mountainBike.speed);
        System.out.println("The Seat Height of the Mountain Bike is: "+ mountainBike.seatHeight);
        
        //we can also apply the brakes by calling applybrake method
        
        mountainBike.applyBrakes(2);
        
    
        
        System.out.println("The Mountain Bike after applying the Brake is : " + mountainBike.speed);
        
        System.out.println(mountainBike.toString());
        
   /*
        "Invoke"
    
    Now Let's Look at how do we "Invoke" this Particular Child Class, called "MountainBike"
    
    so, for that wee have created a simple class name as "InheritanceDemo" 
    which has a public static void main method, 
    which will print the result from "Child and Parent Class" by using Objects.
    e.g.
    
    
    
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
    
    
    
    
    
}
