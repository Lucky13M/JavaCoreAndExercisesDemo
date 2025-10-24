/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newprojectplan;

/**
 *
 * @author pc
 */
public class NonPrimitiveDataType {
    
    //NON-PRIMITIVE DATATYPE ARE BIT CUSTOME IN NATURE
      /*
        Its where we as devlopers have the liberty to define the nature of the datatype.
      */ 
    
    public static void main (String[] args)
    {
        /*
        When we talk about the Non-Primitive datatype,
        we talk about: ARRAYS, CLASSES, STRINGS,
        
        So, we are going to fucus on String and Array datatype,
        
        The first Non-Primitive datatype its will be String
          
        String is a special datatype, its customizable and its so special in nature the way its stores the value,
        they way its provide the operations and handlings support in the JDK.
        its a special data type.
        
        Its works if we want to store a complete name of somebody, then basically its a lots of characters together,
        than in that case we need a Datatype to store that sequence of characters and that whats string does,
        String can store a continues sequence of characters, 
        So basically we can call String as a character (Array), as its stores a continues sequency of characters. 
        remember we used (char) to store a single character. 
        */
        
        String str = "Lucky";
        /*Datatype  Variable_name or the name of the String = The Value
        
        //THIS STRING CAN REUSED THE SAME VALUE IN MULTIPLE TIMES.
        
          As we can see on the Value output its a contiues value of characters "ucky",
          The four characters which the String is going to contain.
        */
        
        //This is used to print the result of the variable name of the Datatype 
        System.out.println("My name is "+ " "+str);
         /*
          The is another way of creating String Variable value
        */
         
         //ANOTHER WAY OF CREATING A STRING DATATYPE
         
         String str1 = new String("Khumalo"); 
         
         //EVERYTIME WHEN WE CALL = new String() it is going to create a  new Object
           // Object its just a the memory block,
         
         System.out.println("My Surname is "+ " "+str1);
         /*
           The difference it that on the first String there is no ( New String("");
           as we can see that we are printing the same value.
         */
       
        
                              //ARRAYS
          /*
             Array is a Non-Primitve Datatype in java and its can store a continues sequency of ANYTHING,
             That anything can be numbers, can be characters, floating number as well,
             So, basically if we want to store a colletion or sequency of multiple values.
             
             We can do that with the help of Arrays
             its a non-primitive data structure which can store lots of values of similar type its also called:
             Homoginues data structure because its can only store same data type values, 
             The biggest way to indentify Array its the ( square brakets [] ) that means its an array variable.
             Array is the zero index based colletion data struture basically. 
          */
         
           //Declare an  Array Variable name
           int arr[];
           /*We created an integer type (int) and we gave an Array a varibale name (arr), as is it going to store integer values,
             because we specified the Datatype as an integers (int) and the moment we provide a square brackets that means its an Array. 
             So, we can declare an Array like this e.g int arr[];
           */
           
           //Assign the Size to the Array 
           arr = new int[2];
           /*So, we create a memory block that store two  integers at continues locations,
             Size is basically telling how many values this data structure of an Array is going to stor=-690 0   0  0d      */
           
           arr[0] = 0;
           /*
             The next thing about Array is that its store a value in a zero index location,
             The first location will be always at Array of zero and this is how we specify the location (arr[0])
             or index of the element which going to be stored as we installing 0, e.g arr[] = 0;  
           */
           
           arr[1] = 1;
           // The first index location of the Array is storing 1 or we can put sny values.
           
           //OUTPUT RESULT OF ARRAY VALUES
           
           System.out.println(arr); //we cannot put a variable name and print it
           
           /*The reason its because this is a non primitivee datatype 
             What it can do, its basically printing the memory fooprint of this Array
             there will be a strange hascode
           */
         
           System.out.println(""+arr[1]);
           
           /*
             If we want to print any particular value or element inside this Array, 
             then we can do that  by providing the index loaction of that element,//             g arr[1] = 1 as we ca  see the value its 1.
           */
    }
}
