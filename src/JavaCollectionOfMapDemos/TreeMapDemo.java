/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JavaCollectionOfMapDemos;

import java.util.*;

/**
 *
 * @author pc
 */
public class TreeMapDemo {
    
    /*
    Now let's get started with "TreeMap" in java,
    
    Now if we remember in the last session we talked about "HashMap" in java, 
    and we also had a look at an example where we saw how a "HashMap" works, 
    and how we can use "HashMap", we also had a look at different utility methods of the "HashMap" as well, 
    
    Now, we going to focus on "TreeMap",
    
    which is another Type of "Map",
    when we were disucssing about the "Map Frame Work", 
    and the main Propery of a "TreeMap" is that when we "Enter Elements into a "Map",
    they will be "Natural be Sorted or Natural be Ordered",
    
    Now when we say "Narutal be Ordered" what its means, 
    it's means that if we put the "Keys" as let's say "Integer", 
    then the "TreeMap" will automatically "Sort" "All the Map Entries" in a "Integer Sorted Fashion", 
    where we will see the "Natural Number Sorting Behaviour", like ... 3, 1, 2 into 1, 2, 3,
    
    similary if we store alphabets or strings,
    then those will be sorted in Natural Sorting Alphabetic Order,
    starting from A to Z, 
    
    so these are the Data Types which the Java is already aware of on how to sort them.
    like Integers, Doubles, Floats, Strings etc.
    
    But that can be a case, 
    where we had a "Custom Key", so this particular "Key" e.g "<Integer,",it's our Own Custom Class, 
    if that is the behaviuor or if that is the senarior, 
    in that case we will have to provide implementation to java, 
    to know how to Sort those elements, 
    because Java doesn't know, for example a "Student Class" or and Account Class", 
    Java know how to Sort that, so if we have that kind of senarior, then in those cases, 
    we will have to provide, our Own Sorting Implementation",
    
    and we will cover about, What's kind of Sorting Implementation we can provide in those kind of senariors, 
    in the up comming lectures, 
    
    for now we have look at example of "TreeMap" e.g TreeMap<K,V>
    
    TreeMap<Integer, String> treeMap = new TreeMap<>();
    
    so, we have initialized the "TreeMap" with the "Keys" as "Integer", 
    and the "Values" as "String", 
    so, this means that each Entry of the "TreeMap/Map" will have "Key" as the "Integer Value",
    and the "Value" of that particular Entry will be of "String Type", 
    so, basically a "Integer to String Mapping is Hold Entry of this "TreeMap" is going to store, 
    
    so, nothing defferent here. we have already seen this kind of initialization for anykind of "Map" 
    
    and after that:
    
    we are using a standard "put()" method of the "Map", 
    and we are starting to store the "Values"
    
    so, at first we are storing 3 and A
    e.g.
    
    treeMap.put(3, "A");
    
    so, 3 is the "Key",
    and "A" is a "Value", this is Not a Character because we have specified that this is a "String" 
    and if we specify a Character and if we try to store a "String" and this going to throw an error, 
    and we will need to fix that, 
    
    so, we store 3 as the Key, and A as a the Value, 
    similary 
    
    treeMap.put(3, "A");
    treeMap.put(2, "B");
    treeMap.put(1, "C");
    
    so, these Integers are the Keys, e.g. 3, 2, 1, 
    and the Strings are the Values e.g. A, B, C, 
    
    and let's print them and see what's happens, 
    and what's kind of order can we expect, 
    
    System.out.println(treeMap);
    
    Result:
    
    {1=C, 2=B, 3=B}
    
    and let's try to analyse that,
    
    and now we see that the "Map" is printed in a different fashion, 
    then  the way it's wa added, 
    we added the "Map" element in this sequency, that we added 3 A first, 2 B second and 1 C as the third element, 
    but when we started printing them, 
    we saw
    
    1 = C printed first 
    2 = B printe second
    and 3 = A printed third 
    
    The "Key" was "Integer" it's automatically sorted this "Keys" e.g. 3, 2, 1,
    into a "Natural Order Sorting",
    and it's provided when we try to access the "Map", 
    it's provided access in that sequency only. 
    
    not metter how many times we ru this particular program, 
    it's always going to return the "Map" in the same format, 
    in the same seqeuncy, a sequency of representation of the elements is not going to change 
    e.g.
    {1=C, 2=B, 3=B}
    
    and we can basically do the similar behaviour, 
    for example, 
    
    if we just change "String" e.g. "String>" and "Integer"
    e.g. "<String, Integer>" 
    and again swap the elements 
    e.g. 
    
    treeMap.put("A", 3);
    treeMap.put("C", 1);
    treeMap.put("B", 2);
    
    
    and we just swicthed the Keys and Values position, 
    now the "String" is "Key", 
    and the "Integer" is the "Value" 
    
    and let's run  this file, 
    
    System.out.println(treeMap);
    
    Result:
    
    {A=3, B=2, C=3}
    
    so, now we see that since a "Key" is a "String", 
    it's has automatically applied the "Natural Sorting Ordering of String which is Starting from A TO Z, 
    
    So, this is a basic overview of how "treeMap" works, 
    
    we need to read more methods avaiable of "TreeMap" 
    for example how we can remove elements, how can we itorate the elements of the "TreeMap"
    infact the itoration is going to be exactly the same way, 
    as we have seen in the case of "HashMap" because itoration behaviour doesn't change, 
       
    
    
    public static void main(String[] args)
    {
        TreeMap<Integer, String> treeMap = new TreeMap<>();
        
        treeMap.put(3, "A");
        treeMap.put(2, "B");
        treeMap.put(1, "c");
        
        System.out.println(treeMap);
        
        treeMap.remove(3);
        
        System.out.println(treeMap);
        
        System.out.println(treeMap);
        
        for(Integer key : treeMap.keySet())
        {
            System.out.println(treeMap.get(key));
        }
    
    }

    */
}
