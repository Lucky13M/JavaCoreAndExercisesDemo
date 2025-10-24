/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolymorphismOrMethodOverloadingDemo.MethodOverridingDemo;

import PolymorphismOrMethodOverloadingDemo.MethodOverridingDemo.Bicycle;
import java.util.*;
/**
 *
 * @author pc
 */
class MountainBike extends Bicycle
{
    public int seatHeight;
    
    public MountainBike(int startSpeed, int startGear, int startSeatHeight)
    {
        super(startSpeed, startGear);
        this.seatHeight = startSeatHeight;
    }
    
    @Override
    public void setGear(int gear)
    {
        seatHeight = gear + 2;
    }
    
    @Override
    public void SpeedUp(int increment)
    {
        speed = speed + increment + 10;
    }
    
    @Override
    public void applyBrake(int decrement)
    {
        speed = speed - decrement - 10;
    }
    
    //@Param seatHeight the seatHeight set
    public void setSeatHeight(int newSeatHeight)
    {
        this.seatHeight = newSeatHeight;
    }
    
    //@Return 
    public int getSeatHeight()
    {
        return seatHeight;
    }
 
}
