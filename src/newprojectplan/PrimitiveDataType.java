/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newprojectplan;

/**
 *
 * @author pc
 */
public class PrimitiveDataType {
    
    //PRIMITIVE DATATYPE ARE DEFAULT SUPPORTED BY JAVA  
    
    public static void main(String[] args)
    {
        /*
             So, Java have these Primitive Data Type, some of them stored numberS,
             Boolean Values and some are characters
        
            The Data Type which some of them stored numbers or numerical values are:
        
            This is based on whats Size of a variable will contain
        
             Byte - Shortest possible data type values which you can use in java 
                    to store numbers within the range -128 to   +127, the range is very small
                    we provide this data type just to save memory or to stored numbers with small values
                    byte data type will required less memory to be used to stored values
          
             Short - It's bigger then Byte - The range of this a Short - Data Type variables 
                     will range from - -32678 to +32767.
          
             int - You can use this Data Type to store even Larger Values.
        
             Long - It's even Bigger than Int Data Type, and its used to store bigger values
          
        
             THESE TWO PRIMITIVE DATA TYPE HAVE BEEN CREATED FOR THE USE CASES, 
              WHERE WE STORE NUMERIC VALUES AND THEY CAN ALSO MAINTAIN THOSE POSITIONS IN DECIMAL VALUES   
          
             float - So, we use float for the use cases, where you want to store numeric values,
                     which have decimal representation of the values
                     and we can see that the float can store a smaller decimal representation values,                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               .
       
             double - it store a bigger decimal representation values. just incase if we have 
                      bigger decimal  representation values, we should use double.
        
             THE NEXT THING IS BOOLEAN
        
             boolean - which used to stored  boolesn values, so boolean values can be eiather True or Fales,
                       so there are only two possible values.
        
             AND THE WE HAVE CHAR
         
             char - it used to store on;y characters values, and its 16 bits to store the value, 
                    why it stored 16 bits its because its stored unircon representation,
                    and unircon its the representation which can accepted across platforms. 
            
        */
        
        //Creating a short simple of Variable for each data type snd then printing them
        
        char a = 'A';
        
        byte b = 2;
        
        short s = 22;
        
        int i = 45;
        
        float f = 6.12356744f;
        
        double d = 4.2345433453d;
        
        boolean  t = true;
        
        //AND THEN WE PRINT ALL OF THESE PRIMITIVE DATA TYPE VARIABLES VALUES
        
        System.out.println("The caharacter its"+" "+a);
        System.out.println("The Byte its"+" "+b);
        System.out.println("The Short its"+" "+s);
        System.out.println("The Integer its"+" "+i);
        System.out.println("The Float its"+" "+f);
        System.out.println("The Double its"+" "+d);
        System.out.println("The Boolean its"+" "+t);
    }
    
}
