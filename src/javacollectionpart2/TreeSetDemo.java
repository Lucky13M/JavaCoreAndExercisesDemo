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
public class TreeSetDemo {
    
    /*
    "TreeSet" 
    
    Let's get started with "TreeSet" in java,
    and if we remember when we talked about this collections frame work,
    we discussed briefly about "TreeSet",
    that the main reason we will used "TreeSet",
    is basically when we want to maintain natural ordering of the elements,
    
    if we adding our custom elements, then we need to tell java, 
    how to compare and sort and order the elements, 
    but that for another day when we will cover about the details about the comparable and compare iterate Interfaces,
    
    for now what we can understand,  
    when'ever we want to maintain the "Natural Order of the Elements" Automatically, 
    then we should used "TreeSet", 
    along with that the "Set" property still holds "TRUE", 
    that this "TreeSet" can not have duplicates elements,
    
    which we will also know that "TreeSet" is not synchronized,
    so, it's is not a "Threads" collection, so be aware that when'ever we are trying to use "TreeSet",
    in a Multi-Threads invironment we need to write more ..... code around it, 
    so, that "TreeSet" works as expected.
   
    so, that was about the brief theory about "TreeSet",
    we can read about it, in details about this "TreeSet" documentation class, 
    
    then Let's switch into a demonstration of the "TreeSet" class
    
    we are intializing the "TreeSet"
    
    TreeSet<String> treeSet = new TreeSet<String>();
    
    again it's a starndad representation of initializing a collection,
    which we have been using through-out the different examples of the collections,
    
    so, on the "LHS" - Left Hand Side of "TreeSet" of "String", 
    so, this particular "TreeSet" is going to hold and only "String" elements, 
    and if we try to add another element data type e.g Integer etc, which is going through a compilation error,
    
    and on the right-hand side or on the "RHS" - Right Hand Side, we just saying 
    new "TreeSet" and again this is not "<String>" mendotary, we can remove this "String" e.g. "<>",
    and it's will still work, 
    we can specify the size e.g. ();, when'ever we know about the scope of the collection,
    we should always specify the size, 
    for this demostration, it's a light-weight program, so it's fine about the size,
    
    after that we are going to "add" some elements on "TreeSet" Concrete Class, 
    
    treeSet.add("B");
    treeSet.add("A");
    treeSet.add("C");
    treeSet.add("C");
    
    if we can see, we are adding elements in random order, we are adding B,A.C twice just to show, 
    the uniqueness property of "Set" does it's still hold true or not, 
    we will be able to figer that out, from this particular example, 
    x`
    and we also see, if we are adding "B" before "A", 
    will it's be printed in a fashion called "B, A, C,
    or it's will be printed in fashion called "A, B, C,
    which will also know that, 
    
    so, let's print the output.
    
    System.out.println(treeSet);
    
    result:
    
    [A, B, C]
    
    
    so, if we look at the output, we see A before B,
    
    but when we added the elements we saw B before A, 
    we added B first and we added A, then we added C twice, 
    
    and as per the uniqeuness property of the "Set", 
    the second addition statement of the added C is written FALSE, 
    and "Set" reject this addition, 
    because it's could see that the first C was already present in this particular collection, 
    so, C is added only once's, 
    
    but what's interesting is that B is added first on the code,
    but B is printed after A, 
    So, the "Natural Order of the Elements" in this collection is Automatically maintained by "TreeSet",
    
    So, what's under the whole "TreeSet" does here, 
    it's look at the data type "String" which is a pre-defined type in java, 
    String is a pre-defined class in java, 
    so, it's will use it's own Sorting recoverly, 
    so that when it's comes to Sort the "String", based on their "Natural Order of Sequence",
    and the Natural Order of Sequence even become before B,  
    and B will always come before C, 
    so, it's automatically apply that sorting and represent the result to us,
    
    if we are using a custom class here TreeSet e.g "<String>", 
    let's say our own student, account class, 
    so that class need to tell java how to sort that elements,
    and for that we need to write comparable and ........ 
    compare implementations which will cover in detail in the future session,
    
    but for now we mnust understand that, what's ever the type of class we are specifying here,
    should tell java, how to sort the elements, either java should know it automatically, 
    if it's pre-defined class like "String", or "Integer" or "Float" or "Double", 
    then java will automatically know by default, 
    to sort that elements,
    
    but if we are creating a """"...pleasent...."""" class of ours, 
    in the "TreeSet" and specify that as a "TreeSet" type, then we should also tell java, 
    how to sort the customers, weather we want to sort them based on thier first names, weather we want to sort
    themm based on thier age, thier salary, java doesn't know that, 
    so, we need to tell java about that, if we trying to use a custom class as the type in "TreeSet".
    
    in this particular example,
    like on " TreeSet<String> treeSet = "we are using "<String>" here on the LHS - Left-Hand Side,
    we have to upply the "Natural Order of the Elements", 
    
    Let's put "C"
    here in the very beginning, to see what's happens  e.g. 
    
    treeSet.add("C");
    treeSet.add("B");
    treeSet.add("A");
    
    System.out.println(treeSet);
    
    result:
    
    A, B, C
    
    we still get ABC, because again the "Natural Order is implemented",
    
    "HashSet" 
    
    Last time we have talked about "HashSet", 
    remember we have told that "HashSet" is a "Random Access Element Collection" "List",
    
    so, if we try to print the "HashSet" again and again etc, 
    we might see a different order, 
    sometimes if we use "HashSet" here, sometime it's print A, B, C, 
    sometimes it's will print B, A, C, or C, A, B, 
    anykind of sequence or anykind of random dequency,
    becuase i'ts peek automativally, that the property of "HashSet",
    
    but incase of "TreeSet", no metter how many times we run it, 
    we always get the same order, based on the sorting implementation available in the class  type, e.g.
    "<String>" on "TreeSet<String> treeSet = new TreeSet<String>();",
    
    
    so, that all we wanted to covered about "TreeSet",
    please read about java documentation in the APA Docs, 
    to understand what's are other methods and utilities "TreeSet" provides, 
    but it's pretty much similar to what we saw in the "HashSet" example, 
    like remove, or add, or get and contains etc..
    so, all this similar methods are available in the "TreeSet" Class as well, 
    
    and that all we wiil focus on, on this particular session.
   
    */
    
}
