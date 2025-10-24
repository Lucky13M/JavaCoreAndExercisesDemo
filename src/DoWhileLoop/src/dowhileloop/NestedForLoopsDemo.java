/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dowhileloop;

/**
 *
 * @author pc
 */
public class NestedForLoopsDemo {
    
    public static void main(String[] args)
    {
        /*
            Let's get started with "Nested For Loop" in Java,
            So, we talked about the "While Loop", the "DoWhile Loop, 
            the "Classic For Loop", also the Enhanced For Loop",
            So, now we are going to look at the variation of the "Classic For Loops",
            in a condition, where we have to use more than one "Loop",
            in a "Nested Fashion",
        
            And How do we do that, What are the used case when we used that,
            so infront of me, I can see the example which is prepared, 
            for "Nested For Loops"
        
            int[][] arr[][] = { {2,7,9}, {3,6,1}, {7,4,2}};
        
            for(int = 0; i < 3; i++)
            {
                for(int j = 0; j < 3; j++)
                {
                    System.out.print(arr[i][j] + " ");
                }
            }
        
            We have created a Two Dimensional Array,
            as we can see on the line, we have created an "Integer Array",
            and put Two Squaire Brackets e.g int"[][]",
            which are basically simbolizing that this is a Two Dimesional Array,
            So, This Two dimensional Array is going to hold technically a "Two D Metrics",
            and we are going to used a concepts of the "Nested For Loop",
            To print this "Two D Arrays" in a "Two D Metrics Style",
            where we will be able to see the "Rows and Colomns" clearly,
        
            Let's try to interpret this particular to the "Two D Array",
            
            int[][] arr[][] = { {2,7,9}, {3,6,1}, {7,4,2}};,
            
            So, we have a curly braces e.g {}; outside, 
            and we have three inner elements {},{},{}; which symbolises three "Rows" basically,
            so, this is the first row e.g {2,7,8}  
            and each of the rows have three elements each elements, 
            which symbolises the column values or the item values,
            so, it's basically a Three into Three Two D Array, 
            which has three rows and three columns,
            it's Three into Three Array,
            which has Three Dimension on the Row side,
            and Three Dimension on the Column side,
            Or just a Three by Three Metrics,
            Or a Three by Three Two D Array,
            
            So, as we know that incase of Arrays, 
            everything start from Zero e.g "0", 
            so, technically if we talk about the "indexes",
            it's will be the index zero e.g index[0], index[1], and index[2], on the Row side,
            and similary index[0], index[1], index[2], on the column side,
            So, that something we should remember, because we are going to use this particular concepts,
            then we write the "for loop",
        
            So, Let's try to write a "for loop",
            we put this KEY WORD called "for",
            and then we write the initialization e.g int i = 0;
            then we are writting the termination condition 
            and we are saying runs this particular loop or run this whole loop,
            e.g first for loop (int i = 0; i < 3; i++;){ it's start here
        
                                    statement for second for loop;
        
                                } then the first for loop end here.
        
            we will run this whole loop till the termination condition is FALSE e.g i < 3 till or 3 < 3,
            and keep incrementing the initialized variable at every step e.g i++;,
            
            Then inside "for loop", we are writting another "for loop",
            which has another different variable called "j" e.g int j = 0;
            it's can be anything, we can name it with anyithing we want, 
            and this also start with Zero, index[0], 
            and this also has a similar condition which say's run this run this particular loop,
            e.g i < 3; i++;
            till the time the value of "int j" or "j" is less than 3,
            
            and keep incrementing j++; at every step, 
        
            Print the element of Array, 
            which has the current value of i,
            and the current of j,
        
            System.out.println(arr[i][j]);
        
            and this are basically the posiotions, for steps of Rows and Columns,
            and this are not the element,
            the elements will be represented by this whole "arr[i][j],
            but print which is at current i and j's position values,
            that what's this code means,
            
            So, let's understand this how it's going to work, 
        
            into a first for loop,
            
            at first we have i = 0;, 
            0 is less than 3, yes,
        
            then it's jump into a into a second for loop before incrementing the  i++ loop,
        
            and of course inside and it initializes j as well to 0,
            0 is also less than 3, yes,
            
            the first condition/termination on the first loop, went through that is why,
            we are on the second for loop,
        
            and the termination/condition went to TRUE, 
            remember, in this particular case, 
            the values of i and j are  0 and 0 respectively,
            and we are saying print the Array of Zero and Zero, e.g arr[0][0], 
            so, Zero at Rows and Zero at Columns Alignment should be printed e.g arr[0][0],
            
            So, this is the Zero at Row e.g index[0], 
            int[][] arr = { {2,7,9}, because this is the first block of a Row, and the Row start at index[0],
            as well as column start at index[0],
            so, this is the Index Zero at Row as a whole e.g {2,7,9}, because this is the first block,
            this is the first element/value at index[0] e.g { {2,
            so in this case the value of 2 it's should get printed,
            
            Than it's going here e.g j++; and it's increment the j to 1,
            e.g. int j = j + 1; or
            0 + 1 = 1,
            and again checks the condition is one less than 3, e.g 1 < 3;
            so yes one is less than 3;
            it's going here on System.out.println(arr[i][j]);, remember it's did not go up, 
            on top of the first loop to start a new "int i = 0;,
        
            i is still zero, i = 0;
            but j has moved from zero to one, int j = j + 1; or j = 0 + 1, 
            so, now we are trying to access the element, which is number 7, 
            which is at zero through first column e.g arr[0][1],,
            which is going to be "{, ,7," and so "{, ,7,"  is going to be printed,
        
            simiraly on the next iteration, 
            j is going to get incremented from 1 to 2, 
            and again the condition will be evaluated, so 2 < 3, all good,
            it's will again come to  a System.out.println(arr[i] rows, and column [j]);,
            where is System.out.println(arr[0][2]);, 
            now it's will say print the value of zero row, e.g index[0] or arr[0],
            and the second element or the third element, 
            so, zero row "arr[0] and the second column or the third element which it's 9,
            9 will get printed, 
            
            than again j will be incremented, 
            j++; 2 + 1 = 3, 
            and now the condition will be evaluated, is 3 less than 3, 3 < 3, no it's not less 3,
            the condition becomes FALSE, 
        
            So, it's breaks out of the second loop only, 
            and print an empty line e.g System.out.println();
            because we not writting anything here,
            
            and now it's will go back to the first for loop,
            and it's will do an increment of i++;
        
            and now i will move from 0 to 1,
            and now the evaluation will happen, is 1 less than 3, yes 1 is less than 3.
            
            so, again initialize j with the fresh zero, e.g int j = 0;
            
            the previous j got destroyed, the moment we come out of the loop,
        
            so, this is a new j again get initialized to zero,
            zero is less than 3, e.g 0 < 3, yes
            than it's goes here e.g System.out.println(arr[i][j]);
            so, now its will print the value of this 2D Array which is sitting at arr[1][0];,
            arr[1] is the second row, arr[1]"[0]" is the first column 
            basically second row and first element/value, of which is 3,
        
            again j is going to get incremented,
            and it's will become from zero to one, 
            e.g 0 to 1, int j = j + 1, or j = 0 + 1;,
            so one is less than three yes, e.g 1 < 3, yes
            it's will again come here System.out.println([1][1],
            it's will print the value of the Array which sitting Array at arr[1][1],
            for row equal to 1 and column equal to 1, which will be 6,
            
            similary j will get incremented again,
            e.g int j = 1, j = 1 + 1 = 2;,
            again 2 is less than 3, 2 < 3, yes,
            come back here System.out.println([1][2]);, 
            will print value/element 1,
        
            and again will increment j, j will be come 3, 
            3 is less than 3, 3 < 3, no, it's FALSE, 
            a condition is FALSE, 
            so, it's jumps out of the loop, and  
            i'ts goes to an empty line e.g System.out.println(); and prints a blank line,
            
            Again i'ts goes back to increment i++;
            and i now becomes 2,
            
            two is less than, 2 < 3, yes, 
            it's again go here, initialize j again with zero, int j = 0;,
            etc..
        
            so, the idea is execute the inner loop, 
            for every value of the outer loop, 
        
            so, whenever we have a senarior,
            where we have to iterate over a collection,
            based on a certain value of another collection,
            than we can use a Nested For Loop.  
        */
        
          int[][] arr = { {2,7,9}, {3,6,1}, {7,4,2}};
        
            for(int i = 0; i < 3; i++)
            {
                for(int j = 0; j < 3; j++)
                {
                    System.out.print(arr[1][1] + " ");
                }
                
                System.out.println(" ");
            }
    }
    
        
    
}
