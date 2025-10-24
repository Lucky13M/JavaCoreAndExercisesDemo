/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MultipleInheritanceDemo;

import java.util.*;
/**
 *
 * @author pc
 */
class MountainBike extends TwoWheels implements Bicycle, Vehicle
{
    //Declaring property Object
    
    private int speed;
    private int gear;
    private int seatHeight;
    
    //Creating a Constructor
    
    public MountainBike(int speed, int gear, int seatHeight)
    {
        this.speed = speed;
        this.gear = gear;
        this.seatHeight = seatHeight;
    }
    
    //Defining The Implementation of Concrete Methods
    
    @Override
    public void applyBrake(int decrement)
    {
        this.speed -= decrement;
    }
    
    @Override
    public void speedUp(int increment)
    {
        this.speed += increment;
    }
    
    //Getter Methods 
    
    //@Return speed   
    public int getSpeed()
    {
        return speed;
    }
    
    //@Return gear  
    public int getGear()
    {
        return gear;
    }
    
   //@Return seatHeight   
    public int getSeatHeight()
    {
        return seatHeight;
    }
    
    //Setter Methods
    
    //@Param gear the gear set   
    public void setGear(int gear)
    {
        this.gear = gear;
    }
    
    //@Param speed the speed set  
    public void setSpeed(int speed)
    {
        this.speed = speed;
    }
    
    //@Param seatHeight the seatHeight set   
    public void setSeatHeight(int seatHeight)
    {
        this.seatHeight = seatHeight;
    }
    
    //toString Method 
    @Override
    public String toString()
    {
        return("The Gear is: "+ this.getGear() + ", while the speed is : " + this.getSpeed() + ", and Seat Height is : " + this.getSeatHeight());                       
    }

    @Override
    public void canDrive()
    {
        System.out.println("The Mountain Bike can be driven");
    }
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
}
