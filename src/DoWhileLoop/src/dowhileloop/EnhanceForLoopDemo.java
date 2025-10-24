/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dowhileloop;

/**
 *
 * @author pc
 */
public class EnhanceForLoopDemo {
    
    public static void main(String[] args)
    {
        /*
            Enhance For Loop Statement
            
            So, we covered about the "for loops" and structure of it,
            and the control flow of it in the previous session, 
            
            It's another way of fighting "for loops"
            which is bit even more smarter than the traditional "for loops"
            which we called "Enhance For Loops",
            
            We generally used the "Enhance For Loops",
            or senarios whenever we have to iterate/access over collection of items, 
            or an Array of items, 
            Those are the most porpular and common used cases of using "Enhance For Loop",
            
            And this "Enhance For Loop", is even simpler, like we said, 
            than writting a classic "for loop", 
            and the syatnax is simple like, 
        
            we again start with "for",
            than we put the starndad brackes, 
            
            for(int item: numbers)
            
            Note:
            numbers - it's where we specify the collection of An Array, List, or Map 
            so whatever different kind of collections which are avaible in java,
            
            we put a ":";
            and than we put a representation of the member of this collection,
            e.g
                for(int item : numbers )
                for ( we put a representation of the member of this collection,
                and "we put a : colomn " 
                and  we specify the collection, e,g Array, List, Map, 
                or whatever different kind of collections which are avaible in java,
        
                For example, 
                Here is numbers is basically is an "int" array,
                so, this "int[]" array means, that this array can only hold integer numbers,
                and that why we write " int: ",
                because this Array is only having integers,
                than we put any place holder variable name,
                it's can be anything, any variable name that we want write,
                because this is a temporary variable e.g "int item".
        
                so now this code is going to execute in a manner,
                that it's is going to iterate/access over this Array "numbers" one by one.
                starting from the first element, going to the last element,
                e.g {1,2,3,4,5,6,7,8,9,10},
        
                we don't need to write any initialization code,
                we don't need to write any termination condition code,
                and we don't need to write any incrementation or decrementation code also,
        
                And how these three values, that are actually taken key of......
                
                So, we talk about the initialization,
                e.g " int item : "
                As we have put an Array "numbers" here or a data structure e.g "for(int item : "numbers")
                the automatic initialization index is going to be the first index  e.g "{ 1,",
                so, when we do the iteration/accessing, 
                when this for loop is going to execute,
                it's is automatically going to initialized  a temporary variable,
                with the value at first index, which is the index 0,
                As we know that "Array" is a Zero or 0 index base structure,
                
                than comes the condition part, so the condition evaluation is going be,
                again based on the size of the "Array",
                or the size of the data structure which we are using,
                it's is going to start from the first index, which is the index 0,
                and it's is going to iterate till the "Arrays" last element is reached,
                so, technically start from the index 0, 
                and go till the last element, e.g {1,2,3,4,5,6,7,8,9,10},
                from index 0 e.g index[0],index[1],index[2],index[3],index[4],index[5],index[6],index[7],index[8],index[9]
                and go till the last element, that our evaluation condition,
                
                And then comes the increment part,
                so, at each step, after it's has successfully access the first element,
                automatically the index is going to be updated, to pointing to the next element,
                so if it's start from here e.g. index[0] to iterate/access on "{1,",
                want's the step iteration/access is complete,
                "int item" is automatically going to be incremented to "index[1]",
                the value "{2,", or "int item" is going to holding "2",
                similary "int item" will keep holding the new value of the collection item one by one,
                till the collection items last element is reached, 
                so, this is the basic premise,
                that we can write a collection variable here  
                e.g. for(int item: "numbers";, and keep iterating over it, 
                and this "int item:", 
                what'sever variable we write here, will hold the current items value one by one,
                so, in the first step this is "int item: is going to hold {1,
                in the second step this "int item" is going to hold {2,
                in the third step this "int item" is going to hold {3,
                and so and so forth...
                that the basic Idea.
                
                System.out.println("Count is "+ item);,
                will basically print enable to print all the element of the Array,
        
                The result or Output
        
                Count is:1
                Count is:2
                Count is:3
                Count is:4
                Count is:5
                Count is:6
                Count is:7
                Count is:8
                Count is:9
                Count is:10
        
                And that proberbly one of the most porpular usage as well,
                if we want to just print all the elements or access all the elements of the Array or
                collection one by one then just used a "Enhance For Loop";
        
                so, we can see at each step it's printing the value of "int item",
                and the value of "int item" is basically the subsequency elements of the array,
                that the whole idea with "Enhanced For Loop"
                
                But for developer it's is making it easier,
                because it's knows that if we are iterating over a colletion,
                it's will start with the first element and it's will go till the last element.
                so, it's know the initialization value,
                the condition/termination,
                and it's also know's the incrementation.
        
                And that the reason we will use a "Enhance For Loops", 
                in java for iteration or collection.  
      
            int[] numbers = {1,2,3,4,5,6,7,8,9,10};
        
            for(int item: numbers)
            {
                System.out.println("Count is "+ item);
            }
        */
        
        System.out.println("This is the Enhance For Loops");
        
        int[] numbers = {1,2,3,4,5,6,7,8,9,10};
        
        for(int item: numbers)
        {
            System.out.println("Count is "+ item);
        }
    }
    
}
