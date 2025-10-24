/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolymorphismOrMethodOverloadingDemo.MethodOverridingDemo;

import PolymorphismOrMethodOverloadingDemo.MethodOverridingDemo.MountainBike;
import PolymorphismOrMethodOverloadingDemo.MethodOverridingDemo.Bicycle;
import java.util.*;
/**
 *
 * @author pc
 */
public class MethodOverloadingDemoOfBicycleAndMountainBikeOfInheritance 
{
    public static void main(String[] args)
    {
        
        Bicycle bicycle = new Bicycle(10, 1);
        
        System.out.println("The Details of Bicycle ");
        System.out.println("");
        
        System.out.println("The Bicycle Gear is : " + bicycle.gear);
        System.out.println("The Bicycle Speed is : "+ bicycle.speed);
        
        System.out.println("");
        
        bicycle.applyBrake(1);
        System.out.println("The Speed of the Bicycle after applying brake is : "+ bicycle.speed);
        
        System.out.println("");
        
        bicycle.SpeedUp(10);
        System.out.println("The Traveling Speed of the Bicycle after applying brake is :  " + bicycle.speed);
        
        System.out.println("");
        System.out.println("");
        
        System.out.println("The Details of Mountain Bike ");
        
        
        Bicycle mountainBike = new MountainBike(50, 50, 3);
        System.out.println("");
        System.out.println("The Gear of the Mountain Bike is : "+ mountainBike.gear);
        System.out.println("");
        System.out.println("The Speed of the Mountain Bike is : "+ mountainBike.speed);
        
        mountainBike.applyBrake(1);
        System.out.println("The Mountain Bike Speed after applying brake is : "+ mountainBike.speed);
        System.out.println("");
        mountainBike.SpeedUp(10);
        System.out.println("The Mountain Bike Speed after speeding speed is : " + mountainBike.speed);
        System.out.println("");
        
    }
    
}
