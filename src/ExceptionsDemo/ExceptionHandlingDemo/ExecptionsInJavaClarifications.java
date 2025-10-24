/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ExceptionsDemo.ExceptionHandlingDemo;

/**
 *
 * @author pc
 */
public class ExecptionsInJavaClarifications {
    /*
        "Execption"s in Java, 
    
        Let's First understand what's are the "Exceptions" and why do we actually need this Concepts, 
        The Simple Reason for Having a "Exceptions" Existance, is that "Developers Make Mistake", 
    
        (We do create "Bugs" and "Errors" by writting the "Code",)
        
        it's Natural, it's always happen that when'ever we write "Code", 
        we might miss out some condition or the other, which create a "Bug in the "Application",
        which create a effect in the "Application"  
    
        and then the "Testing Team" 
        Find That Effect Error And Then Fix That Effect Error", 
        And that How The " a '....'s of Development Life Cycle Works", 
    
        so, to handle those  kind of "Execptions" and "Error",
        any Programming Language Provides thier own Framework, 
        to Support the Developer in Spotting Those Errors and Fixing Those Errors or Handle Those Errors, 
    
        And java also proovides it's own "Exeption FrameWork", 
    
        so, what's we see here, a snap shot of the "Exception Frame Work of Java", 
        e.g.
        "
    
                                        Throwable
    
               
                Exceptions                                      Errors
                
                IO-Exceptions                                   JVM Error
                SQL-Exceptions                                  Memory
                ClassNotFound                                   Framework
    
                    Run-Time
                        
                        Arthmetic
                        NumberFormat
                    
        ",
    
        and we see it's has a long "Hierchy" of Different Classes here,
        This is also "Inhertance Hierachy" just to give us contects, 
        
        And the Whole "Exception Frame Work Hierachy", 
    
        Start with the Class "Throwable",
        so, "Throwable" is the "Class", 
        which is the "Root" of the "Parant/Base//Superclass Class", of "Handling All Types Of Exceptions and Errors",
        and that where the next ....differatiation... comes, 
        
        "Exceptions"              AND             "Errors" 
        
        Java Create These Two "Things" Differently, 
    
        And we will go in details on, What's is an "Exception" and What's is an "Error", 
    
        But's Let's first understand the "Hierachy" futher.. 
    
        The "Throwable" Class - Which can Handle All Types Of Exceptions and Errors, 
        
        Under the "Exception" Hierachy, 
        
        we see some "Exceptions" Like, "IO Exception"
    
        "IO Exception"
        which something comes when something goes wrong in the File Writting or File Reading,
        or the File Handling Operations", 
    
        "SQL Exception" 
        which comes when'ever we talking to a Database, 
        Writting SQL Queries and something goes wrong, 
    
        "ClassNotFound Exception"
        which comes when the "Class" is Not Found in the "Run-Time", 
        in the "Run-Time", 
        or at the "Time" when the "Class" is Being Loaded in the JVM, 
    
        And then  we have also "Run-Time Exception",
        which are the "Arthimetic", and "NumberFormat", 
        and they lot's, lot's more of these Types of "Run-Time Exceptions"
    
        On the Right-Hand-Side, we have the "Error" Type 
        
        And then we have some "Errors" Type like, 
        
        "JVM Error" - , 
    
        "Memory Error" - ,
    
        "Framework Error" - , 
    
        So Now coming into a ...Differetiation... "Exception and Error", 
        
        "Exception" 
        Is a Type of a "Problem which can be recovered in a Program, 
    
        From which the Program can be Recovered, 
        which the Developers Should Handle, 
    
        so, "Exception" of a Type Where The Developers is at..., 
        
        The Developers is Responsible to Make Sure That One of This Exceptions are called in the "Program", 
        and if these "Exceptions" are called in the "Program", 
        then the Developer has the Responsibility to handle these "Exceptions" properly,  
        
        We will look at the Examples,
        of How the Developers can Handle These "Exceptions", 
    
        On The-Right-Hand-Side, 
        
        Is the "Error" Type
    
        where the Developers does not have any control, 
    
        "JVM Error" - we cannot do anything if the "JVM" has an "Error", 
        
        "Memory Error" - Or if the "Underline Memory" of the Computer or the "JVM Memory Gets an Error",
    
        or 
    
        "Framework" or the whole "Framework" of the java it'self library, or it'self as an "Error", 
    
        We Can't Do Anything About That...
    
        And those are kind of problems which goes into the category of "Error", 
    
        That why Java Created These Two Categories, 
    
        Exceptions -  Are the Responsibility of the Developers, 
        
        Error - Are Not the Responsibility of the Developers, and infact developers cannot do anything if this happens, 
    
        so, This was a Quick Tool, to us, on What's Kind of the Exception Framework is Present in Java, 
        
        "We must Read about this Framework in detail in the java docs as well, 
        
        But just to Extend this understanding futher, 
        we will have a look at some examples of the "Exceptions" and how does it works/occur?, 
    
        so, we will look at the Banch of Classe's to show different types of "Exceptions", 
    
        so, let's go through the first class which is named as "SimpleExceptionDemo", 
        
        Its  has a "Main Method",
        e.g. 
        " 
            public static void main(String[] args)
            {
                //divide by zero
                int data = 100/0; 
                System.out.println(data);
            }
        ", 
    
        its has a Integer Data Type/ int Type,
        The Variable name is "data"
        
        And  what's we are doing here
        We are dividing 100 by 0 e.g. " 100/0 ", 
        so, if we see this carefully, we know that this is going to Result in an "Infinit Value",
        we Cannot Divide any Number by Zero, 
        and java also t.... doing the same because it's doesn't make sense to divide any thing by zero, 
        so if we run this particular line, if we excecute this particular line,
        e.g.
        "
            int data = 100/0; //divide by zero 
        ", 
        
        This is going to "throws" "Run-Time Exception", 
        and these are the "Run-Time Exception"
        e.g. 
        " 
    
            Run-Time
                
                Arthmetic 
                
                NumberFormat 
        ", 
    
        so, let's run this Program,
        
        There we go 
    Result: 
    
            "Exception in thread "main" java.lang.ArthmeticException: / by zero 
                    at in io.github.vikeshpandey.exceptions.SimpleExceptionDemo.main(SimpleExceptionDemo.java: 6)
    
    We get an Exception which say's "Exception in thread "main", 
    e.g. 
    "
        main is the main method
        e.g.
        "
         public static void main(String[] args)
            {
                //divide by zero
                int data = 100/0; 
                System.out.println(data);
            }
        "
    ", 
    
    with the "Exception" type, which say's java.lang.ArthmeticException: / by zero
    and this is the Exception type,  
    
    and it's also gives us a line number, where the "Exceptions" happens, 
    e.g. "(SimpleExceptionDemo.java: 6)", 
            if we Click on this, it's directly take you to the exact line, at which the "Exception" happens, 
    
    We see Now, this helps a "Developer" a lot's, 
    
    This information which is printed here....
    e.g. 
    " 
        "Exception in thread "main" java.lang.ArthmeticException: / by zero 
                at in io.github.vikeshpandey.exceptions.SimpleExceptionDemo.main(SimpleExceptionDemo.java: 6)
    ", 
    
    This is information is called "Star-Threads", 
    and we can look at the "Star-Threads" and go to the Last Line 
    and this would be the line from where the "Exception" actually originated, 
    if we Click on that "Particular Line, it's will take us exactly at the place, where the "Exception" might occureed,
    
    And we can look at the Line, Fix The Code 
    And Re-Rurn the Program, to see if the "Exception" is gone, 
    
    That why we say "Developers" Has to "Handle This "Exception",   
    Now as Far as this "Handling Exception is Concents", 
    
    We are going to cover that in the next session...
    
    But in this Particular Session, we just going to focus on types of "Exceptions", 
    and how they occur, 
    
    This was an Example of an "Artimetic Exception" 
    where we are trying to divide something by zero, 
    
    Let's Take Another Example, 
    
    So, here we are creating a String "a", the String is null, 
    e.g. 
    "
        String a = null; 
    "
    The String is "null", and "null" means nothing, it's a "void" refference, 
    it's has Nothing in it, 
    
    And Now if we try to do some "Operation" on this "Particular String", 
    e.g. " System.out.println(a.chartAt(0)); ", 
    "
        (a.charAt(0)); 
    ", 
    
    so, Remember "a" is "null", 
    and when'ever we are trying to operate something on a "null" Objects, 
    java is going to "throw" an "Exception", 
    because we can't operate on "null" because means Nothing/Empty, 
    it's a dummy thing, 
    
    so, we cannot do anything on this particular "null" refference, 
    
    and if we Run this program, we get an "Exception" it's say's "NullPointerException" "java.NullPointerException"
    and it's will give us the exact same reason: Cannot Invoke "String.charAt(int)" becuase "a" is null
    "a." This is a String Type,
    "charAt(0);" e.g. "charAt(int);" .e.g " int = 0 ",
    becuase "a" is "null", 
    so, it's will give us the Exact Same Reason, as to why this Program Faild, 
    
    And then again if we "Click" on this particular line" e.g. " (SimpleExceptionDemo.java: 6) ", 
    it's will take us to the exact line where the problem is, 
    and then we can fix the problem, 
    
    Maybe we need to initialize the String properly, 
    to make sure that this error is resolved, 
    
    So, this are on the "Run-Time" Exceptions, which the developer has to take care,
    which a developer has to fix, to make sure that the program runs smoothly, 
    
    if they don't handle it, the program is going to fail, 
    and the problem will actually forced them to fix, because the Program will not Run, 
    unless we fix those "Exceptions",
    
    Now this are the examples of the "Run-Time" "Exceptions", 
    
    We can also create these kind of "Exceptions" 
    which are Called "Checked Exceptions" 
    
    Run-Time - Exceptions are also called "Unchecked Exceptions", 
    
    We might here this tone as well, 
    some people use thier term "Run-Time" Exception, instead of "Unchecked Exception", 
    and used both of them "Interchangeble", 
    
    so, "Run-Time" Exceptions are also called "Checked Exceptions", 
    
    These Exceptions e.g. " IO Exception, SQL Exceptions and ClassNotFound Exception are called "Checked Exceptions",
    
    Why do we calling checked the "Checked Exceptions", 
    It's because these "Exceptions" are something which we do not have to explicitly specifying the problem,
    
    so, in this Program we do not have explicitly specfying this particular, 
    e.g. " String a = null: " 
    becuase we don't know the Line of Code is going to Result into a NullPointerException or Not, 
    
    But These "Exceptions" are something which java will force us to "Handle", 
    
    Let's look at the example of this.. 
    
    so, we created one more "Class" which is named as "CheckedExceptionDemo"
    e.g.
    " 
        public class CheckedExceptionDemo
        {
            public static void main(String[] args)
            {
                FileReader file = new FileReader("C:\\test\a.txt");
                BufferReader fileInput = new BufferReader(file);
    
                //Print the first 3 Lines of the file ("C:\\test\a.txt")
                for(int counter = 0; counter < 3; counter++)
                {
                    System.out.println(fileInput.readLine());
                }
            
                fileInput.Close();  
                //throw new MyException()
            }
           
        }
    ", 
    
    and we are doing some file Operation basically, 
    
    "Reading" a File 
    "Writting" a File
    
    And we are using some "Classes" of Java named as "FileReader", 
    
    and some Methods like e.g. " readLine(); ",
    and " Close(); " Method, 
    
    And if we see the moment we are trying to "Read a File", 
    e.g. " FileReader file = new FileReader("C:\\test\a.txt"); ", 
    this line has a "Red" Maker Compilation Error, 
    
    if we scroll over it, it's say's "Unhandlenged exception type FileNotFound Exception:, 
    so, java is forcing us to "Handle" this particular "Exception", 
    becuase FileNotFound is a "Checked Exception",
    
    so, if our Expression or Line of Code, is throwing a "Checked Exception", 
    java will force us to do something about it, 
    it's will not "Compile The Code", 
    until we either "Handle" this Exception Or We can always "re-throw" this "Exception", 
    
    How do we "Handle" this, is something we will cover in the next session...
    
    But we always "re-throw" this "Exception", 
    but we have to do something about it, we cannot just skip it, 
    
    so, What's we can do, 
    if we don't want to "Handle" this, I will pass on the Responsibility of "Handling" this "Exception",
    to the calling program, 
    e.g. 
    " 
        public static void main(String[] args) throws FileNotFoundException 
    ", 
    
    so, who ever is calling this "Main Method" has the Responsibility to "Handle" the "FileNotFoundException", 
    because we have just "throws" it, we have just passed it on.
    we just passed our Responsibility to the collegue, 
    
    And we can do a similar thing as well,
    e.g. " System.out.println(fileInput.readLine()); " // this line it's has a red line,
    if we click the yellow ballon we can see it's say's " Unhandled type IOException ", 
    and we Remember "IOException", 
    it's here.. and it's a "Checked" Exception,
    e.g. 
    "
                            Throwable 
    
       
        Exception
    
        OI-Exception 
    
    ", 
    
    so, we can do one more "throws", "IOException" 
    e.g. 
    " 
        public viod main(String[] args) throws FileNotFoundException, IOException
    ", 
    
    so, now again who'ever is calling the "Main Method", 
    has the Responsibility of "Handling" the "FileNotFound, IOException", 
    we can also "Handling" like we said, we can just Add "throws" clause to the "Method Signature", 
    and then the caller has the Responsibility to Fix or "Handle" the "Exception", 
        
    so, this How the "Checked Exceptions Work", 
    
    Remember in the "Unchecked Exception" the "Run-Time" 
    e.g. 
    "
        public class SimpleExceptionDemo
        {
            public static void main(String[] args)
            {
                int data = 100/0;
                System.out.println(data);
    
                String a = null;
                System.out.println(a.charAt(0));
            }
        }
    ", 
    
    we can see that these Two Lines e.g. " int data = 100/0; " and " String a = null ", do "throws" "Exceptions", 
    But There is NO "Force" way by java, to tell us that we have to fix, 
    becuase java doesn't care "Unchecked Exception" at the Compile-Time, 
    it's will only "Encounter" those "Exceptions at The Run-Time", 
    That why they are called the "Run-Time Exceptions", 
    
    Checked Exceptions are Compile-Time Exceptions, 
    and we have to Fix them, or "Handle" or Throw right at the Time of Compiling the Code,
    
    so, that was about the Checked Exception 
    
    Now there is a Possibility that we can create our own Exception, if we want to.
    
    So, for that we have just created a very simple class here.. 
    called MyException, 
    
    and the way we create our own Custom Exception is by just "Extending" our Class with "extends" "Exception Class"
    e.g.
    " 
        class MyException extends Exception 
    ", 
    
    we just write this "extends Exception" 

    and we can write a "Defualt Constructor" 
    e.g. 
    "
    class MyException extends Exception 
    {
        //Default Constructor 
        MyException()
        {   
            
        }
    
        or 
        
        //Parametrized constructor 
        MyException(String[] str) 
        {
            super(str);
        }
    }
    ", 
    
    we can write which ever makes sense for us, it's going to a "Default Constructor" or "Parametrized Constructor", 
    
    and this is our "Exception" Class that is ready to use,  
    
    and we can just "Invoke" this "Exception" explicitly, 
    Remember when'ever we are creating these "Custom Exception", 
    it's is by "Defualt To Checked Exception", 
    
    so, our Program Has To "Handle" It, 
    
    For example if we go back to this particular class,
    e.g. 
    " 
        public class CheckedExceptionDemo
        {
            public static void main(String[] args)
            {
                 FileReader file = new FileReader("C:\\test\a.txt");
                BufferReader fileInput = new BufferReader(file);
    
                //Print the first 3 Lines of the file ("C:\\test\a.txt")
                for(int counter = 0; counter < 3; counter++)
                {
                    System.out.println(fileInput.readLine());
                }
            
                fileInput.Close();  
                //throw new MyException()
            }
           
        }
    ", 
   
    and if we do this 
    e.g.
    " 
        public class CheckedExceptionDemo
        {
            public static void main(String[] args)
            {
                throw new MyException()
            }
        }
    ", 
    
    and If I say "throw new MyException()", These are "Checked Exception by Default" 
    "MyException" was my "Class" 
    e.g. 
    " 
        class MyException extends Exception 
        {
            //Default Constructor 
            MyException()
            {   
            
            }
    
            or 
        
            //Parametrized constructor 
            MyException(String[] str) 
            {
                super(str);
            }
        }
    ", 
    so, explicictly throwing an "Exception" which was "MyException" my Cutom Exception, 
    and again we get the "Error, 
    e.g. 
        "throw new MyException();" //this has a Red line 
    
    if we Hover'over it, it's say's "Unhandled the Exception type "MyException", 
    
    We have to "Handle" this "MyException" or we can just "throws" this "MyException"
    e.g.
    " 
        public class CheckedExceptionDemo throws MyException 
        {
            throws new MyException();
        }
    ", 
    To Let's the caller of the "Main Method" Handle it,
    so, this also works, 
    
    so, Basically Builds an Understanding that broudly there are three/3 different types of Exceptions which we work with,  
    
    The First Exception 
    
    Is a "Run-Time" Exception 
    
    which is also called "Unchecked Exception" 
    which happens because of Developers Mistakesing the "Program", 
    
    e.g. 
    " 
        public class SimpleExceptionDemo
        {
            public static void main(String[] args)
            {
                int data = 100/0;
                System.out.println(data);
    
                String a = null;
                System.out.println(a.charAt(0));
            }
        }
    
    Result: 
    
        Exception in thread "main" java.lang.ArthmeticException: / by zero 
                at in io.github.vikeshpandey.exceptions.SimpleExceptionDemo.main(SimpleExceptionDemo.java: 6)
    
        Exception in thread "main" java.NullPointerException: becuase a is null
               at in io.github.vikeshpandey.exceptions.SimpleExceptionDemo.main(SimpleExceptionDemo.java: 9) 
    ",
    Like this one, 
    
    Then There is a "Checked Exception", 
    
    Which Developer Might Not Be Responsibly, for Creating the "Exception", 
    But Developers Has  To Handle It.
    e.g.
    "
        public class CheckedExceptionDemo throws MyException 
        {
            throws new MyException();
        }
    ",  
    
    and there are some Classe's in java, 
    which "throws" those "Checked Exceptions" Like FileNotFoundException, IOException,
    when'ever we are working with File Handling Operations, 
    java will force us to "Handle Those Checked Exceptions", or "Re-throws" those "Checked Exceptions", 
    using the "throws" cluase, 
    
    Similary 
    
    The Third Type, 
     
    Is when we create my "Custom Exception" type, 
    e.g. 
    " 
        class MyException extends Exception 
        {
            //Default Constructor 
            MyException()
            {   
            
            }
        
            //Parametrized constructor 
            MyException(String[] str) 
            {
                super(str);
            }
        }
    ", 
   
    and "Custom Exception" Type are also "Checked Exceptions" by "Default", 
    
    and when'ever we are expecitly our own "Custom Exceptions", 
    we are, are again to be a "Handle" the "Exception",
    within our Enclousing Code or we can just "Re-throw" the Exception,
    and Let's the Caller of the Main Method Handle it",
    
    So, this is a quick tool of different types of Exceptions 
    and including the Exception Framework,  
      
  */

}
