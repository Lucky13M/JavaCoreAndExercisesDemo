/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EnumeratedTypesDemo;

/**
 *
 * @author pc
 */
enum Color 
{
    RED("Red"), GREEN("Green"), BLUE("Blue");
    
    private String value;
    
    //Constructor Method
    Color(String value)
    {
        this.value = value;
    }
    
    //@Return value 
    public String getValue()
    {
        return value;
    }
    
    //@Param value set the value 
    public void setValue(String value)
    {
        this.value = value;
    }
   
}
