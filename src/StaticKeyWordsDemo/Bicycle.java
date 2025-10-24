/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StaticKeyWordsDemo;

import java.util.*;
/**
 *
 * @author pc
 */
class Bicycle 
{
    static
    {   
        System.out.println("Initializer Code");
    }
    
    private int gear;
    private int speed;
    static int NumberOfBicycles = 0;
    
    
    
    public Bicycle(int startGear, int startSpeed)
    {
        this.speed = startSpeed;
        this.gear = startGear;
        
        ++NumberOfBicycles;
        
    }
    
    //Concrete Methods
    public void applyBrake(int decrement)
    {
        this.speed -= decrement;
    }
    
    public void SpeedUp(int increment)
    {
        this.speed += increment;
    }
    
    //@Return gear
    public int getGear()
    {
        return gear;
    }
    
    //@Return speed
    public int getSpeed()
    {
        return speed;
    }
    
    //@Param gear the gear set 
    public void setGeat(int gear)
    {
        this.gear = gear;
    }
    
    //@Param speed the speed set
    public void setSpeed(int speed)
    {
        this.speed = speed;
    }
    
    //ToString Method 
    @Override
    public String toString()
    {
        return ("The Speed of a Bicycle is : "+ speed + " , and the gear is: " + gear);
    }
  
 
     
}
