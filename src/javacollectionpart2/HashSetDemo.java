/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacollectionpart2;

import java.util.*;

/**
 *
 * @author pc
 */
public class HashSetDemo {
    
    /*
    Let's get started with "Hashset" in java,
    if we rememeber we covered in collections frame works session,
    that "Hashset" is part of the "Set" Interface Hierachy, 
    and "Set" has a property that the they keep collections elements "Unique",
    if we try to add duplicate elements to the "Set" it's will not accept that,
    it's will still maintain the uniqeuness property of the collection, 
    
    so, "Hashset" provide some additional features to the "Set",
    which is that, in this case the elements will be access in a "Random fashion",
    they will be not be accessed in a fix sequence, 
    rather, they will be access in a "Random Fashion",
    hance the name "Hashset",
    
    it's also "null",
    
    it's again provide similar kind of utilities with the "List" Interface collection,
    Like Hierachy recovered like some utility methods, to add elements, to remove the elements, 
    to check the size of the collection, and to check if the element exist in the collection or not,
    
    and we will cover some of these methods in the demo, 
    
    this is again not synchronized, so, this not a threads that we should know, 
    so look at the demonstration Hashset, 
    and do we actually create a Hashset,
    how do we operate upon a Hashset, 
    using different utility methods,
    
    we will create a class called "HashSetaDemo",
    
    when we create a "HashSet",
    we start with a "Concrerte Class", which is "HashSet", 
    we can also write it as "Set", as well, which will also work fine,
    so, we write the "Set" or "HashSet" type as <String> "String", which also called a "Data Type",
    so, this particular "Set" or "HashSet" is going to hold only and only "String Objects",
    and nothing else and the "Set" is basically a type of "HashSet",
    again this is not mendotary we can remove this "<String>" on right-hand side of  = new HashSet"<String>",
    it's will still not complain, the program will run fine, e.g = new HashSet<>();
    if we want to specify the size, let's please do that, if we don't want to specify the size, nothing goes wrong,
    and it's will be initialized with the defaults memory foot print, e.g " = new HashSet<>(); ",
    but remember doing this, we waste a bit of memory,
    so, we are running this program on a machine which is title memory,
    always put some kind of an initialization size,
    based on our knowledge of how many elements are going to be stored in this collection,
    
    HashSet<String> hashSet = new HashSet<String>();
    
    so, after this, we will start adding elements into this collection of "hashSet",
    that is the variable name of "Set" or "HashSet", 
    
    and for adding the elements,
    the method which is provided by the "HashSet" Class is " add() ", 
    so, we use the add method to add new elements, e.g " hashset.add("A") ";
    
    e.g. 
    
    hashSet.add("A");
    hashSet.add("B");
    hashSet.add("C");
    hashSet.add("C");
    
    if we orbserve the "hashSet.add("C"); and other following "hashSet.add("C");
    we do found that these two lines are adding the same elements,
    so, we are trying to add "C" twice to this particular "hashSet", 
    
    and we will orbserve the output, to see what's happens, 
    if we try to add duplicates elements in the "hashSet",
    beause if we remember the "hashSet" are supposed to be "Unique", 
    they should be not storing the duplicates elements, 
    that the property of "Set", 
    
    and let's print these stored hashSet elements,
    
    System.out.println(hashSet);
    
    result;
    
    [A,B,C]
    
    on the result we will only see three / 3 elements, which is A, B, and C, 
    even though we addded more or 4 elements, which is A, B, C, C, 
    we only see 3 elements, 
    and "C" has been added only once not twice,
    now we might be wandering wheather that this "C",
    is the first "C" or the second "C", 
    
    so, to understand that, we need to underrstant how "hashSet" add method works,
    so, this add method is basically return a boolean value, 
    if the element is added successfully this add is going to return "TRUE";,
    and if the element could not be added successfully, this add methnod is going to return "FALSE",
    
    so, let's do that, 
    let's store the result of these add methods e.g.
    
    let's called this as r1,
    
    boolean r1 = hashSet.add("C");
    System.out.print(r1);
    
    let's called this as r2,
    
    boolean r2 = hasSet.add("C");
    System.out.print(r2);
    
    and now we will try to print this r1 and r2, 
    and see what's happen's 
    
    and now we will observe the output this,
    to see, which or when we did the added r1 and we did the added r2,  
    which add actually resulted in see getting added, 
    
    did "C" get over return?, or "C" did not add twice, what's happen's?
    
    result;
    
    true
    false
    
    so, we see that, when we do the added at the first " hashSet.add("C"); ", we get "true";
    so, this means that this add was added sussessfull and "C" was added here,
    
    and when we did again a line which has the add method " hashSet("C"); ",
    this return to "FALSE", it's means the "hashSet" reject this add operation, 
    so this "C" was not added, so the actually "C" was never over written, 
    the original "C" was maintained, and when we try to add a dublicate value,
    with the same value, a dublicate element with the same value, "hashSet" is going to reject that, 
    
    that actually proves that, the "Set" will maintain the uniqueness propety,
    and it's will reject all the dublicates subsequently,
    
    that was about the "Add" Method,
    
    Now let's understand another interesting property of the "Contains" Method,
    
    contains method of the "Set" class is used to find if an element exists in the "Set" or Not, 
    so, we can just use the "hashSet" variable name dot contains and just type the actual element, 
     
    e.g. hashSet.contains("C"); it's under:
    
    System.out.println(" Set contain C or Not? " + hashSet.contains("C"));
    
    and this is going to return True or False, 
    based on wheather this element is present in the "hashSet" or not presented in the "hashSdet",
    if it's present that means this contains method is going to return "True",
    or other wise it's going to return False, 
    
    result:
    
    List contain C or Not? true
    
    the unswer is "true" because yes our "hashSet" does contain "C",  
    
    
    "Remove" Operation Method 
    
    we also use another method of the "HashSet" which is the "remove" operation
    which we can use to remove an element, from the "Set", 
    
    e.g. 
    
    hashSet.remove("A");
    System.out.ptintln(" Set after removing A on hashSet: " + hashSet);
    
    what's happen to our "hashSet" if we call the "remove" method, 
    and we will just printing the modified "hashSet",
    
    let's see what's happen with the effect of removing operation,
    
    result:
    
    Set after removing A on hashSet: [B,C]
     
    AND "A" has successfully droped, if we call the remove method, 
    
    and then we just try to "itorate" over the "hashSet", 
    and to show us, how does this iteration" works, 
    
    and it's again exactly works in a same way, it's has been working for "List" implementation, 
    
    for(int item : hashSet)
    {
        System.out.println(item);
    }
    
    on next to the " colomn / : " on the right-hand side, we write collection name, so it's, "hashSet",
    
    and on the alleges of this "colomn / : " on the left-hand side, 
    we write the representation of the element, 
    
    e.g. "String item : ", 
    
    so this "hashSet" is going to contain String,
    "item" and this is just a place holder it's can be anything,
    this is just a temporary variable to store the current value at the current step of the "hashSet" iteration,
    
    and we are printing all the items one by one, 
    
    "Enhanced For Loop"
    
    for( String item : hashSet )
    {
            
        System.out.println(item);
        
    }
    
    result: 
    
    B
    C
    
    it's will print B and C bacause that all which is remaining in the "hashSet",
    
    so, this was the demo to us the functionalities of the "HashSet",
    how does "hashSet" maintains uniqueness and how do we remove elements and how do we add elements, 
    and how do we check foreign elements existance using contains, 
    and there is also a method to get element, if we want to, 
    
    so, these are all different properties and methods available in "HashSet",
    
    we can also learn about more methods on the "HashSet"   
    
    
    
    public static void main(String[] args)
    {
        HashSet<String> hashSet = new  HashSet<>(5);
        
        hashSet.add("A");
        hashSet.add("B");
        
        boolean r1 = hashSet.add("C");
        System.out.println(r1);

        //since it's not adding the dublicate elements,  that means it's wont's add "C" because it's "FALSE"
        boolean r2 = hashSet.add("C");
        System.out.println(r2);

        
        System.out.println(hashSet);
        
        //Contains method, to find elements that is existing or the HashSet or Not
        
        System.out.println("List contain/ does it have C or Not? " + hashSet.contains("C") + "There is C here..");
        
        //removing method
        
        hashSet.remove("A");
        System.out.println("List after removing A: " + hashSet);

        //we itorate/access over the HashSet
        
        for(String item : hashSet)
        {
            System.out.println(item);

        }
        
        
    }
    
*/
         public static void main(String[] args)  
        {
                Set<String> hashSet = new HashSet<>();

                hashSet.add("A");
                hashSet.add("B");
                hashSet.add("C");
                hashSet.add("C");
    
                System.out.println(hashSet);
    
                System.out.println("Set contains C or Not? "+ hashSet.contains("C"));
    
                hashSet.remove("A");
                System.out.println("Set after removing A: " + hashSet);
    
                for(String item : hashSet)
                {
                    System.out.println(item);
                }
        }
   }

