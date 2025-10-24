/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package dowhileloop;

/**
 *
 * @author pc
 */
public class DoWhileLoopsDemo {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        /*
        ]The While and do-while Statements,
        
        The while statement continually executes a block of a statement while a particular condition is True,
        its systanx can be express as 
        
        while(expression)
        {
            statement(s)
        }
        
        The while statement evaluates expression, which must return a boolean value,
        if the expression evaluates to true, 
        The While statement executes the statement(s) in the while block, 
        The statement continues testing the ,
        and executing its block until the expression evaluate to False,
        
        Using the while statement to print the values from 1 through 10 can be accomplished as
        in the following WhileDemo program,
        
        int count = 1;
        
        while(count < 11)
        {
            System.out.println(" Count is = " + count);
            count++;
        }
        
        We can implement the infinity loop using the while statement as follows,
        
        while(true)
        {
            //My code its goes here!
        }
        
        The java programming language also provide a do-while statement, which can be follows as,
        
        int count = 1;
        do
        {
        
            System.out.println("Count is = "+ count);
            count++;
        
        }while(count < 10);
        
        */
        // A variable name called "count" with the value of 1 or initialized as 1, 
        int count = 1;
        
        /*
          Here we have do,
          Statement,
          Condition Change statement,
          and then we check the condition in the end, 
        
          So, the idea is, if we have a used cased where,
          before we even evaluate the condition, we want to print something,
          even before we evaluate the condition, if we want to do something,
          in that case we will use a DoWhile Loop,
        
          even before the while, the actual while loop starts, 
          if we want to execute the statement, we will use "do while loop".
        
          For example if we want to print the initial value of an account e.g int account = 1, 
          even before the condition checks,
          than we will we can use DoWhile Loop 
        
        */
        
        System.out.println("This is a DO WHILE LOOP STATEMENT");
        System.out.println(" ");
        //Then we write "do" KEY WORD
        do{// we write these curly braces 
            
            /*We print the value of "count",
              so, we say print this particular statement without checking anything,
              this condition will be executed for the first time without any checking any condition at all,
              this will just work as it, Like a normal Java Statement,
            
              After that we are incrementing the value of an account, 
              count++;
            
              that we checking the condition 
              while(count < 10)
            
              When this particular condition has been checked,
              the first increment has already happend, e.g count++;
            
              But in the while case we did a comparison, 
              before even the first increment, 
            
             the comparison happened with the original value of count, 
            
             But the here on DoWhile Loop the first comparison is happening with the incremented value of a count.
            
             So now we will use this when we want to do, or write some initialization code,
             before we actual hit the condition, 
            
             if the condition is above of false,
             than the condition will return to false,
             and the Loop will be exited, 
            
            */
            System.out.println("The count is ="+" "+count);
            
            //And then we implimenting the value of "count" with + 1 continuesly
            count++;
            
        }while(count <= 10);// and then we writting the condition which says "
        //" while "count" is less than 10 and semicolomn  
       
      
    }
    
}
