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
public class Circle extends GraphicObject{
    
    @Override
    void draw()
    {
        System.out.println("Drawing a Circle");
    }
    
    @Override
    void resize()
    {
        System.out.println("Resizing a Circle");
    }
}
