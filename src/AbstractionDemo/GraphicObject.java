/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package AbstractionDemo;

import java.util.*;

/**
 *
 * @author pc
 */

//declaring an abstract method, to specify that this
public abstract class GraphicObject {
   
    //That a concrete method 
//    int x, y;
//   
//    void moveTo(int newX, int newY)
//    {
//        System.out.println("move to x :"+ x + " and y : " + y);
//    }
//    
    GraphicObject()
    {
        System.out.println(" Abstract Class");
    }
    
    //providing abstract propertiis method 
    abstract void draw();
    abstract void resize();
}
