/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dowhileloop;

/**
 *
 * @author pc
 */
public class WhileLoopsDemo {

    public static void main(String[] args)
    {

        /*This is a simple While Loop

        Why do we need loop statements,
        So, Generaly whenever we are dealing with some data structures in Java,
        which can store multiple elements e,g we saw an Array which can store multiple elements,
        String is also a basically technically charater array which is storing multiple characters,
        So, whenever we have these kind of data structures,
        where we have multiple elements being stored in the same.....

        than in that case we would like to have a way to "ietrate" or to access all of the elements
        in a seamless fashion,

        the are one of the ways to access them indiviually one by one,
        but thats the too much of work or code,

        it's has to be a simpler way of accessing all the elements one by one,
        if we want to, and that where the mejority of the used cases of using loops coming to picture,

        Now Java provide multiple constructs to Loops in Java,

        The is a While Loop
        The is a Do While Loop
        The is a For While Loop
        The is a an Enhance For Loop

        And in the previous version of Java a used case of a ietarate or access is very porpular,
        So, there are multiples ways in which we can actually ietarate a colletion,
        and access all the elements of the colletion one by one,
        and we can use it to multiple useful cases,
        e.g
        We have huge pay of a salaries and we want to give a bonus to each of the employees,
        and we add the bonus to the salary,
        than we need to do addition to all the employees,

        it's will be nice to have or written on a While Loop,
        and the While can automatically access all the employees one by one,
        and keep adding the bouns to the salary,
        this will be an easier way to this,

        ruther than indiviual updating each employee salary,

        And the First Loop Statemet we are going to understand is a WHILE LOOP,

        So, the sytanx of While Loop is very straight,

        We write the "while" KEY WORD
        we enter the actual condition which will be evaluating to a Boolean to TRUE/FALSE,
        So, we write an expression which will be a Boolean expression,
        exactly similar to the conditions which we are used to write on our "if statement",
        So, we write the condition which will evaluate between to TRUE/FALSE,
        And then we write statement/s, 
        and these statement/s will be executing till the time,
        this particular condition or expression evaluate to TRUE,
        
        it's will enter the while block, 
        it's will evaluate the expression,
        if the statement becomes TRUE, 
        then the statement inside this particular while block will be executed,
        and after the execution of the statement,
        
        It's will again go back, 
        and again evaluate the expression till it's TRUE
        
        while (expression)
        {
        
            statement/s
        
        }

        */

        int count = 1;

        System.out.println("This is a WHILE LOOP STATEMENT");

        //the comparison happened with the original value of count,,
        // as we are saying while count is less than 10 than to this, inside the block.
        while(count < 10) // we have while and condition statement
        {
            //We print the value of "count"
            System.out.println("The count is ="+" "+count);

           
            
            count++;
            
             /*And then we implimenting/incrementing the value of "count" by + 1 continuesly.
               we are using a POST INCREMENT OPERATOR, 
               this is same as this, count = count + 1; 
               so, we basically incrementing the count and chek the condition again 
             */
        }
    }

}
