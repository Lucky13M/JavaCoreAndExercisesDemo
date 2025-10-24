package JavaCollectionOfMapDemos;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

import java.util.*;
import java.util.Map.Entry;

/**
 *
 * @author pc
 */
public class HashMapDemo {
    
    /*
    So, Let's get started with "HashMap" Concrete Class, 
    in the previous session we covered about the theoritically concepts map, 
    and the Key Value Arragement and the "Key's" basically "Set" and the "Values" basically being "list", 
    
    and now we are looking at the APA Documentation of the "HashMap" Class, 
    
    we can see the "Class HashMap<K,V>", 
    these are Types of the "K" the type "Keys" that are maintained by this "Map",
    and "V" the type "Values" are the mapped values,
    which the "HashMap" will accept,
    
    like we explained basically "Keys" are stored in the "Set" fashion,
    and "Values" are stores in a "List" Collection fashion,
    
    this is not via default synchronized, 
    if we want a threads collection, we have to do something else, we will cover in the future session, 
    
    Now let's look at the example, which is called "HashMapDemo"
    
    We are initializing the "Map" / "HashMap" as we can see that, we see that on the alleges we have a Concrete Class,
    we can also remove "HashMap" and put "Map" that will still work, 
    
    HashMap<String, Integer> map = new HashMap<String, Integer>();
    
    we had the already imported Map e.g 
    and we had an imported HashMap here e.g 
    
    import java.util.Map;
    import.java.util.HashMap;
    
    This "Map" is going to contain a "Key/s Value" Arragement, 
    where the "Key's" are the "String" Type,
    and the "Values" are of the "Integer" Type, 
    
    e.g. Map<String, Integer> map =
    
    and it's altimatly a "HashMap" e.g. 
    
    = new HashMap
    
    here again we don't need to provide the generics, e.g <String, Integer>, 
    we don't have to write that, because we have wrote it on the Left-Hand Side
    
    because we have already provided the generics here e.g. "Map<String, Integer>" on the Left-Hand Side, 
    
    the name of the "Map" is just simple a "map" that the variable name of "Map" / HashMap",
    
    and again we can specify the Size or we can skip the size based on the memory requirements, 
    and the program requirements,
    e.g. "()" / "(5)" on = new HashMap<>(); or = new HashMap<>(5);
    
    now comming to point where we want to add elements on the "Map", 
    
    Now since this is a "Key Value Arragement",
    here the of the Method through which we are going to add the elements is put(), 
    
    so, we call "Map" dot put and then we provide the "Key" which is "a",which is also separated by a comma
    and then we provide the "Value" which is 10, 
    e.g. map.put("a", 10);
    that the sysntax for adding an element or call it technically an Element Entry,
    
    this key word together it's called "Entry" e.g. "map.put("a", 10);"
    so, if we have to add an "Entry" to the "Map" we have to write it in this way,
    say's (Key, Value); is the convernsion,
    
    Adding 3 Elements or Entries/Entry here.. 
    
    map.put("a", 10);
    map.put("b", 20);
    map.put("c", 30);
    
    abc are basically the "Keys" and 10,20,30 are the corresponding "Values" of these "Key's" respectively, 
    
    After that we are show casing another utility method of this particular Class "HashMapDemo";
    
    which we can use to find the "Size()" of the "map", 
    so, we can just call "map.size()" and it's will print the size of the "map", 
    
    after that we are printing the actual "map" 
    System.out.println(map);
    
    */
    
