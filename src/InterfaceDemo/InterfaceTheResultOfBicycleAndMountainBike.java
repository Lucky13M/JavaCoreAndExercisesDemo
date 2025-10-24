/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfaceDemo;



/**
 *
 * @author pc
 */
public class InterfaceTheResultOfBicycleAndMountainBike 
{
    public static void main(String[] args)
    {
        //We bring back the Child Class name "MountainBike" Object and put the values of the MountainBike
        
        MountainBike mountainBike = new MountainBike(20, 10, 1);
        
        //Printing the result one by one and we will use get method, as we do have getters method 
        
        System.out.println(mountainBike.getSpeed());
        System.out.println(mountainBike.getGear());
  //      System.out.println(mountainBike.getSeatHeight());
        
        //Bringing the two methods from base class, which is apply brake to "brake the car",
        // and increase the speed of the car by inserting values 
        
        
        mountainBike.applyBrake(2);
        
        System.out.println("The speed after applying the brake is: "+ mountainBike.getSpeed());
        
        
        //Increasing the speed of the car 
        
        mountainBike.speedUp(10);
        System.out.println("The  MountainBike new speed after increasing its : " + mountainBike.getSpeed());
        
        
    }
    
}
