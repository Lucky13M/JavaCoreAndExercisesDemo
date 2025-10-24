/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionHandlingDemo;

import java.util.*;
import java.io.*;

/**
 *
 * @author pc
 */
public class ExceptionHandlingClarification {

    /*
        Let's get started with "Exception Handling" in java, 
        Using "Try and Catch Block", 
    
        So, in the previous session, 
        We had a looked at the senarious,
    
        where an "Exception" Can Occur,
    
        How do we see that, the is a "Run-Time/Unchecked Exception", or the is a "Checked Exception", 
        or the is a "Custom/Checked Exception", 
        
        Now we did Not Talked about, How to "Handle" these "Exceptions", 
        And Now we are going to Focus, on the "Handling" Part, 
    
        So, when'ever we have to "Handle" those "Exceptions", 
        The way java provides it's that it's using the "Try Catch and Finally Blocks", 
        e.g. 
        "
            try
            {
                code
            }
            catch and fianlly blocks....
        ",
    
        so, "Try Catch and Finally Blocks is basically a bunch sysntax which we have to follow, 
        to "Handle" Different Types of "Exceptions", on our Programming Code, 
    
        And The "Sysntax" of a "Try Catch and Finally Blocks" is pretty straight forward, 
        
        We write "try" 
        And then we put "Curcly Braces" e.g. " { } ", 
        And Then We write Whats'ever "Code" which might "throws" an "Exception", 
        We dont know that but it's always safer, to enclose our "Code" with "Try Catch and Finally Blocks", 
        So, that, we know that "If an Exception Occures in the Try Block", 
    
        The we can "Handle" it, in the "Catch Block", 
        
        So, it's always Consider the Better Practise to "Enclose our Aplicaction Code in a Try Catch Block",
        So, that we can "Handle Exceptions", 
    
        Then First Piece
    
        So, we put this "try" block, 
        
        "And Write All Suspecious or Non-Suspecious Code, Which May or May Not "throws" and Exception",
        inside the "try block", 
        e.g. 
        "
            try
                {
                    code
                }
        ", 
        
        Want's we have done the "try block" part, 
    
        Then here comes the "Catch" Block part, 
    
        Let's go to the "Catch" Block, 
        So, this is how the sysntax look like, 
        e.g. 
        " 
            try
            {
                code
            }
            catch (ExceptionType name)
            {
                
            }
            catch (ExceptionType name)
            {
                
            }
        ", 
    
        Want's we have written the "try block", 
    
        The we write "catch" e.g " } catch ", 
        
        And we put "braces", e.g. " ( ) ", 
    
        And we write the "ExceptionType" which this block e.g. "try {  code  }", might "throw", 
    
        All the "ExceptionType" which we are interested in "catching",  e.g. " catch ( ExceptionType ", 
    
        We might Not be Interested in "Catching" all the Different "Exceptions", 
        But only a "Few-Ones", based on our "Business Requiement", 
    
        So, what'ever "ExceptionType" we want to "catch", 
        we are going to "catch" it like this, 
        e.g.
        " 
            catch (ExceptionType name)
            {
                
            }
        ", 
    
        And if the "Exception" Occured in the "try code", e.g. " try { code } ", 
        
        Let's say we have specified an "ArithmeticException" here e.g. " catch ( ArithmeticException ", 
        
        And if any Line of "Code" in the "try Block", 
        "throws" an "ArithmeticException", this is a "ExceptionType name", 
        then this, "catch block" 
        e.g. 
        "
        catch(ExceptionType name)
    
        ", 
        is going to "catch" the "ExceptionType name", 
    
        And Then inside these Curcly Brace's e.g. " { } ", 
    
        We can Decide what to do, with the "ExceptionType name",
        
        Weather we want to ...."Log/Lock/Look"....that "Exception", 
        Weather we want to "Re-throw" that "Exception", 
        Weather we want to "emmbed" some "Error" "Code" or get an "Error" code out of it, 
        And Convert that "Exception" into a "Custom Code", 
    
        But "Catch Block" will be able to "catch" that "ArithmeticException", 
    
        Similary we can specify as many as "ExceptionTypes" to be called as we want, 
        and keep adding more and more "catch blocks", 
        e.g. 
        "
    
            try
              {
    
              }
              catch(ExceptionType name)
              {
    
              }
              catch(ExceptionType name)
              { 
    
              }
        ", 
        
        Remember that "catch block" work in a sequential fashion, 
    
        So, if an "Exception" occurs here..
        e.g. 
        "
            try 
                {
                    code...// if an "Excetion" occured here...
                } 
        ",
    
        It's will first go to this particular block, to match the "ExceptionType", 
        if it's Didn't Matched, 
    
        then only it's will Move to the "Second ExceptionType Type",
        e.g.
        " 
            catch ( ExceptionType name )
                {
        
                }
        ", 
    
        If it's did "Matched" the First Type, 
        It's Not going to Excecute the "Second ExceptionType", 
    
        so, that is how the "try catch block" work, 
    
        We can see the "Example" here... 
        e.g. 
        "   
            try
                {
    
                }
                catch(IndexOutOfBoundException  e)
                    {
                        System.err.println("IndexOutOfBoundException: " + e.getMessage());
                    }
                catch(IOException e)
                    {
                        System.err.println("Cought IOException " + e.getMessage());
                    }
        ", 
    
        that if the "Code" here..
        is "throwing" and "IndexOutOfBound" ExceptionType, 
        that is going to called here.. 
        e.g. 
            " System.err.println("Index Out Of Bound Exception " + e.getMessage()); ",
        and we are just printing the "IndexOutOfBound" Message, e.g. " e.getMessage() ", 
        
        If it's "throwing" an "IOException", 
        we can do this
        e.g. 
        " 
            catch(IOException)
                {
                    System.err.println("Cought IOException" + e.getMessage());
                }
        ", 
    
        So, We can keep adding "Different Checked and Unchecked Exceptions" in the "catch block", 
    
        We, can also, "catch" More Than One Type of "Exception" With One "Exception Handler", 
        so rather than writting these "Multiply Catch Blocks" indivisually 
        e.g. 
        " 
           catch(ExceptionType name)
              {
    
              }
          catch(ExceptionType name)
              {
    
              }
        ", 
    
        
    
        We can combine These "Exceptions" together e.g. " IndexOutOfBoundException e, and IOException e ", 
        If our Logic of Processing e.g. " System.err.print("" + e.getMessage()); "
        Both of These Exceptions e.g. "IndexOutOfBoundException and IOException",
        is the Same, 
    
        Remember If the Logic of Proccesing these "Two" "Exceptions" is the Same,
        
        Logic - Means whats'ever we write in the "curly braces", 
        e.g.
        " 
            System.err.println("IndexOutOfBoundExcetion "+ e.getMessage());
        ", 
    
        If the Two Exceptions is going to the Same For Both of these Exceptions, 
        then why bother write "Two catch blocks", 
    
        Just write one "catch block" like this.. 
        e.g. 
        " 
            catch(IOException | SQLException ex)
                {
                    logger.log(ex);
                    throw ex; 
                } 
        ", 
    
        We use the " | " Pipe Operator to Separate "Different Types of Exception", 
        and write the "Common Code" which is going to be applied,  
        e.g. 
        "
            logger.log(ex)
            throw ex; 
        ", 
        If our "try block" is going to throw an IOException and SQLException, 
        So, that depends upon us, 
    
        That the Second Piece, 
    
        The Third Piece of the "try block" is the "finally block",
    
        "The Finally Block", 
    
        Remember this is "finally" not "final", 
        
        The "finally block" is used Together with a "try catch block", 
        When we want to "Perfom Some Clean-Up Operations",
        
        Imagine we are "Openning Up A File Handler", 
    
        in the "try block",
    
        we doing something with it,
    
        and then we want to just close the "File Handler", 
    
        irespective of the Fact if there was an "Exception" or in the "try block" or Not, 
        Because even if there was an "Exception", 
        The "File Handler Resouces" is going to "Remain Open" and is going to "Consume Memory" on our "Application",
        We don't want to do that... 
        
        Similary if We "Open A Database Connection" inside our "try block", 
        irespective of the Fact,of what's heppen's on the "try block", 
        We always would want to "close The Database Connection", 
    
        and we can 'write' that "Closing Code" in the "finally block", 
    
        That the purpose of the "finally block", 
        that we can 'write' the Code inside the "finally block", 
        which is suppose to be always Executed, irespective of the fact, wheather the "Exception" has Occured,
        or Doesn't Occured, 
        
        So, we have build a good understanding of "What's is a "try catch block" and what's is a "finally block",
        
        Now if we Just Put on Together, 
        This is How is going to look like,
        e.g. 
        " 
            
            public void writeList()
            {
                PrintWriter out = null;
    
                try
                    {
                        System.out.println("Entering"  +  " try statement);
    
                        out = new PrintWriter(new FileWriter("OutFile.txt");
                        
                        for(int i = 0; i < SIZE; i++)
                        {
                            out.println("Value at: " + i + " = " + list.get(i));
                        }
                    }
                    catch(IndexOutOfBoundException e)
                    {
                        System.err.println("Caught IndexOutOfBoundException " + e.getMessage());
                    }
                    catch(IOException)
                    {
                        System.err.println("Caught IOException "+ e.getMessage());
                    }
                    finally
                    {
                        if(out != null)
                        {
                            System.out.println("Closing PirntWriter");
                            out.close();    
                        }
                        else
                        {
                            System.out.println("PrinterWriter not open");
                        }
                    }   
            }
            ", 
    
            That we write the "try block", 
            as we do something inside the "try block", 
            e.g. 
            " 
            try 
                {
                     System.out.println("Entering"  +  " try statement);
    
                     out = new PrintWriter(new FileWriter("OutFile.txt");
                        
                     for(int i = 0; i < SIZE; i++)
                     {
                        out.println("Value at: " + i + " = " + list.get(i));
                     }
                }
            ", 
    
            Then we Write the "catch blocks", 
            e.g. 
            "
                 catch(IndexOutOfBoundException e)
                    {
                        System.err.println("Caught IndexOutOfBoundException " + e.getMessage());
                    }
                catch(IOException)
                    {
                        System.err.println("Caught IOException "+ e.getMessage());
                    }
            ",
    
            After that we write a "finally block", 
            e.g.
            "
                finally
                    {
                        if(out != null)
                        {
                            System.out.println("Closing PirntWriter");
                            out.close();    
                        }
                        else
                        {
                            System.out.println("PrinterWriter not open");
                        }
                    } 
            ", 
    
            We can write the "finally block" without a "catch block" as well
            e.g. 
            "
                try
                    {
                        
                    }
                finally
                    {
                
                    }
            ", 
        
            Remember that, if we "Do Not Have Exception To Catch", 
            But we have Some Resources to Close, or "Free-up" after executing the "try block", 
            
            We can skip the "catch block" and just write "try finally", that is also possible, 
    
            Let's switch to the "IDE" and let's have a look at some Example,
    
            So, we have a "writeHeper" Class,
            e.g. 
            " 
            public class writeHelper
            {
            
            }   
            ", 
    
            which is having a "Method" called "writeList"
            e.g. 
            " 
                public void writeList()
            ", 
    
            We have a "try block" here.. 
            e.g. 
            "
                try 
                {
                    
                }
            ", 
    
            And "try block", is basically "Initializing" the "ArrayList", 
            e.g. 
            "
                ArrayList<Integer> list = new ArrayList<>(10);
            ",
    
            And we are adding Item to the ArrayList, 
            e.g.
            " 
                list.add(10);
            ",
    
            and then we are Accessing list dot get 1, 
            e.g. 
            " 
                Integer a = list.get(1);
            ",
    
            Remember when we addded this particular value, e.g. " list.add(1); ",
            Let's make it 10, to make for understandable, 
            e.g. 
            " 
                list.add(10);
            ", 
    
            We added 10 to this particular list, 
            this goes to the "Index 0 Position", 
            e.g. 
            "
                Index[0], Index[1], Index[2]
    
                 Element 1  Element 2    Element 3
            ", 
    
            and Here We are trying to "Access 1 Position", Which does Not have anything, 
            e.g. 
            "
                Integer a = list.get(1);
            ", 
    
            So, in such Case, Might "throw" an Errror, Because the is Nothing at "list.get(1)", 
    
            So, this is my "Method"
            e.g. 
            " 
                public void writeList()
                {
                
                }
            ", 
    
           Well we put a "try block code" 
           e.g. 
           " 
                public void writeList()
                {
                    ArrayList<Integer> list = new ArrayList<>(10);
                    list.add(10);
                    
                    System.out.println("Entering" + " try statement");
    
                    Integer a = list.get(1);
                    System.out.println("Accessing the First Element : " + a);
                     
                }
            ", 
    
            Because we don't want to end up in a position, where we get an "Index" Out Of Bounds Exceptions"
            e.g. " IndexOutOfBoundsException ", 
            "IndexOutOfBoundsException" comes if we are trying to "Access" an "Index" which is "Illegal", 
            which is "Deos Not Having Any Value", 
            
            So, we are putting a "catch block", 
            We are "catching" an "IndexOuutOfBoundsException" that is assing with a variable name, 
            e.g. 
            "
                catch(IndexOutOfBoundsException e)
                    {   
                        System.out.println("Caught IndexOutOfBoundsException :" + e.getMessage());
                    }   
            ", 
            
            And just printing the "Message" of the "Exception", 
            e.g.
            " 
                System.out.println("Caught IndexOutOfBoundsException :" + e.getMessage());
            ", 
    
            And than just for simplicity we are showing a "finally block" as well, 
    
            Although we don't have any resource to close here.. 
            But is this showing us, How it's will like in the "Code", 
            e.g.
            " 
                finally
                {
                    System.out.println("This will always be Executed");
                }   
            ", 
    
            This is just showing us, that we are printing a SysOut here..
            e.g. 
            " 
                System.out.println("This will always be printed");
            ", 
    
            This is Whats the Method is. 
    
            And if we Go to the "Main Class" 
            
            The "TryCatchDemo" Class, 
            e.g. 
            "
                public class TryCatchDemo
                {
    
                }
            ", 
            
            we write a "public static void main method" since we are on the main Class to Run the Code, 
            e.g. 
            "
                pubblic static void main(String[] args)
                {
                    
                }
            ",
                    
            We are creating an "Object" of  the "WriteHelper" Class, 
            e.g.
            " 
                WriterHelper helper = new WriterHelper();   
            ", 
    
            And Calling the "writeList()" method, which we just worked through, 
    
            Let's Run this program and see what's heppans, 
            e.g.
            "
            Result: 
    
            Entering try statement
            Caught IndexOutOfBoundsException: Index 1 out of bounds for lenght 1
            This will always be executed
    
            ", 
    
            First we get the this Statement saying,
    
            "Entering try statement"
            
            so, if we go here..to the "WriterHelper Class" and call this Method, 
            Excecution goes inside the "try block"  and we get this "sysout" which say's, 
            "Entering try statement", 
    
            And we try to Access the Second Element in the ArrayList list, 
            Because the position is one, 
            e.g. 
            "
                Integer a = list.get(1);
            ", 
            This is going to "Index 0" and we are trying to "Access Index 1",
            there is "Nothing in "Index 1", 
            so, we get an "Error" saying "Caught IndexOutOfBoundsException: Index 1 out of bounds for lenght 1", 
            Because the "Total Lenght" Currently is 1, 
            Becuause the is 1 Element, 
            and that 1 Element is sitting at Zero, and Not 1, 
    
            So, we get the "Exception" which is the "IndexOutOfBoundsException", 
            but the "IndexOutOfBoundsException" is "Caught" by our "catch block", 
            
            and this "System.err.printlln("Caught IndexOutOfBoundsException " + e.getMessage());"
            is get printed, 
            
            and we get this particular line 
            e.g. 
                " Caught IndexOutOfBoundsException: Index 1 out of bounds for lenght 1 ", 
            
            And then irespactive of the Fact, 
            weather the "Exception" occured or Not, 
            
            My "finally block" always get "Executed" 
            e.g.
            " 
                fianlly
                {
                    System.out.println("This will always be printed");
                }
            ", 
    
            and let's change get the index of 1 to get the index of 0 and see, 
            e.g. 
            "
                Integer a = list.get(0);
            ",
    
            and Run the Code on Main Class, 
    
            Result: 
    
            Entering try statement
            Accessing the First Element is : 10
            This will always be Executed
    
    
            Now we can also "Nest" Different "try blocks" if we want to, 
            
            Let's look at an Example, where we have "Multiple "try blocks", 
            e.g. 
            " 
            public class NestedTryCatch
            {
                public static void main(String[] args)
                {
                    try     //"try block 1" 
                    {
                        try     //"try block 2"
                        {
                            try     //"try block 3"
                            {
                                int[] arr = {1,2,3,4};
                            
                                System.out.println(arr[10]);
                            }
                            catch(IndexOutOfBoundsException e)
                            {
                                System.out.println("The Index is Out of Bounds Exception in Block 3");
                                throw e;
                            }
                        }
                        catch(IndexOutOfBoundsException e)
                        {
                            System.out.println("The Index is Out Of Bounds Exception in Block 2");
                            throw e
                        }
                    }
                    catch(IndexOufOfBoundsException e)
                    {
                        System.err.println("The Index is Out Of Bounds in Exception in Block 1");
                    }   
                }
//                finally
//                {
//                    System.out.println("This will always be executed");
//                }
            }
            
            ",
    
            So, we can a "try block 1" within a "try block 2" within a "try block 3" and we can go as deep as we want,
            But Remember the More "Invitations" the More  Hierachy we create, 
            The Program is going to get More and More Complex, 
            So, we must always Remember to have that kind of trade of.. 
    
            So, we wrote "Multiple Try Blocks", 
            e.g. 
            "
                try{ //block 1
                   try{ //block 2
                     try{ //block3
            ",
    
            We Initialized and "Array"
            e.g.
            "
                int[] arr = {1,2,3.4};
            ", 
    
            We are printing Array 10,
            e.g. 
            " 
                System.out.println(arr[10]);
    `       ",
    
            Array 10 obviausly is does not exit, because this "Array" has just 4 elements,
            So, this is about to "throw" an "IndexOutOfBoundsException", 
            
            And we are "catching" the "Ecxception", "Immediately" in the "catch block", ..... the "Exception" 
            e.g.
            "
                catch(IndexOutOfBoundsException e)
            ", 
            
            Printing a sysOut, 
            e.g. 
            " 
                System.out.println("ArrayIndexOutOfBoundsException in block 3");
            ", 
    
            And just to "Re-Throwing" an "Exception", 
            We can also use the "Re-Throwing" the "Exception" by using the "throw" key word, 
    
            Remember this "throw",
            it's Different from the "throws" Key Word,
            which comes in a method signature, e.g. " public static void main(String[] args) throws IOException, ", 
    
            This is just to "throw" any "Exception" from our Code, 
            So, this is "ArrayIndexOuOfBoundsException" for this "try block 3", 
            e.g.
            "
                try     //"try block 3"
                   {
                      int[] arr = {1,2,3,4};
                            
                      System.out.println(arr[10]);
                   }
                   catch(IndexOutOfBoundsException e)
                   {
                      System.out.println("The Index is Out of Bounds Exception in Block 3");
                      throw e;
                    }
            ",
    
            
            And Then we had another "ArrayIndexOutOfBoundsException" for this "try block 2", 
            e.g
            "
                try     //"try block 2"
                  {
                        
                  }
                  catch(IndexOutOfBoundsException e)
                  {
                        System.out.println("ArrayIndexOutOfBounds Exception in block 2");
                        throw e;
                  }
            ", 
    
            Then we had Another "try catch block" for the "block 1 try block", 
              e.g
            "
                try     //"try block 1"
                  {
                        
                  }
                  catch(IndexOutOfBoundsException e)
                  {
                        System.out.println("ArrayIndexOutOfBounds Exception in block 1");
                  }
            ", 
    
            so, we can see it's getting a little bit complicated, where we had "Multiple Hierachies", 
            But we can do that...
            
            Now Let's Run This..
    
            Result:
            "
    
            ArrayIndexOutOfBounds Exception in block 3
            ArrayIndexOutOfBounds Exception in block 2
            ArrayIndexOutOfBoundsException in block 1   //"ArrayIndexOutOfBoundsException" is link 
    
            ",
            
            so, at First we get this particular line, which say's:
            ArrayIndexOutOfBounds Exception in block 3
            
            What's happens here is that..
            this line e.g. " System.out.println(arr[10]); ", get Executed,
    
            And its "throws" an "Array" in the "IndexOutOfBoundsException" 
            e.g. 
            "
                throws e;
            ", 
    
            And "ArrayIndexOutOfBoundsException" is caught, 
            which was generated from this line, e.g. " System.out.println(arr[10]); ",
           
            And we go inside the "catch block", 
            we execute the sysOut e.g. " System.err.println("The Index is Out of Bounds Exception in Block 3"); ", 
            
            And then we "re-throw" the "Exception", 
            e.g. " throws e; ", 
    
            If we "re-throw", the "Exception" goes to the "Enclosing Try Block",
            
            The "Enclosing Try Block" is this one... 
            e.g. 
            " 
               try   //"try block 2"
                 {
                        
                 }
                 catch(IndexOutOfBoundsException e)
                 {
                    System.out.println("ArrayIndexOutOfBounds Exception in block 2");
                 }
            ", 
    
            There was an "Exception" 're-throw' from this 
            e.g.
            "
                 try     //"try block 3"
                    {
                        int[] arr = {1,2,3,4};
                            
                        System.out.println(arr[10]);
                    }
                    catch(IndexOutOfBoundsException e)
                    {
                        System.out.println("The Index is Out of Bounds Exception in Block 3");
                        throw e; 
                    }
            ", 
    
            And Now it's has gone into this "try block", 
            e.g. 
            " 
                try     //"try block 2"
                  {
                    try     //"try block 3"
                       {
                            int[] arr = {1,2,3,4};
                            
                            System.out.println(arr[10]);
                        }
                        catch(IndexOutOfBoundsException e)
                        {
                            System.out.println("The Index is Out of Bounds Exception in Block 3");
                            throw e;
                        }
                   }
                   catch(IndexOutOfBoundsException e)
                   {
                        System.out.println("The Index is Out Of Bounds Exception in Block 2");
                        throw e;
                   }
            ", 
    
            And Now this "try block 2" 
            will try to see, If it's can "catch" this "ArrayIndexOutOfBoundsException", 
            
            Yes, we can "catch" it, 
            so, the block 2, has again the "catch block" which catches "IndexOutOfBounds", 
            and it's printing the sysOut here..
            which say's " System.out.println("The Index is Out Of Bounds Exception in Block 2"); ", 
            
            and it's again "re-throw" the "Exception", 
            and if we "re-throw" the "Exception", so Now the "block 2" is "re-throwing" the "Exception", 
            so, Now this "Whole Code of Block 2" is "throwing" the "Exception" 
            e.g. 
            " 
                try     //"try block 2"
                  {
                    try     //"try block 3"
                        {
                            int[] arr = {1,2,3,4};  
                            System.out.println(arr[10]);
                        }
                        catch(IndexOutOfBoundsException e)
                        {
                            System.out.println("The Index is Out of Bounds Exception in Block 3");
                            throw e;
                        }
                catch(IndexOutOfBoundsException e)
                {
                    System.out.println("The Index is Out Of Bounds Exception in Block 2");
                    throw e;
                }
            ", 
    
            If this "block 2" is "re-throwing" an "Exception", 
            it's goes to "block 1", 
            
            Just going one Hierachy Up, 
            And then it's see's if it's can "Handle" the "Exception" in the "Catch Block", 
            of this "block 1", 
            e.g. 
            " 
              try     //"try block 1" 
                {
                    try     //"try block 2"
                        {
                            try     //"try block 3"
                            {
                                int[] arr = {1,2,3,4};
                            
                                System.out.println(arr[10]);
                            }
                            catch(IndexOutOfBoundsException e)
                            {
                                System.out.println("The Index is Out of Bounds Exception in Block 3");
                                throw e;
                            }
                        }
                        catch(IndexOutOfBoundsException e)
                        {
                            System.out.println("The Index is Out Of Bounds Exception in Block 2");
                            throw e
                        }
                    }
                    catch(IndexOufOfBoundsException e)
                    {
                        System.err.println("The Index is Out Of Bounds in Exception in Block 1");
                    }   
                }
            ",  
    
            And Yes, also "try catch block 1" also held an "Exception" which say's, 
            "ArrayIndexOutOfBoundsException e4",
            
            And here we just had a sysOut, e.g. " System.out.println("The Index is Out Of Bounds Exception in Block 1"); ",
            
            Yes we do get this particular exception, which is printed,
    
            And this is where "Exception" just stops, going propergated, 
            Because we are Not "throwing" from this particular catch block, 
            so, that where the Exception Ends, 
                
            Th reason we see a "Hyperlink" here on ArrayIndexOutOfBoundsException in block 1
            "ArrayIndexOutOfBoundsException" is a hyperlink, 
    
            It's because the text which we printed  here .. "ArrayIndexOutOfBoundsException in block 1",     
      
     */
}