    public static void main(String[] args)
    {
       /*
        Map<String, Integer> map = new HashMap<>();
        
        map.put("c", 30);
        map.put("a", 10);
        map.put("b", 20);
        
        System.out.println("The size of the map is : "+" "+ map.size());
        
        System.out.println(map); // we get the whole map printed here 
        
        this how the map will look like when it's printed,
        we can see "Key" equal to "Value" sytnx here.. e.g map.put("a", 10);
        
        where 
        Result 
        a equal to 10;
        b equal to 20;
        c equal to 30;
        
        e.g.
        The size of the map is : 3
        { a=10, b=20, c=30 }
        
        are the "Key" value representations or the "Entries" here separeted by comma e.g ",",
        and open and closed by the curly braces "{}".
        
        that how our "map" looks like.
        e.g. { a=10, b=20, c=30 }
        
        The Next thing that we are going to Showcase is the "ContainsKey" Methods, 
        and since the "Map" has this "Set", which is the "Key" specifically, 
        that where "Map" provides a Method called "ContaintsKey",
        
        basically we can check if a the particular "Key" is present or "Not", 
        and if we know the "Key" is present than,
        it's very easy to get the "Value" from the "Key", 
        
        "Map" will provide a Method also, Where we can Supply the "Key", and get the "Value",
        so, know why "Map" provides a Method called "ContainsKey()"
        in the "Key" is most important part, 
        and that why "Map" provides a Method called "ContainsKey()"
        
        so, we can call this Method e.g and then specifying the "Key",
        which we want to check from the present in the "Map", 
        it's is going to check weather "a" is present in this "Map Key Set" or "Not"
        if the "a" is available, in this "Key's",
        
        we can see that "a" is available, 
        then this condition "(map.ContainsKey("a"))" is hold "True" 
        e.g.
        if(map.ContainsKey("a"))
        {
        
        }
        
        and then , like we said if we want to "Fetch/Get the Value" from the "Map", 
        then we can call the get() Method and providing the "Key",
        
        "And we can "Fetch/Get the "Value" from the "Key"; 
        that the core idea which we should Remember "
        
        so, I call "map" dot "get()", specify "Key" ("a");
        e.g.
        
        map.get("a")
        
        and this is going to speed-out the "Value" which is being pointed by this particular "Key" e.g ("a");
        and in this case "a" is point to 10, 
        
        when we say pointing is not "pointer" remember, it's just a "Refference", 
        so, 
        
        map.get("a"); 
        
        is going to get the "Actual Value" which this "Key" is pointing to 10, 
        
        and then we are printing this "Integer" a, which is a "Actual Value" pointed by this par
        ticular ("a");
        e.g. 
        
        "Integer a" - it's a temperary variable name, that will carry the value/s by using get() method on map,
        
        Integer a = map.get("a");
         
        System.out.println(" The Value for Key "+ "\"a\ is:- "+a);
       
        if(map.containsKey("a"))
        {
            Integer a = map.get("a");
            System.out.println("The Value for Key "+ "\"a\ is:- "+a); 
        } 
        
        Result: 
        
        The Value for key "a" is:- 10
        
        So, it's check weather the "map" is containing the "Key" with the name "a",
        
        yes, it's was able to find that, 
        
        and then we ask the java program to fetch the value corresponding to this particular "Key" which is "a",
        
        so, we just called map.get of "a" and it's fetch the value which is 10, 
        
        and it's printed 10.
        
        so, that how basically we can use the "ContainsKey()" and the get() Methods.
        
         
        Now, whats if we want to Itorate all the "Keys" 

        
        
        
        if(map.containsKey("a"))
        {
            Integer a = map.get("a");
            System.out.println("The Value for Key " + " \"a\" is a:- "+"That is the Value "+a);
        }
        
        
        
        We Getting all Data Using the "Key" Set on Map, 
        
        if we want to "Itorate" to have an "Access" into all the "Key's", 
        what's if we have to use they or all the "Keys", 
        and we have to to make some data or make some orbservation about the "Key's" on our "map", 
        
        we can do that by itorating over the "Key" "Set", 
        and for that "map" provides a method called "KeySet()", 
        so we just called map.keySet() and this is going to fetch all the "Key's", 
        in a "Set" representation and we will be provided to us, 
        
        so, here when we call map.keySet(), 
        this is basically giving us a "Set" which is containing all the "Keys"
        
        and the we are itorating/accessing over the "Key's" one by one 
        
        of which we are familiar with this systanx by now, which is "Enhance For Loop Sytanx",
       
        for(String key : map.keySet()) 
        {
            
        }
        
        and inside this we are printing the "Key" which is the current temporal variable e.g "String key", 
        holding the current "Key", 
        e.g.
        
        System.out.println(key);
        
        and the "Value" pointed by that particular "Key" at that particular step, 
        
        and again we using the same Method get(), and get thet "Key" e.g "(key) variable name of the "String",
        which is declared from the "Enhance For Loop" 
        which we are using to get something or value from a collection of data, 
        
        so, we provide the "(Key)" e.g variable name
        
        map.get(key) 
        
        so, we are going to get all the keys, itorate all over the keys and the print the key and the value.
        
        
        
        for(String key : map.keySet())
        {
            System.out.println("The key is "+ key + ", The Value is :"+ map.get(key));
        }
        
       
        if we also want to itorate over it, than we can use this particular way, 
        and instead of "map.keySet()", 
        we are going to use "map.entrySet()" 
        
        if we remember "Map" treats each Key Value Arragement as a single "Entry", 

        "Entry" is a "Key Word" here..
        
        so. "map.entrySet() is going to give me, all the Entries in the Map, 
        and then each "Entry" is basically of Type  "Entry Class" 
        e.g
           for( Entry <String, Integer> entry : 
        
        this is the representation of each Entry, and we know how this form, 
        
        "Entry" is a Class basically which is coming out of this Collection Hierachy 
        and than 
        "String" is the "Key" 
        and 
        "Integer" is the "Value"
        
        Handle by each Entry inside the "Map",
        
        and that what's we are going to do, 
        we going to pick up all the "Entries" on the "Map",  e.g map.keySet()
        and we going to itorate over the "Entries" one by one e.g. entry.getKey(), and entry.getValue(), 
        one by one by writting this "Enhanced for Loop" 
         
        and "entry" is an entry variable which is going to hold each "Entry"one by one at each step, 
        and the it's very simple we call empty.getKey() and we will get the "Key", 
        and we call entry.getValue()  , 
        
        
        it's much simpler than this one, 
        where we have to use map.get(key) to understand, 
        it's very implicity, 
        
        get "Key" is going to get you the "Key", 
        and get "Value" is going to get us the "Value" 
        
        so, we just need to call map.entrySet(), 
        and itorate/access over the entrySet()... with "Entry<String, Integer> ntry ="
        and get each entries, "key" it's "map.getKey()" method will get the key from "entry" variable name one by one,
        and also get the "value" it's "entry.getValue()" Method will get "value" from "entry" variable name one by one,
       
        and print them:
        
        Result:
        
        The key is "a", The Value of this Key is "10"
        The key is "b", The Value of this Key is "20"
        The key is "c", The Value of this Key is "30"
        
        we went deeper into the "HashMap" representation, and we saw a bunch methods, 
        containsKey(), keySet(), entrySet, get(), put(), getValue(), getKey(), Entry etc, 
        and we show how we can use the "HashMap" for different perposes in the program,
        
        in the next session we go deeper in the "TreeMap" concepts, 
        and we will also look Demo of "TreeMap" and will understand how it's will works.f 
        
        
        
        for(Entry<String, Integer> entry : map.entrySet())
        {
            System.out.println("The Key is "+entry.getKey() + ", The Value of this Key is "+ entry.getValue());
        }
        
        */
        
    }   
}
