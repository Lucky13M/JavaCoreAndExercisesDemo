/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package MultipleInheritanceDemo;
/**
 *
 * @author pc
 */
public class MountainBikeMultipleInheritanceWithInterfacesNotClassesDemo
{
    public static void main(String[] args)
    {
        MountainBike mountainBike = new MountainBike(20, 10, 1);
        
        System.out.println("The Details of the Mountain Bike :");
        System.out.println();
        
        System.out.println(mountainBike.toString());
        
        System.out.println();
        //apply speed 
        mountainBike.speedUp(10);
        System.out.println("The Mountain Bike Increased the Speed with : " + mountainBike.getSpeed());
        
        System.out.println();
        
        //apply brake
        mountainBike.applyBrake(1);
        System.out.println("The Mountain Bike Decreased the Speed with : " + mountainBike.getSpeed());
        
        System.out.println("");
                
        mountainBike.canDrive();
        
        System.out.println("");
        
        mountainBike.canRoatateTwoWheeler();
        System.out.println("");
        
        
        
    }
    
}
