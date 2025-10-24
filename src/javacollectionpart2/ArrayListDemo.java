/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacollectionpart2;

import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author pc
 */
public class ArrayListDemo {
    
    /*
    
    "ArrayList"
    
    Let's get started with "ArrayList" in java,
    so, when we talk about "ArrayList", we are technically talking about the "List",
    in the previous session, we covered in details about various implementation  of "List" "Interface",
    which will "ArrayList" and "LinkedList", 
    
    and today's session, we will be focusing only on the "ArrayList",
    
    "ArrayList" Class,
    
    An "ArrayList" basically, an "Array" base implementation of a "List",
    it's an index base implementation,
    so we can access the elelements based on thier index position, 
    we can directly access any element, if we know it's index, 
    it's accept any kind of duplicate as well,
    
    and by default, it's not "Threath-ith",
    
    if Two "Threath-ith" are trying to access the same collection and the same time,
    or maybe trying to modify the collection, than we will get inconstance behaviuor, 
    so, that was about the basic description of "ArrayList",
    that it's provide lot's of interesting utilities, mehods as well for adding elements,
    ...... multiple elements,  or removing elements, or fetching an element from the "ArrayList",
    we will cover  those methods in details demo. 
    
  
    Let's switch to the Demo "ArrayList" 
    
    It's an "ArrayList" example written inside here....
    
    There is an Initialization happening for the "ArrayList",   
    and this is how basically we initialize the "ArrayList",
    
    Lits<Integer> arrayList = new   ArrayLists<Integer>(5)
    
    We, start with, we writting an "Interface" name "List",
    we can also write "ArrayList" as well to replace "List"  or instead of "List",
    that is absolutly exeptable, 
    
    But the resaon we have written "List", it's because it's a better practise or it's a best practise,
    to always initialized the "Concrete implementation with the "Interface" Type, 
    as we are making a very generic statement, 
    which is applicable to "Collections" and at any other type to "Classes" and "Objects",
    we might be creating on our programm,
    
    always try to Declare it with a type of an "Interface",
    and then define the "Concrete implementation on the right-hand side, which is "ArrayList",
    so, the "allege's" of the left-hsnd side will contain the "Interface", declaration, 
    and the right-hand side will contain "Concrete implementation, 
    
    the reason for this is that, if tomorrow we have to change the representation of this "ArrayList", 
    to let's say a "LinkedList",
    then we don't need to do s lot of work, 
    because the "LinkedList", is also a "Child" of a the "List" "Interface",
    so, since "List" understands, and knows about both of the "Classes",
    we can interchangeble use this reference "arrayList" / a variable name of the ArrayList,
    . e.g List<Integer> arrayList
    to point to any of those implementation, 
    that why it's conserderable as practise, to basically write the Left-Hand Side as the "Interface, 
    and to write Right-Hand Side as the "Concerete Implemantation",
    that the first bit of it..
    
    The other thin to notice is this "<Integer>",
    as we see these "<>" expression here, these basically enclose's any kind of generics or class type,
    
    "Generics" will be covered in the upcoming sessions, 
    
    for now what we can understant and whats we should know that these are denoting class type, 
    of which the "Objects" wil be stored inside this particular "List" <Integer> arrayList = ,
    
    want's we said "List" of an <Integer> it's means that this particular "arrayList", 
    it's only going to hold "Integer Objects", 
    if we try to insert a "String Objects" or if we try to insert a "Character Objects", 
    or if we try to insert a "Float Objects" or any kind of an Objects, 
    it's will create an error,
    
    because, remember in the very first lecture we said, the java is strongly type language,
    it's has a very strong checks for this kind of data type mismatch, 
    so, that why it's will expect you to specify the Objects Types here List"<>" arrayList =, e.g List"<Integer>" arrayList
    and what'ever type we specify here, that the kind of Objects which are going to be stored inside this "List",
    
    We have been using these stones called "Classes and Objects" into interchangeble,
    but for now what we can understand that is a type "<Integer>" of how we write "Classess" and how we write "Objects"
    and how we create Objects, again we will cover this in detail in the up comming session, 
    
    so, 
    we have specified the "List" Interface,
    and we are saying this particular variable "arrayList" should hold any "List" of Integer type e.g. "<Integer>",
    then on the Right-Hand Side, 
    we are specifying what's type of "List" or this "arrayList" =  is....
    and this "arrayList" = will be a "ArrayList" concrete class type implementation and
    again we have  to specify the class type specifications e.g <Integer>", 
    and then we specifying a size here e.g (5), this is the size of the "ArrayList", the initial size of the "ArrayList",
    we can also write it without this "5" number as well e.g "( )", this is also perfectly fine statement in java,
    
    well in this case List<Integer> arrayList = new ArrayList<Integer>();
    
    the ArrayList is going to be initialized with it's default size,
    if we specify the value, than the "ArrayList" will be initialized with that size, e.g "(5)",
    
    it's also considerable practise to always initialized the ArrayList",
    with a some known initial value, 
    
    let's say that this "ArrayList" is going to store only two elements, 
    and the default size is way bigger than the two elements, than we going to waiste lot's of memory,
    
    so, that why is the best practise to specify some sort of an initial size.
    
    this is also acceptable List<Integer> arrayList = new ArrayList"<>"(); e.g ArrayList"<>", 
    
    List<Integer> arrayList = new ArrayList<>();
    
    because it's automatically infering the type e.g. List"<Integer>" arrayList from the declaration,
    
    it's won't need to specify it again here... e.g. = new ArrayList<>();
    
    infect some of these mode ide's will also show us a warning, fi we write it here .... = new ArrayList"<>"();,
    
    so, the next thing that we are going to do, it's basically going to "ADD" some "Elements" to this ArrayList.
    
    so, we created which should hold only integer values, 
    and it's start with 5 values, 
    but it's will not complaint, if we try to "ADD" the six value,
    
    so, for that we have just created a small "for loop" here 
    
    we also put curly braces aroung it e.g { } for readibility,
    
    for ( int i = 1; i < 5; i++)
    {
        arrayList.add(i);
    
    }
    
    so, we are saying " int i = 1;",
    and " i should be less than equal to 5 e.g. " i < 5;",
    and "i++",
    and we keep doing " arrayList.add(i); ", 
    
    so, this "add()" method, which is used to "add" the "elements" to the " arrayList ", 
    so, when'ever we have to "add" an "element" to the " arrayList ", 
    remember we need to use the method "add",
    and then specify the ectual element which is supposed to be "add",
    
    so, we are "adding" 1,2,3,4,5 in this " arrayLiat ",
    one by one using this loop e.g. " for loop",
    
    and then we just printing the whole " arrayList" e.g. 
    
    System.out.println(arrayList);
    
    We are showing another operation of this " arrayList ",
    
    to remove the element inside " arrayList ",
    
    arrayList.remove(3);
    
    we are removing the element, and we have to remove an element from " arrayList ",
    just simple call " arrayList " a variable name of "List" Interface on the declaration of " ArrayList" Conrete Class,
    and follow with "dot" e.g. " . " and remove,
    and specify the "index" from which we want to remove the element, e.g " "(3)"
     
    remember we need to specify the "index" e.g " "(3)", 
    and as we said in the beginning, this is an "Array" based implementation, 
    so, this is going to start from zero, 
    
    e.g. Index[0],  Index[1],   Index[2],   Index[3], Index[4]
    
         element1   element2    element3    element4  element5
    
            1           2           3          4         5
    
    so when we say "remove the element at index 3", 
    technically it's the forth/4 element of the " arrayList",
    
    after that, once wev have "removed" the element, 
    we are again displaying the " modify 'arrayList' " 
    
    Display/ print " arrayList " after the deletion
    
    System.out.println(arrayList);
    
    
    And then printing all the elements of the " arrayList" one by one,
    
    "Fetching Elements"
    
    and for fetching the element, if we see here....
    
    for ( int i = 0; i < arrayList.size(); i ++)
    {
        System.out.println(arrayList.get(i) +  "  " );
    }
    
    if we observe this particular "for loop",
    and we are using couple of more interesting methods of the "ArrayList",
    
    so, let's understand those methods as well, and then we will run the program,
    
    so, here as we seen that we are saying " int i = 0; ", 
    and we saying " i is less than 'arrayList.size' ", so fi this 'arrayList' has initial capacity of storing 5 elements,
    and we just "added" 5 elements to it's, 
    than the "arrayList.size(); fine, 
    
    but it's say's "i" less than, so it's will start from zero / "0", and run till "i" = 4, 
    becuase the moment i becomes 5, and 5 is not less than 5 and it's will come out of the loop.
    
    so, basically we are going to start this loop, 
    wher're "i" values start from 0 fto 4;
    
    and here  .... System.out.println(arrayList.get(i));
    
    we are calling another "ArrayList" Method which is used to fetch an element, from the "ArrayList",
    so when'ever we have to get an element from " arrayList " just call ..... e.g. " .get() " on the ArrayList,
    so, arrayList.get(i) and then specifying the "i" value, 
    so, arrayList will get of 0
    arrayList will get of 1
    arrayList will get of 2
    arrayList will get of 3
    arrayList will get of 4
    
    and that technically the five elements which are stored in this "arraList",
  
    
    
    public static void main(String[] args)
    {
        //declaring an arrayList data type and size
        List<Integer> arrayList = new ArrayList(5);
       
        //we have just written a small " loop"
        //as we are adding 5 or values/elements into this arrayList varibale name that was declared,
        for(int i = 0; i < 5; i++)
        {
            arrayList.add(i);
        }
        
        //printing the added elements inside the arrayList
        System.out.println(arrayList);
        
        //We are removing one of the element inside the "index" of an arrayList,
        //remember we didn't work with any "Loop/s" to remove the elements inside the "arrayList" 
        arrayList.remove(3);
        
        //we printing the result after removing one element inside arrayListx
        System.out.println(arrayList);
        
        
        //We are going to print the last "added" element one by one using "Classic For Loop",
        //more work but same output, that will also show us a "get()" method functionality as well,
        //we also do specify the variable name of "int i = 0;" which is "i" inside brackets of the get() method,
        //in order to print the element one by one.
        
        for(int i = 0 ; i < arrayList.size(); i++)
        {
            System.out.println(arrayList.get(i));
            
        }
        
        //or we can do this to print one by one, by using an "Enhance For Loop", less work but same output
        
       for(int i : arrayList)
        {
            //as everything element will have it's own new line on the printing result
            System.out.println(i);
        }
        
        
    }
   */
}