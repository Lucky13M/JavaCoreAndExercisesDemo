/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package javacollectionpart2;

import java.util.LinkedList;

/**
 *
 * @author pc
 */
public class LinkedListDemo {
    
    /*
    
    "LinkedList" 
    
    Let's get started with a "LinkedList" in java.
    in the prevous seesion we talt about "ArrayList",
    and today we going to talk about another type of implementation of the "List" Interface,
    which is called "LinkedList",
    
    if we remember from the previous sessions we discussed about the properties of the "LinkedList",
    and all those propeties are listed here as well... 
    
    so, basic Idea is that when'ever, we want to have kind of implementation, 
    where the order of the element/s is strictly mainted, 
    
    whe're the "First Element" can refere to the "Second Element",
    
    and the "Second Element" can refere to the "Third Element" and so on..,
    
    in those kind of case's we are going to use "LinkedList", 
    
    Another property of "LinkedList", is that we cannot randomly access an element directly,
    as we could do on the " ArrayList", incase of "ArrayList", 
    
    incase of "ArrayList" we just write "arrayList.get(i);" into "(i}" we provide the index location,
    and we get the element right away, just like that..
    
    so, that not possible in "LinkedList",
    
    in "LinkedList" if we have to access the Second Last Element or the fifth element / number 5, 
    in a "Ten Size" 10 "List", in that case,
    
    we have to start from the head,
    which is the first element and keep trying until we reached the fifth element, that is number 5,
    . ..... that the only way possible to access the fifth / 5 element, or on any random elements,
    
    that the property of "LinkedList", 
    
    it's is also not synchronized, so, if "Multiple Threads" are trying to access the "LinkedList", "Concarently",
    at "Least One" of the "Thread/s try's to modifiy the list, then it's must be sysnchronized externally,
    by some other ways, otherwise we will get unpredetable result, 
    
    and again this also provide a banch of utility methods, 
    we will cover some of those methods.
    
    
    So, Let's jump into a the implementation, so we have prepared an example... 
    for the "LinkedList" 
    
    we are declaring a "LinkedList" inside public static void main method,
     
    LinkedList<String> list = new LinkedList<String>();
    
    this looks very similar to the way we declared an "ArrayList", 
    
    and we may take a look at declaration, 
    
    we have written a "Concrete Class" of which is a "LinkedList",
    we have not written the "Interface",
    the reason being it's because we are going to use some "Concrete Method" and "Actual Method",
    which are only available in the "LinkedList" class,
    
    we are not look at the re-usebility aspect in this particular example, 
    if we are we will have to add extra code for it..
    
    but here we just writting "LinkedList",
    but again in this particular "LinkedList",
    we are saying that we will only store "String" Objects, 
    so, that why inside these Generics "<>" e.g "<String>",
    
    and then we say "new" "LinkedList<String>",
    again we have bot specify the size, e.g. "()" e.g. new LinkedList<String>();
    
    so it will take the default size, as part of the implementation,    
    
    List<String> list = new LinkedList<String>();
    
    Now we have declared our "LinkedList", and it's time to "add" some elements into the "LinkedList",
    for that we have the method "add", which is available in this "LinkedList" class,
    which will provide me with a capability to add elements.
    
    we are adding two elements inside "LinkedList"
    
    e.g.
    
    list.add("A");
    list.add("B");
    
    and if we remember we have told that it's works in a reference based implementation, 
    
    so, at first an element "A" will be added,
    and when we try to add element "B",
    
    element "A" reference will be updated,
    
    to point to "B"
    
    THAT WHAT'S HAPPEN IN THIS LinkedList
    
    and then we are going to use another interesting utility method, of this "LinkedList" class,
    
    which say "addLast", 
    what's this method does, specifically it's will "add" the element at the very end of the "LinkedList",
    so that was about "addLast",
    
    e.g. 
    
    list.addLast("C"); 
    and we are continue to use another interesting method of "LinkedList" class,
    which is called "addFirst",
    
    so, What's this will do, this is going to insert the element at the very beggining of this "LinkedList",
    
    like even before "A" is inserted, so what's ever our "LinkedList" looks like,
    or when'ever we called head first, that element is going to inserted at the very head of the "LinkedList",
    or the very beggining of the "LinkedList" 
    
    "LinkedList" also provide another variant of the add method, 
    
    so, there is one way to just add the String element directly, 
    because this is a String LinkedList, e.g "A",
    
    we can also add based on the position, 
    
    so, we can say "add" "E" at the "Second" position / at the 2 inside the "LinkedList",
    
    e.g. list.add(2, "E");
    
    so let's observe this output 
    
    System.out.println(list);
    
    
    REMOVAL'S ON THE "LinkedList",
    
    Now it's time to find some interesting operations, about the removals, 
    so what's happen's if we try to remove elements from these list, 
    
    and then we will observe the output again, 
    
    so, let's say if we say, let's start remove "B", 
    we are saying just drop this particulat element,
    so that we can directly specify that particular element value, 
    and that element will be removed from the list,
    
    let's see that our output will get, if we just call, let's start remove "B",
    
    list.removed("B");
    
    we should see a new output there, that will not have "B", 
    
    System.out.println(list);
    
    this is a new collection where "B" is gone, 
    
    [D,A,E,C]
    
    Now we can also remove element based on index position, 
    or instead of specifying the element expecictly,
    we can specify the index position,
    
    and wha't heppen if we call index 3, 
    
    list.remove(3);
    
    so, let's oberseve the output here as well,  
    
    list.remove(3);
    System.out.println(list);
    
    and we will see what output here we will got, if we remove the element at third location, 
    
    result;
    
    [D,A,E]
    
     Let's try to understand this particular line which say,
    
    list.removeFirst();
    System.out.println(list);
    
    result;
    
    [A,E]
    
    expectedly this is going to remove the element from the very beginning or at the first, 
    so, what's ever element is presented at the beginning, 
    it's is going to remove the element and then we are going to print the list,
    
    and then we are using another interesting method called "removeLast()";
    
    list.removeLast();
    System.out.println(list);
    
    and then we printed the modify list, 
    so, when we are calling list.removeLast();, "E" shoulb be droped, 
    and only "A" should be left in this particular list,
   
    e.g [A];
   
    So, there are other interesting implementing method, which we can use while implementing LinkedList
    
    
    
    
    
    public static void main(String[] args)
    {
        LinkedList<String> list = new LinkedList<>();
        
        list.add("A");
        list.add("B");
        System.out.println(list);
        
        list.addLast("C");
        System.out.println(list);
        
        list.addFirst("D");
        System.out.println(list);
        
        list.add(2,"E");
        System.out.println(list);
        
        System.out.println("Testing ot removing the elements");
        System.out.print("");
        System.out.println("We are removing element B from the top result");
        
        list.remove("B");
        System.out.println(list);
        
        list.remove(3);
        System.out.println(list);
        
        list.removeLast();
        System.out.println(list);
        
        list.removeFirst();
        System.out.println(list);
    }

*/
    
}
