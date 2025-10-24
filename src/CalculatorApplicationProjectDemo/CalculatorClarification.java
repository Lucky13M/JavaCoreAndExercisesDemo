/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package CalculatorApplicationProjectDemo;

/**
 *
 * @author pc
 */
public class CalculatorClarification 
{
    /*
    ReadInput 
    
        public static String ReadInput()
        {
            Scanner scanner = new Scanner(System.in);
    
            System.out.println("Inpout Expression (for eg: 4 * 3 / 2 ");
    
            String inputLine = scanner.nextLine();
    
            scanner.Close();
            
            return inputLine(); 
        }
    
            This "inputLine" it's comes back here in the "inputExp", 
    
        Main Method 
        
        Want's We Have a Captched a Fully Expression of which is Numbers and Arithmetic Sysmbols, 
    
        import java.utl.*;
        import java.io.*;
     
        Public class Main()
        {
            public static void main(String[] args)
            {
                final String inputExp = ReadInput.read();
                
                Queue<String> operators;
                Queue<String> numbers; 
    
                String numbersArr[] = inputExp.split("-+/*");
                String operArr[] = inputExp.split("[0-9] + ");
    
                numbers = new LinkedList<String>(Array.asList(numbersArr));
                operators = new LinkedList<String>(Array.asList(operArr));
    
    
                Using the poll() method,
                If we remember the "poll()" method of the Queue, 
                We use when we want to Fetch the First Front Element, The Head Element of the Queue, 
                so, which ever element is sitting at the head of the Queue, 
                will be taken out the Moment we call the "poll()" Method, 
    
                So we are Fecthing the First Number for the Numbers Queue, 
                in this case on e.g. "4+5*3/2", "4" will be Fetch here on "res" variable name,
                
                Double res  = Double.parseDouble(number.poll());
    
    
                Running a Loop on the Numbers Queue, 
                e.g.
                "
                     Queue<String> numbers;
    
                     numbers = new LinkedList<String>(Array.asList(numbersArr));
                    
                we will Run this particular Loop Till Particular Queue is Not Empty, as we have a "Negation" e.g. "!" here,
                so we are going to "Pick Numbers One by One" From These "Numbers Queue",
                Till The "Number Queue Becomes Empty",
                e.g. " while(!numbers.isEmpty){}", 
    
                while(!numbers.isEmpty())
                {
                    String opr = operations.poll();
                    
                    Operate operate;
                    
                    switch (opr)
                    {
                        case = " + " :  
    
                                
                                //here we are Assigning an Object Type e.g. " Add(), Multiply(), Divide(), Subtract()",
                                //into this Interface Refference e.g. "Operate operate", 
                                //So, we are using the Concept of Dynamic Binding, 
                                // And the Object Type, will depend upon the "Expression" e.g. case : "/", "-", "*" or "+",
    
                                operate = new Add();
                        break;
    
                        case = " - " :
                                operate = new Subtract();
                        break;
    
                        case = " * " :
                                operate = new Multiply();
                        break;
                        
                        case = " / " :
                                operate = new Divide();
                        break;
    
                        default:
                                continue;
                    }
                    
                    So, Let's have a look at these Classes, what's are containing, 
                    we mean the Add() Method Class, Subtract() Method Class, Divide Method Class, Multiply Method Class, 
    
                    all of these Methods Class are implementing a Method Called Interface, 
                    as we can also use the "var-arch Array",
                    this is called "var-arch Expression" e.g. "..." into "Double...", 
                    this means that these "numbers" will be an Array of albertary length, it's can be one element array, 
                    it's can be two element array, or whats'ever we supply, 
                    but it's still going to be the Fix Length Array, 
                    But the length is going to be dependent upon on, how much argument is supply to this particular method, 
                    e.g. 
                    " 
                        public interface Operate
                        {
                            Double getResult(Double... numbers);
                        }
                    ", 
    
                    SO, we go to the Add() Class,
                    e.g. 
    
                    public class Add implements Operate
                    {
                        @Override
                        public Double getResult(Double... numbers)
                        {   
                            Double sum = 0.0;
                            
                            for(Double num : numbers)
                            {
                                sum += num;
                            }
                            
                            return sum;
                        }
                    }
    
                    if we go to the Multiply Class
                    e.g.
                    " 
                    public class Multiply implements Operate
                    {
                        @Override 
                        public Double getResult(Double... numbers)
                        {
                            Double result = 1.0;
    
                            for(Double num : numbers)
                            {
                                result *= num;
                            }
    
                            return result;
                        }   
                    }
                    ", 
    
    
                    if we go to the Subtract Class
                    e.g. 
                    " 
                    public class Subtract implements Operate
                    {
                        @Override
                        public Double getResult(Double... numbers)
                        {
                            Double result = numbers[0];
    
                            for(int i = 0; i < numbers.length; i++)
                            {
                                result -= numbers[i];
                            }
                            
                            return result; 
                        }
                    }
                    ", 
    
                    Similary in the Divide Class, 
                    e.g. 
    
                    public class Divide implements Operate
                    {
                        public Double getResult(Double... numbers)
                        {
                            Double result = numbers[0];
    
                            for(int i = 0; i < numbers.length; i++)
                            {
                                result /= numbers[i];
                            }
    
                            return result;
                        }
                    }
                }
                
                
                Then we go to the next line out side "switch case block", 
                e.g. 
                " 
                    while(!numbers.isEmpty())
                    {
                        String opr = operations.poll();
                    
                        Operate operate;
                    
                        switch (opr)
                        {
                            case = " + ":  
                                operate = new Add();
                            break;
    
                            case = " - ":
                                operate = new Subtract();
                            break;
    
                            case = " * ":
                                operate = new Multiply();
                            break;
                        
                            case = " / ":
                                operate = new Divide();
                            break;
    
                            default:
                                continue;
                            }
                    }
    
                    So want's we have filled that based on the case, 
                    while filtering all these expression e.g. " 4+5*3/2-1", 
                    and we picking up "*+- and /" sequentially 
    
                    Then we go to the Next line out side "Switch Case Block", 
                    e.g. 
                    "
                        switch(opr)
                        {
                            case = " - ":
                                operate = new Subtract();
                            break;
    
                            case = " * ":
                                operate = new Multiply();
                            break;
    
                            case = " / ":
                                operate = new Divide()
                            break;
    
                            case = " + ":
                                    operate = new Add();
                            break;
                            
                            default:
                                    continue;
                        }
    
                       This is out side the switch case block, 
                       
                       e.g.
                       "
                         Double num = Double.parseDouble(numbers.poll());
                       ", 
    
                       which is to pick the Number from the Queue using "poll()" Method, 
    
                       Remember we already got One "poll()" method on top 
                       e.g. 
                       " 
                            Double res = Double.parseDouble(numbers.poll());
                       ", 
    
                       so, as for this example, "4+5*3/2-1"
                       "4" was here in this "Double res", 
                       
                       and Now when we do this "number.poll()", again, on this example, "4+5*3/2-1"
                       "5" will be pocked-up, 
    
                       Because that will the Next Head of the Queue, 
                       
                       so, it's will pick-up "5" on "Double  num", because that will be the next head of the Queue,
                       e.g. "Double num = Double.parseDouble(numbers.poll());", 
    
                       And Then we Call:
                       e.g.
                       "
                            res =  operate.getResult(res, num);
                       ", 
    
                       and then we call "operate" dot "getResult()", 
                       Now this "getResult" will be called besed on the Expression
                       e.g. 
                       "
                            case = " - ":
                                operate = new Subtract();
                            break;
    
                            case = " * ":
                                operate = new Multiply();
                            break;
    
                            case = " / ":
                                operate = new Divide()
                            break;
    
                            case = " + ":
                                    operate = new Add();
                            break;
    
                        which was encounted First in the Queue, 
                        again looking at the example, "4+5*3/2-1" First Expression Encounter which  " case: " + " ", 
                        the "Excpression was '+', 
        
                        So the "operate" Type of Object is of " = new Add(); "Method Object Type", 
                        
                        And when we call "operate.getResult(), 
                        The getResult Method of "Add Class" is going to get invoked
                        e.g. 
                        " 
                            public Double getResult(Double... numbers)
                            {
                                Double sum = 0.0;
                                
                                for(Double num : numbers)
                                {
                                        sum += num;
                                }
                                
                                return sum;
                            }
                        ",
    
                        And it's going to " sum " = "4 and 5", 
                        e.g. " (res, num); " 
    
                        Because this "res" is holding "4" right now, based on what's we have described here.. e.g. 
                        number.poll(), 
    
                        And this "num" is holding the second operand basically, basically "5" here, 
                        so, " 4 + 5 " get the evaluated here in this case 
                        e.g. 
                        "
                            res = operate.getResult(res, num);
                        ", 
    
    
                       
                        e.g.
                        "
                            After Adding " 4 + 5 ", And then again it's goes back here... 
                            
                            while(!number.isEmpty)
                            {
                                Double opr  = operators.poll();
    
                                switch(opr)
                                {
                                    case = " + ":
                                            opearate = new Add();
                                    break;
    
                                    case = " - ":
                                            operate = new Subtract();
                                    break;
    
                                   case " / ":
                                            operate = new Divide();
                                   break;
                                   
                                   case = " * ":
                                            opearate = new Multiply();
                                   break;
                                   
                                   default:
                                           continue;
                                }
    
                                Double num = Double.parseDouble(numbers.poll());
    
                                res = operate.getResult(res, num);
    
                               ......  -  It's Checks if the Number Queue " !Number ", is Now Empty, No it's is NOT EMPTY
                               Becuase we still have " * 3 / 2 ", left in there..
                                e.g. " while(!numbers.)it's Check if the Number Queue is still Empty, No it's Not Empty,
                                
                                so, again it's does the "String opr = operations.poll();"
                                and it's picku-up "Multiply" sign here.., Then it's again Runs the Switch case, 
                                it's sense's a "Multiply" sign, it's will go here,
                                e.g. " case " * ": 
                                and it's will initialize the operate interface refference, as the object of "Multiply" class, 
                                e.g. " operate = new Multiply(); ",
                                then come in here.. e.g. " numbers.poll() ", 
                                Double num = Double.parseDouble(numbers.poll());
                                it's will do Fetch the following number, and this time the following number is "3",
                                the numbers.poll() is going to pick-up "3", 
                                so, "3" will be poicked-up here, 
                                and then the "current value" of Result, which is already " 4 + 5 = 9" "9", 
                                
                                the "Current Value" of Result will be updated here... 
                                e.g. " (res, " , so, " res " will be nine here, and num will be "3" here e.g. " 3) ",
                                and when we call "operate.getResult", 
                                the "Multiply" Classe's getResult will get called, and it's will say 9 into 3, 
                                which will become 27, 
                                and at the end it's going to divide 27 by 2, 
    
                                which was the last value of the "number.poll()", it's is going to execute 27 /2 
                                and what's ever value it's will get, it's going to store back into the "res" variable, 
    
                                and then it's is again going, to go back hare..
                                and again going to check the condition if the number queue is not empty, 
                                but now the numbers queue is empty, because two was tge last element, 
                                
                                so, it's going to come out of the loop,
                                and it's going to print the final result, 
                                e.g. 
                                " 
                                    System.out.println(res);
                                ", 
                     
                            }
        
            }
        }
    */
}
