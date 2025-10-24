/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dowhileloop.CollectionsInJava;

/**
 *
 * @author pc
 */
public class Part1TheoreticalLecture {
    
    /*
        Let's get started with collections in Java,
        or the collections frame work in Java, 
        we must say that this is propebly the most important concepts of the Java Pragramming Language,
        which we will be using havely/strong when'ever we are working in any production grade application,
        
        So, let's understand the collections frame work,
        and the different classes and 
        the utilities available inside the collection frame work,
    
        This is going to be a Theoretical Lecture, 
        because the is a lot to ground to cover in this lecture,
        so we will only focus only understanding the relationship,
        between the "Classes" - why those classes are created?,
                                because each class has a different purpose in this Frame Work,
        and we will also talk about the "Hierachy" as well,
        in the upcoming sessions we will go into an hand and exercise, 
        some of the most porpular collection,
        as we will not be able to provide hands on, of all the collections classes which we have,
        as it's will take a very long time to complete this concepts,
        
        But we will cover the most porpular one, or the most used ones, 
        in out of this part Java Collection Frame Work,
    
        So, Let's get started, and we will understtand some of the symbols on Hierachy,
    
        Collections:
        
                                    Interface - 
                                    It's have an Oval shape 
    
        Iterable 
        
        Collection
    
        Set 
        
        SortedSet
    
        NavigableSet
    
        List 
    
        Queue
    
        Deque
    
    
                                Abtract Class
                                rectangle blue box
        AbstractCollection
    
        AbstractQueue
    
        AbstractSet 
    
        AbstractList
        
        AbstractSequentialList
    
                                    Class
                                    purple box
        TreeSet
    
    
        LinkedList
    
        ArrayList 
    
        Vector 
    
        Stack
     
        PriorityQueue
      
    
        So, Let's dive deeper into the Frame,
    
        Iterable -  is basically  a interface, 
                    to give a very simple definition of an Interface,   
        Interface - basically is sort of the declaration, which will tell you, what kind of classes,
                    will represent under the interface, 
    
                    e.g 
                    Let's just store all cars, all the bikes, all the trucks from all around the world,
                    Then we can create a "Interace Called "Vehicles",
                    and create all of this classes under the interface,
                    and this classes will be about Cars, about Trucks, and about other kind of Vehicles,
                    
                    So, an In terface is a generic blue print,
                    of specicif class implementation,
                    that a very simple definition of an interface,
    
         Similary when we talk about Abstract Classes, 
         Abstract Classes are also similar into Interfaces, where they provide us a genderlization,
         but at the same time Abstract Classes provide us a way to also write some concrete implementation,
    
         e.g 
         If we take an example of a Bank Account, 
         there in bank we have different kinds of Savings Account,
         we have Reccuring Account, Current Account, 
         and there are many ather different types of accounts,
         so, there will be some common implementation 
         and logic which will be uplicable to all the account types,
         e.g An Account must have an Account Holder, that a Account Holder must have a valid.....
              so, the will be some sort of the common logic, which will be uplicable to all of this,
              so, that common logic so, we have two options,either we can write agian and again,
              in the Savings Account Class, Current Account Class, in the Loan Account Class etc,
              
              or we can write it at the central base and just reffered from there,
              so that where we will use Abstract Classes,
              we will create an Abtsract Class of an Account,
              and then we will create this Child Classes,
              under this Account Class which will be the Savings Account Class, Loan Accoutn Class etc,
              
        So, this is a very lighting introdution about Interfaces and Abstract Classes,
        and Class basically we know it's concrete blue print,   
        which hold data and logic together,   
              
        
        So, Here 
        Iterable  - is an Interface -  which will just  specify,
                    that all the kind of data structure which can be iterated or which can be looped over, 
                    should be represent under this particular interface "Iterate", 
                    that why we created this particular interface,
                    
                    
        So, under Iterable/Accessably we have this "collection" Interface,
        and this will govern that everything which will represent under "Collection" Interface,
        will be holding some sort of the "collection" of items,
    
        3 Type of Interface's,
        
        1. Set,
        2. List,
        3. Queue.
    
        1. "Set"
    
        These Three different type of interfaces, 
        represent Three different propeties of collection,
        and these properties are exclusive of each other.
        
        Now we looking at the Next "Set" Interface,
    
        So, "Set" has a property that everything we put into "Set",
        will be "Unique", it will never ever torerate or contain any duplicates elements,
        that the property of "Set",
        So, now we can see where we have a senarior,
        where there is a restrict constraint that our collections should never have duplicate,
        we will use "Set",
        
        2. "List"
        
        When we talk about "List",
        "List" is the properly most "lenient" representation of the colllection,
        it's can store anything, it's can store duplicate as well,
        it's will not rase and error warning if we store same elements multiple times, 
        it's will happly storing,
        but at the same, the "List" is basically an "index[0]" based collection,
        we can access the elements starting from the index zero till the last element,
        that the basic value proposition, 
        where'ever we have a requirements, 
        where we want to access the elements into a predifined sequency and one by one,
        than we should used "List",
        also the order is fixed here,
        the first element will always come after the zero at element,
        the second element will always comes after the first element, 
        so, when'ever we iterate over this particular "List", 
        we will never have a senarior, where we do not know the order of the element being accessed,
        there will always the access in a predefined order, 
        so, we can call it as an "Index ordered Collection" which can hold duplicates.
    
        3. "Queue"
    
        This basically inspired from real world,
        so thing of any queue, if we go to buy something at supermakert, or
        if we go buy tickets at the rail-way station,or we go to checking counter at the airport,
        so we all stand in a queue, 
        The concepts of Queue is that it's works on a Concepts of "First In", "First Out",
        The person who first went into the queue, will be the person first being served,
        and coming out of the queue,
        and if the second person come, that has to be standing behind the first person, 
        and want's the first person is served and qoes out of the queue, 
        the second person comes infront of the queue, and that particular person is served,
        so, we can see if we have to store that kind of behavior,
        or if we have to implement that kind of behavior in a Java program than we will use queues.
    
        So, This was about the "TOP LEVEL INTERFACES",
        Which are "Set, List, and Queue,
        and out of this "List" and "Set" are very very porpularly used,
        very heavly used in any kind of Java Enterprise Grade Application,
        
        Now there are more "Interfaces",
        Like,
        SortedSet - SortedSet is basically forcing additional constraint on the "Set",
                    that elements will be unique,
                    at the same time we can also have an elements into a sorted orders,
                    that sorting can be an Incremental sorting or decremental sorting,that depends, 
                    but the whole idea will be sorted.
                    
        NavigableSet - similary NavigableSet brings under the navigation kind of properties,
    
        Deque - is basically a double ended Queue, 
                where the elements can be inserted and removed both from the front and from the back,  
                so, there are different types properties of these "Interfaces",
                
        But like we said the most porpular ones are these three one...
        
        Now let's talk about the "Abstract Classes" 
        
        so, the "Abstract Classes" we see here are: 
        
        AbstractCollection 
        
        AbstractSet
    
        AbstractList
    
        AbstractQueue
    
        AbstractSequentialList
    
        Generaly we will be not using the these directly,
        we don't need to use them directly,
    
        but we should be aware that, but we should be aware that they exit, 
        if we have a very specific case, where we want to use these "Abstract Classes",
    
        we can use them in Java Programming, but most of the time we don't need to use them,
        and most of the times, we will be dealing with either the "Interfaces" or
        we will be dealing with the "Concrete Classes",
        
        We will stop this Lecture here...
    

        
                
    
        
        
        
        
        
        
    
        
        
        
        
         
         
                                    
        
    */
    
}
