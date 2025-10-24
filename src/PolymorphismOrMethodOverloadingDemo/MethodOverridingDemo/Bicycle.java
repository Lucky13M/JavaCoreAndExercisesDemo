/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolymorphismOrMethodOverloadingDemo.MethodOverridingDemo;

import java.util.*;
/**
 *
 * @author pc
 */

class Bicycle 
{
    protected int speed; 
    protected int gear;
    
    public Bicycle(int startSpeed, int startGear)
    {
        this.speed = startSpeed; 
        this.gear = startGear; 
    }
    
    public void SpeedUp(int increment)
    {
        this.speed += increment;
    }
    
    public void applyBrake(int decrement)
    {
        this.speed -= decrement;
    }
    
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
    
    //@Param speed the speed set 
    public void setSpeed(int speed)
    {
        this.speed = speed;
    }
    
    //@Param gear the gear 
    public void setGear(int gear)
    {
        this.gear = gear;
    }
}
