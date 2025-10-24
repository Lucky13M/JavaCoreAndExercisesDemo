/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dowhileloop;

/**
 *
 * @author pc
 */
public class ForLoopsDemo {
    
    public static void main (String[] args)
    {
        /*
            For Loops Statement / For Statement
         
            So far we covered about "while loops and "do while loops", 
            and we also saw different examples of using different types of data structures,
            Like Arrays, but one of the core requirements,
            it's whenever we are working with any kind of collection its to iterate/access or irate ,
            its exactly similar to what we exampled on the "do while" and "while" lectures,
            that we will often require to iterate/access or a collection or a data structure,
            
            And for that one of the most sofisticated and easiest way to do that is using For Loops,
            
            So, let's understant the sytanx of For Loop,
            
            for{ initialization; termination; increment)
            {
                statement(s);
            }
            
            Let's also try to compare it with the "while loop",
            so that we can understand how it's compares with a "while loop",
            
            So, if we see the sytanx,
            we first see the term initialization,
            then we see term termination,
            and then we see the term called increment,
            Now if we try compare it with a while loop,
            There also we basically did these three things,
            
            We first initialized the variable outside the "while loop",
            which we first initialized a variable outside the while loop,
            which is called initialization,
            and then we write the condition, which is our termination condition,
            e.g while i is greater than 10 or while i is less than 10, 
            so that is the condition, which is also the termination statement,
            the loop will continue to execute till that condition evaluate to FALSE,
            and that when the loop terminate, that we call it's a termination,
            and then the third piece of it's the increment,
            the i++; which we used to do in the "while loops",
        
            so, these three positions together make or constitude anykind of loop,
            in anykind of a programming langauge,
        
            and For Loop If we see, 
            the kind of code which we used to write in the "while loop",
            in multiple lines, where we first initialized the variable, 
            than we write the condition in the while block, 
            and then inside the while block, we used to increment the variable,
            
            Now all of that can be done in a single line, in a "for loop",
            and that is why we say it's is the most sofisticated and easiest way to write loops in java
            so, we write all of this three things,
            The initialization,
            The termination or condition,
            The increment or decrement,
            values in the single line,
            and then we start with the curly braces,
            and then we write the code that keep  executing till the condition evaluate to false,
        
            Example,
            This is the class, which will demostrate the usage of "for loop",
            so again we have a public static void main method, 
            which we is the entry point,
        
            then we used the KEY WORD "for",
            and we put the standard braces or brackets e.g "()",
        
            and then we perfomed the initialization,
            where we need to initialized the variable e.g "int i = 1" initiation done, 
            we end with the semicolon e.g ";", so that it's is a single statement understood by Java,
        
            then we write the condition, which is our evaluation/temination condition,
            so this condition is basically the deciding factor of how long our Loop should run,
            it's exactly similar  to what we used to write in the "while loop" block,
            we are perfoming all of those three steps but we are perfoming on a single line,
        
            and then we write "increment/decrement" values, 
            which are going to change the evaluation condition everytime at every step e.g " i++; ",
             
            So technically, what we are saying here, 
            start with i is eaqual to 1, 
            and then check the condition i is less than 10, 
            so the first step it's will be checking if 1 is less than 10, 
            if the condition holds "TRUE", go inside the "for loop" execute/print the statement,  
            and then go back to this particular statement e.g " i++; ",
            so i becomes 2, and again we go back to the condition, 
            and again we check if 2 is less than 10, yes it's is...,
            so again we go inside the "for loop" and do whatever it's can be written there,
            they can be multiple statement there.
        
            the condition cheking, execution and increment will continue till the time,
            this " i < 10; " condition holds "TRUE",
            so, the moments this condition becomes FALSE,
            the control will come out, 
            
            for(int i: i < 10 : i++)
            {
                System.out.println(" Count is "+ i);
            }
        
        */
        
          for(int i = 1 ; i <= 10; i++)
          {
                System.out.println(" Count is "+ i);
          }
    }
    
}
 