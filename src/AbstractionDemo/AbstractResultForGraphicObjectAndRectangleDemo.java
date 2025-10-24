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
public class AbstractResultForGraphicObjectAndRectangleDemo 
{
    public static void main(String[] args)
    {
        GraphicObject circle = new Circle();
        circle.draw();
        circle.resize();
        
        
        GraphicObject rectangle = new Rectangle();
        rectangle.draw();
        rectangle.resize();
    }
}
