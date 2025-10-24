/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package PolymorphismOrMethodOverloadingDemo;

/**
 *
 * @author pc
 */
public class PolymorphismOrOverloadingClarification 
{
    /*
        "Method Overloading"
    
        Exibits that kind of behaviour, then we say that "Polymorphism" is in Action, 
        that "Entity" it's can be a "Class" or an "Object" or even a Method, 
        and in today's session we are going to talk about that type  of "Polymorphim", 
        which is "Exibited" by "Method", 
    
        so, we will see how a Particular Method in java, 
        can Take Many Different Forms, Containing Different Logics, 
        But Still Having The Same Name,
    
        And that Concepts is called "Method Overloading", 
        so, when'ever we hear the word that, We Need To Overload A Partucular Method, 
        or This MethodOverload Happing, 
        Technically or Concectually it's basically "Polymorphism" in Action, 
    
        And "Polymorphism" is being applylied on a Method here..
    
        and that "Phenorminal" we call as "Method Overloading" 
    
        so, in today's session we are going to have a look at,
        How we can implement "Method Overloading" in java,
    
        a " Partucular Class to Demonstrate The "Method Overloading"
        e.g. 
        "
        public class MethodOverloading
        {
            
                public int multiply(int x, int y)
                {   
                    return(x * y);
                }   
    
                public double multiply(int x, int y, int y)
                {
                    return(x * y * z);
                }
    
        }
        ",
    
        so, the basic idea of "Method Overloading" is that,   the Name of the "Method" Should Remain The Same, 
    
        so, we see in this "Particular Class" we have created to demonstrate the "MethodOverloading", 
        
        so, this is the "Class" Name e.g. " public class MethodOverloading ", 
        
        and the "Method Name which is, e.g. " multiply();",
    
        which we are going to overload it's on "multiply()" Method as the name should remain the same,
    
        And that is properly the first thing, which we need to remember, 
        To Implement Method Overloading, that the "Method Name" is going to remain the same, 
    
        The type of the "Return Method" e.g. " int " is the "data type" from "public int multiply()", 
        it's may change, 
    
        That the First Instance 
        e.g.
        "
        public int multiply(int x, int y)
        {   
            return(x * y);
        }
        "
    
        The Second Instance, 
    
        it's returning " double " e.g. " public double multiply()", 
        e.g.
        "
        
        public double multiply(double x, double y)
        {
            return( x * y);
        }
    
        ", 
    
        so, the "Return" type of a "Overloaded Method" can change, 
        
        Another thing which we can be very between, same method, being defined again and again,     
        is that the number of arguments and the type of arguments e.g. "(int x, int y)" this is having two arguments
        and also has two arguments of the method,  "(double x, double y)", 
   
        First Instance 
        
        public int multiply(int x, int y)
        {
            return(x * y);
        }
        
        Second Instance OR Particular Method Signuture
    
        public double multiply(double x, double y)
        {
            return(x * y);
        }
        , 
    
        so, by using "Method Overloading" 
        we can varie the number of arguments and also the type of arguments, 
        
        so, the Basic Idea, is that we "Define Using The Method The Same Name, 
        
        But we do a variation, in the arguments, or in the return types, 
    
        and that how technically "Implement Method Overloading" 
    
        In this case particular case, the "multiply" is the "Method" Being Overloaded, 
        and in the first case, it's is "accepting two "interges" arguments, 
        and returning the result of multiplication of those arguments, 
    
        in the second case the same Method name "multiply" here, 
        the same visibility e.g. "public", 
        and the same return type, e.g. "int", 
        but this type 3/Three different types of "Interge" varaiable, e.g. "(int x, int y, int z)", 
        can be accepted and this "method", "multiply method", 
        is going to return the multiplication of 3/Three Integer Numbers, 
    
        in the Third Case
        
        we again used the same "multiply" method, 
        this time the return type, becomes "double" ,
        and this method except Two Double Arguments, 
        and return the result of multiplication of these "double": values, 
    
        so, the "Method Name" is "Same" But the Arguments are veriey, 
        and also the Return type are veritry, 
    
        That the Basic Premise on How we Implementing Method Overloading, 
        
        so, when'ever want to implement it, keep the method name same, 
        variey the arguments and return types, 
    
        And after that, we just created a " public static void main method" 
    
        inside this "MethodOverloading" Class,
    
        public class MethodOverloading
        {
            public int multiply(int x, int y)
            {
                return( x * y);
            }
            
            public int multiply(int x, int y, int z)
            {
                //This is going to match this particular method Signuture
                // is goign to execute whats'ever is written inside this particular method  
                //which is is the "multiplication of the 3 arguments being sapplied, 
                // so, 10 into 20 into 30 its 6000; java is going to do the matching automatically and execute it.
                return(x * y * z);
            }
    
            public double multiply(double x, double y)
            {
                return(x * y);
            }
    
            To run this method we add the main method, within the same class or create our own method class...
    
            public static void main()
            {
                 MethodOverloading demo = new MethodOverloading();
                 
                 
            }
    
        We have initialized the "Class" here 
        e.g. 
        " MethedOverload demo = new MethodOverload(); ", 
        This particular "Class" itself which is "MethodOverloading"
        
        and then we are calling the "multiply Method" on the Object "MethodOverloading" of the variable name,
        which is "demo",
    
        e.g. " demo.multiply(); ", 
    
        And based on the Number of Arguments, 
        we supply the corresponding method will get involved, 
        e.g. System.out.println(demo.multiply(20, 10));, 
    
        That is something java will take of automatically,  
        that whats'ever type and the number of arguments we supply,
        in the call, in the invocation base on the number and type arguments, 
        java will try to find a matching method in the "Overload Methods", 
        if its able to find the "Method", is going to get involved,
        if it's not able to find the "Method", we will get an error, 
        infact we get a compiler error itself while we invoke method, for which the definition is not available, 
        
        for example if we try to make an invalid invocation, 
        e.g. " demo.multiply(20, 10, 40, 40);", 
    
        Let's provide 4 arguments,
        and if we do that, we get the error because java is not able to find a "multiply method", 
        in this "Particular Class" which is exepting 4 integer arguments, 
        so, we will get a compilation error it'self before we can even run the propram, 
    
        But the Basic Idea is that we use the "Overloading", 
        with "multiple different data types and the number of variables, 
    
        So, this is how we can use method overloading in java.
    
        But a work of caution, to extensively, let's of export programmers, 
        do not recommend using "Method Overloading", 
        because it's becomes very confusing, 
        
        Use it only, when we do not have any other way out, 
        we use it where this is the only way to write a correct form of method with the right feadebility, 
        otherwise generally they will other way's to avoid method overloading, 
        by writting concrete purpose friendly method name instance self, 
        maybe we do not need to use the "multiply" now again and again,
        we can call as multiply two numbers, multiply three numbers, multiply doubles, 
        so that the method name it'self is more explicity and understable, 
        other than jungle around different signuters of the same method, 
        expectially it's becomes more confusing, 
        if we are creating an Interface which is to be consume by the third party
        developers or third party application, 
        so, let's try to use it with caution, 
    
    */
}
