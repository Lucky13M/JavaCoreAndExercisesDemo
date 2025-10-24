/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package JavaCollectionOfMapDemos;

/**
 *
 * @author pc
 */
public class MapDemoInJava {
    
    /*
    
    "Map" 
    
    Let's about the interesting Frame Work Called "Map" in Java,
    Let's get started with Maps in java, 
    so, first of all before, we understand this particular diagram and classes in this Map Frame Work, 
    let's understand why do we need "Map",
    
    so, they will be instances where we would write a Java Program, 
    or anykind of program, they will be always be instances, where we would need to store a "Key Value Kind of 
    Arragement", a very simple example, 
    it's can be that, we want to "Maintain" a company database, 
    and we want to just bring the whole "Mapping of the Employee ID TO THE Employee Name", into the java program, 
    how to do that, 
    
    We need a "Key Value sort of Arragement" where we can store employeeID as the "Keys",
    and each of the EmployeeID Key will correspond to an EmployeeName, which we will be called the "Value",
    so, we need "Key" and "Value" Arragement on our Java Programm, 
    to store that kind of information and used the kind of information on our program, 
    and that where "Map" comes into picture, 
    
    when'ever we have to store a "Key Value Arragement" remeber we would always thinking about "Maps",
    "Maps" should be the right collection or the right data structure, 
    to be used if we want to store any "Key Value Arragement" on our program, 
    
    so, that about "Map", 
    here we can see a nice "Frame Work Re-presentation of "Map",
    
    And this is going to be a Theorically Lecture, 
    where we will understand how this "Map Frame Work" works, 
    what's is the property, whats are the different implementation classes, 
    
    and in the future sessions, we will again look some examples of the most porpular Map implementation classes,
    which are used in the Java world,
    
    so, again the "Orange Oval" represent/are "Interfaces" - which is "Map",
    
    is an "Interface" which will provide this kind of a "Blue Kind of a Blueprint", 
    that every class undernearth e.g. 
    Dictionary, AbstractMap, SortedMap, NavigableMap, TreeMap, HashMap, LinkedHashMap, Priorities and HashTable, 
    will be working on a "Key Value Arragement", 
    when we talk about this "Key Value Arragement", so, we have these "Keys" and we have the "Value", 
    
    so, there here are supposed to be "Unique" and then cannot contain duplicates, 
    remember this is a very important concerpts that in "Map", 
    the "Keys" will be "Unique" and the "Values" can have "Duplicates",
    
    and because we want to "Maintain the Uniqueness in the "Keys" parts, 
    that why the "Keys" are technically stored as a "Set", 
    because we know that "Set" cannot contain duplicates, 
    "Set" are by designed made to be storing only "Unique" elements, 
    
    so, "Map" uses the "Set"  Class to store it's "Keys" 
    and to store the "Values", it's generally using the "List" Class.
    
    so, we can see "Map" is basically is reusing the "Classes" from the "Collection Frame Works",
    "Set" for storing the "Keys",
    and List for storing "Values"
    that the basic idea of how "Map" is working.
    
    "Abstract Classes"
  
    The " Blue Boxe's or the The Light Blue Boxe's" are "Abstract Classes", 
    
    as we see some classes here.. called "AbstractMap, SortedMap, NavigableMap and again is similar to a "Set" hierachy
    when'ever we see a "Sorted Word", 
    
    Dictionary, AbstractMap, SortedMap and NavigableMap
    
    "Contrete Classes"
    
    The " Purple Boxe's" are the " Contrete Classes", 
    
    "TreeMap"
    
    because they allowed multiple access at the same time,
    
    and then if we look at a "Concrete Class" which is called "TreeMap",
    it's stores a "Key Value Arragments", this is going to provide us, some sort of an Order,
    or Sorting Order Automatically,
    and here the sorting will happen on the "Keys" Not on the Values,
    the "Natural Sort Order which will be maintained by "TreeMap" it's only applicable to the "Key" here, 
    
    
    this is not a "threads", so multiple threads, if we try to working in multi-threads with these "HashMap,
    and TreeMap" we will get an error,
    
    
   
    "HashMap" 
    
    because they allowed multiple access at the same time,
    
    and this HashMap Concrete Class is going to providing a Random Access,
    this will not maintain the insertion order, this will not providing a Natural Sorting Order,
    
    this is just to store elements in Random Order, 
    
    and the element here.. a Single Element here is basically consisting of two parts which is "Key" and "Value",
    alwys rememeber that.
    e.g Class HashMap(K,V)...   
    
    this is not a "threads", so multiple threads, if we try to working in multi-threads with these "HashMap and TreeMap" we will get an error
    
    "HashTable"
    
    it's basically a synchronized represntation, this is a "Threads", it's is inherictly-threads
    this will only allow one thread to access the "HashTable" at a particular time, 
    it's always better to use "HashTable" because we will never get into those weird errors 
    and we don't have to migrate our program, to a multi-threads environment, when we trying to use "HashTable", 
    yes that is "True"
    but "HasTable" are slower for the same reason, because only one thread can access it at a time, 
    and that why "HashTable" are slower 
    
    and "HashMap" and "TreeMap" are very very faster, 
    because they allowed multiple access at the same time, 
    
    so, we have to always be mindfull of what's collection type we are using. 
    
    There are some external ways as well, to make this "HashMap", "TreeMap", "TreeSet","ArrayList" and "LinkedList" 
    as synchronized as well, and we will talk about that in the future session,
    But for now we can understand that "HashMap" and "TreeMap" are non-threads - that means can have many access at the time and faster
    and "HashTable" are threads - that means can have one access at the time and it's slower,
    
    "LinkedHashMap"
    
    There is another coming Concrete Class" which is called "LinkedHashMap"
    and it's coming out from the "HashMap" Concrete Class,
    and the "LinkedHashMap" as the name shows, 
    it's will basically carry two properties, 
    it's carry a Property of "HashMap" - where the elements are stored, displayed or access in random order, 
    
    and at the same time they also providing the "Linked" property of the LinkedList, 
    where the sequence is maintained, we can get an insertion order, 
    if we use a LinkedHasMap, the way in which we use to insert elements,
    would always be the way in which the elements will be accessed, 
    
    so, we get sort of a ordering property, but the order is the Insertion Order, 
    it's Not "Natural Order of the Elements" it's the "Insertion Order"
    that why they named "LinkedHasMap" because print the "LinkedList" part of the link property,
    inside the "HashMap" where the elements would be presented to us, in the order they're insterted, 
    when we call the that method.
    
    so, that we covered here, we cover about "Map Interface", we covered about the "HasMap Class",  
    
    "HashTable"
    
    "HashTable" is very similar to "HashMap", 
    the different that "HashTable" is threads - multiple threads cannot munipulate the "HashTable" at a time, 
    it's will only let's a single thread access it at a time, 
    
    the most porpular classes generally, are these ones "HashMap", "TreeMap" and "LinkedHashMap", 
    on the other hand we have "HashTable" , 
    
    since we have some ways to get these "HashMap", "TreeMap" and "LinkedHashMap", Sychronized 
    
    so, generally we would not see some of the much "HashTable" implementation.
    
    "Priorities"
    
 
    
    */
}
