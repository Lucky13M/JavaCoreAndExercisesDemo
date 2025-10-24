/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package InterfaceDemo;



/**
 *
 * @author pc
 */
class MountainBike implements Bicycle
{
    //declaring the property object
    
    private int gear;
    private int speed;
    private int seatHeight;
    
    //Creating a consrtuction to initialize the property objects on variables that will contain values
    
    public MountainBike(int startGear, int startSpeed, int startHeight)
    {
        this.gear = startGear;
        this.speed = startSpeed;
        this.seatHeight = startHeight;
        
    }
    
    //Creating a define concrete method to speedUp the MountainBike
    //speed define method
    @Override
    public void speedUp(int increment)
    {
        speed += increment;
    }
    
    
    @Override
    public void applyBrake(int decrement)
    {
        speed -= decrement;
    }
    
  
    
    //Creating a define concrete to reduce the speed by applying brakes on MountainBike
    
   
//    //Creating the getters method, if the user want's to view the Values of this Object
  
   /*
    @param getting the speed 
   */
    public int getSpeed()
    {
        return speed;
    }
    
    /*
    @param getting the gear
    */
    public int getGear()
    {
        return gear;
    }
    
    /*
    @param getting the getSeatHeight
    */  
    public int getSeatHeight()
    {
        return seatHeight;
    }
    
    ///Creating a Setter Method if the userb want's to change the values of the property objects 
    
    //set/change the speed
    
    public void setSpeed(int speed)
    {
        this.speed = speed;
    }
    
    //set/change the gear 
    
    public void setGear(int newGear)
    {
        this.gear = newGear;
    }
    
     // set/chage the seatHeight 
    public void setSeatHeight(int seatHeight)
    {
        this.seatHeight = seatHeight;
    }
}
