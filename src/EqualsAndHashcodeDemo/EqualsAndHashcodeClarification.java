/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EqualsAndHashcodeDemo;

/**
 *
 * @author pc
 */
public class EqualsAndHashcodeClarification 
{
    /*
        Let's get started with "Equals and Hashcode in java, 
        
        This properbly one of the Most Important and Interesting Concept in Java, 
        and Extremely Extremly  Porpular When it's comes to Java Interview Questions, 
    
        So, Let's Cover This In Details:
        To Understand Why We need "Equals and Hashcode" ?, 
        And Whats "Equals and Hashcode" is all about?,
        
        "Object Class" 
    
        Let's First Understand the "Objects Class" of java, 
    
        Remember We Are Calling it an "Object Class"  and Not Just an "Object",  
    
        "Object" is a "Class" in Java as well, And it's the "Super! Super! Super! Class", 
        Of ( Any Class we create in Java ), 
    
        So, Anything we do in Java, Any "Class we Create" it's will Automatically "Inheritanced" by the "Object Class", 
    
        "Object Class" is the "Superclass", of Any "Class" Created in Java, 
    
        And if we look at this documentation and if we come here..
        we will see that "Object Class", 
   
        It's Define's these "Equals Method",
        e.g. 
    
        Methods
    
        Modifier and Type                       Method And Description 
        
        boolean                                 equals(Object obj)
                                                indicates whether some other object is "equal to" this one.
    
        int                                     hashcode()
                                                Returns a hash code value for the object. 
    
        So, Let's Understand both of them One by One, 
        
        First of all let's "Established" that these Methods Have Thier Own "Concrete Implementations", 
        available inside the "Object Class", 
    
        But how do we do that, and how does it comes into effect, 
        
        Remember when we Talked about "hashSet",
        and we said that "hashSet" will "Maintain Uniqueness Automatically", 
    
        How does it's "Maintain Uniqueness Automatically"?, 
        It's Because of the "Equals Method Implementation" which is "inherinced" from the "Object Class", 
        That How it's "Maintain Uniqueness", 
    
        And if we Remember we also told that, we can do, 
        we can "Maintain Uniqueness" in a "hashSet" if it's a Build it in Data Type, 
        or "String or Float, Double, etc.
    
        But What's We are trying to Create a "hashSet" of "Student Objects",
    
        Meaning Maintain Uniqueness/Perform Equality on Student Objects,
    
        than Java Deos Not Know, How to Perform "Equality" of "Two Student Objects", 
        Becuase Student is a "Cutom Objects" and Java Doesn't Know How to "Run Equality",
    
        So, there where "Equals and hashCode" comes into picture, 
        so, the "Contract" is that when'ever we are Creating our "Own Custom Object", 
        and so that we have a Need to Perform "Equality" on "   Those Objects", 
        We Must "Override" The "equals()" Method, on Our "Own Class",
        We have to "Override" that, 
    
        If we Do Not "Override" that,
        Then "Two" "Student Objects" will be "Compared Based on the Refference" 
        And "Not Based on the Actually Objects Values", 
    
        We will see all of that  with the help of an Example, 
    
        Another thing which say's that, when'ever we are "Overriding Equals Method", 
        
        We also "Override" "hashCode" Method, 
        The Reason is this, it's because "hashCode" is also used in "Certain Collections", 
    
        We will Cover that in a While, 
    
        But Let's just focus on "equals" first, 
    
        Let's switch back to the IDE, 
    
        Where we have a "Student" which has no-modidier access
        e.g. 
        " 
            class Student
            }
    
            }
        ", 
        Again it's a very "Familier Class" which is which we have Covered in other Lectures as well, 
        
        And we have Three Different Propeties here.. 
        e.g. 
        " 
            private int RollNumber;
            private String name;.
            private String address;
        ",
    
        We have a "Cunstructor" 
        e.g.
        " 
            public Student(int startRollNumber, String startName, String startAddress)
            {
                this.RollNumber = startRollNumber;
                this.name = startName; 
                this.address = startAddress;
            }
        "
    
        We have Setters:
        
        //Param RollNumber the RollNumber set 
        public void setRollNumber(int rollNumber)
        {
            this.RollNumber = rollNumber;
        }
        
        //Param name the name set 
        public void setName(String name)
        {
            this.name = name;
        }
    
        //Param address the address set 
        public void setAddress(String address)
        {
            this.address = address; 
        }
        
        // The Getters
        
        //Return RollNumber 
        public Integer getRollNumber()
        {
            return RollNumber;
        }
        
        //Return name 
        public String getName(String name)
        {
            return name;
        }
    
        //Return address 
        public String getAddress(String address)
        {
            return address; 
        }
        
        
    Now if we go here..
    And "We Create Three/3 Different Objects of the "Student Class" on the Main Method Of Equals Only 
    e.g. 
    "
        class Main
        {
            public static void main(String[] args)
            {
                    Student jonh  = new Student(1, "John", "23 East, California");
                    Student jonh1 = new Student(2, "John", "23 East, California");
                    Student jonh2 = new Student(3, "Jonh", "23 East, California");
    
                    System.out.println(jonh.equals(john2));
            }
        }
    ",
    
    First Object
    e.g. 
    "
        Student jonh  = new Student(1, "John", "23 East, California");
    ",
    
    This Student Object Has RollNumber = 1,  name = john, and the address = 23 East, California,
    
    Second Object 
    e.g. 
    "
        Student jonh1 = new Student(2, "John", "23 East, California");
    ", 
    
    This Student Object Has RollNumber = 2, name = john, and the address = 23 East California,
    
    Third Object 
    e.g. 
    "
        Student john2 = new Student(3, "John", "23 East, California");
    ",
    
    It's a "Hypotethetical Situation" 
    
    So, Let's do one thing, Let's make this "RollNumber as 1 as well", 
    e.g. 
    "
    
        class Main
        {
            public static void main(String[] args)
            {
                Student john = new Student(1, "John", "23 East, California");
                Student john2 = new Student(1,"John", "23 East, California");
                Student john3 = new Student(3,"John", "23 East, California");
            }
        }
    ",
    
    So, Now These "Two Student Objects", "Are Axactly Identical", or The values Of RollNumbers Are Not The Same.
    e.g.
    " 
        Student john = new Student(1, "John", "23 East, California");
        Student john2 = new Student(1,"John", "23 East, California");
    ", 
    
    So, What's happens if we "Compare 'john' with 'john2, 
    e.g. " System.out.println(john.equals(john2));
    
    "By looking at Naked eyes"
    e.g.  
    "
      Student john = new Student(1, "John", "23 East, California");
      Student john2 = new Student(1,"John", "23 East, California");
    ", 
    
    These "Two Objects" Looks Exactly The Same, 
    
    So, "john.equals(john2)" should " return true", 
    
    Let's Run This Program, 
    
    Result: 
    
    false
    
    ", 
    
    The Reason we get "false", 
    
    it's because the "Default Implementation of Equals Method" is Being Run,
    "On Comparing The Student Objects", 
    Because Java Still Does Not Know How To Equiete These Objects, 
    
    Why we are getting "false" Because these Two Are Different References,
    e.g. 
    " 
        Student john
        Student jonh1
    ", 
    
    Java, created a New Memory Location Some Where...
    e.g. " = new Student(1, "John", "23 East, California"); ",
    
    And put this Objects and Created a Reference e.g. " Student john ", done to it,
    
    Then Java Created One More New Object in this Line of Code, 
    e.g. "  Student jonh1 = new Student(1, "John", "23 East, California"); " 
    And create New Reference "john2" e.g. " Student john1 " too, 
    
    So, These Two Different References, 
     e.g. 
    " 
        Student john
        Student jonh1
    ", 
    Are Pointing to "Two Different Memory Location Of The Objects", 
    Thought thier "Internal Values Are The Same" e.g. " 1, "John", "23 East, California ", 
    But Thier Memory Locations Are Different, 
    
    That why we get this Particular Values as "false", 
    Because are Pointing into to Different Locations, 
    and that Brings in the "hashCode" Contract, 
    
    We Need To Override the "hashCode Contract" as well, 
    along with the "equals" to, to make sure that our "Equalilty" Runs Smoothly as well, 
    
    Let's go back to the Student Class, 
    and Let's Fix this Problem, 
    We can see thase are Identical Objects, 
    e.g.
    "
         Student john = new Student(1, "John", "23 East, California");
         Student john2 = new Student(1,"John", "23 East, California");
    ",
    We Dont want to Store the "Same Student Twice On Our Database", right!!... 
    So, we need to Fix this,
    
    So, we go back to the "Student.java",
    we are going to implement our own "Equals Contract Method", 
    to provide equlility within these two objects, 
    as we don't want to store the same Student Twice on Our Database, 
    e.g. 
    " 
        @Override
        public boolean equals(Object obj)
        {
            if(this == obj)
            return true;
    
            if(obj == null || obj.getClass() != this.getClass)
            return false; 
    
            Student student  = (Student) obj; 
            
            return(this.RollNumber == this.RollNumber);
        }
    ", 
    
    What did we do, 
    Is that we "Override" the "Equals Method", 
    and the "Equals Method Contract" Looks like this, 
    e.g. 
    " 
        @Override
        public boolean equals(Object obj) 
    ", 
    
    where we Supply " Object obj ", which is a "Foreign Object",   
    and Now we need to:
    
    "Compare" this "Foregin Object" with our "Current Object" of the "Student Class",
    e.g.
    "
        if(this == obj)
    ", 
    
    which is "(this)" - here we taking "(this)" as our "Current Object" or the "Object that we are Solving",
    
    So, at First we need to "Run" this Particular Condition, 
    e.g. 
    "
        if(this == obj) 
        return true; 
    ", 
    
    Which say's are this, are these "Two Refferences" e.g. " this == obj ", 
    and " this- Refference and obj - Refference " Pointing To The Same Object?, 
    
    If they are Pointing To The Same Object, Then, This will, Return True,
    e.g. 
    "
        if(this == obj)
         return true;
    ", 
    And then we will say that the Objects is, that equality holds true,
    Because They Are Pointing To The Same Objects", 
    so, " obj == this "
    
    If that doesn't hold "true",
    
    Then it's moves on to the Next Line,
    And It's Runs a Conditions, Saying that, 
    is " obj null ", e.g. " if( obj == null ", 
    or 'obj' dot get class, e.g. " || obj.getClass() ", 
    is Not Equal To 'this' dot class e.g. " this.getClass() ",  
    
    "getClass" is a Method which will tell us, THE Class Type, 
    e.g.       
            (Object obj)
    "
    
    Here we are checking is the "obj" class Object, 
    Is of the Type Student Or Not, 
    
    If it's a Different Type, Let's say " Vehicle Type ", 
    Then Definatly, These Two Refferencers, 'this and obj' then they will Be Not Equal, 
    
    And we can Directly " return false; ", 
    
    That why we are checking that 'obj', it's Should Not Be Null e.g. " if(obj == null ", 
    Or the "Class Types" Should Be "Matching" e.g. " || obj.getClass() != this.getClass() ", 
    If Either of These Two Conditions Are Holding "true" 
    e.g. 
    " 
        First Condition: e.g. " if(obj == null) " 
    
        Second Condition: e.g. " || " obj.getClass() != this.getClass()) "
    ", 
    
    so, if either these Two Conditions Are Holding "true", 
    Than we:
    "
        return false; 
    ",  
    
    And I say that Objects Are Not Equal, 
    
    So, We Covered the Condition,
    where "Both of Refferences Are Pointing To The Same Object",
    e.g.
    " 
        if(this == obj)
        return true;
    ", 
    
    
    We Covered the Condition where are the Class Type Where Not Matching,
    e.g. 
    " 
        || obj.getClass() != this.getClass())
    ", 
    
    Or 'obj' it'self was 'null'
    e.g. 
    "
        if(obj == null)
    ", 
    
    Then We"
    e.g. 
    " 
        return false;
    ", 
    
    If We Pass All Of These Sanity Check 
    e.g. 
    " 
    
        if(this == obj)
        {
            return true;
        }
        
    
        if(obj == null || obj.getClass() != this.getClass()
        {
           return false 
        }
        
    
    ", 
    
    Then we do the "Actual Comparison", 
    
    Before doing the "Actual Comparisom", 
    
    We Need to do this "Explicit Casting" 
    e.g.
    " 
        Student student  = (Student) obj; 
    ", 
    
    so, we Cast this 'obj' "Object", into the "Student Type",
    as to converting a "Foreign Object" into "Student/Current Object",
    e.g. 
    " 
        String student = (Student) obj;
    ", 
    
    If we remeber this, this is how we did this for casting for other data types as well, 
    
    Want's we "Converted" this 'obj' a Foreign Object, into the "Student Object", 
    
    Then we need to Define Our Own Business Logic, 
    Based on which we are going to Define Uniqueness, 
    
    We perfoming a "Actual Comparison", to Define Uniqueness 
    
    So,How are we going to "Uniquely Identify A Student In A Application" 
    will govern this Logic: 
    e.g. 
    " 
        return(student.RollNumber == this.RollNumber);
    ", 
    
    In this Particular Example Logic, we are going to Identify A Unique Student Based On It's RollNumber, 
    
    So, even if Two Are Axact Same Matching Details, 
    But If They RollNumbers are Different, 
    Then These are Two Different Objects for us,
    
    But If Two Objects, Are Having The Same RollNumber And Even If They Have A Different Name And Address, 
    We Are Going To Say That Those Two Object Are Duplicate, 
    
    So, RollNBumber is the Condition on which we are "Defining Uniqueness", "Equality", and "Duplilicity",
    so, Define this and say if the "RollNumbers" Are "Equal", 
    Then the Object Is Equal, Objects Are Same Basically Or Duplicate, 
    
    Then If The RollNumbers are Different, 
    Then These Two Are Different Objects,  
    
    e.g. " return (student.RollNmber == this.RollNumber); ", 
    
    Good so, far, 
    Comming Back to the Main Class, 
    
    So, Now We Have The Same RollNumber here 
    e.g. 
    "
      Student john = new Student(1, "John", "23 East, California");
      Student john2 = new Student(1,"John", "23 East, California");
    ", 
    
    e.g. " RollNumber for john is = 1; ", and " RollNumber for john2 is = 1; ", 
    
    Let's change the name, just for fun, and the address as well, 
    e.g.  
    "
      Student john = new Student(1, "John", "23 East, California");
      Student john2 = new Student(1,"John1", "231 East, California");
    ",
    
    So, we have a Different name e.g. " John1 " , and the different address " 231 East, California ",
    But The Role Number is Exactly the Same 
    e.g. 
    " 
       Student john = new Student(1, 
       Student john2 = new Student(1,
    ", 
    
    Remember We have Define The Equality Based on the RollNumber, 
    
    And Here We Are Comparing If "john" is Equal To "john2" or Not?, 
    e.g. 
    " 
        System.out.println(john.equals(john2));
    ", 
    
    So, Let's Run This Program, 
    "
    Result: 
    
    true
    
    ",
    Now we get True, 
    
    The Reason We Get True, is Because This "Equals Method" 
     e.g. 
    " 
        @Override
        public boolean equals(Object obj)
        {
            if(this == obj)
            return true;
    
            if(obj == null || obj.getClass() != this.getClass)
            return false; 
    
            Student student  = (Student) obj; 
            
            return(this.RollNumber == this.RollNumber);
        }
    ", 
    
    is used Run this Equals comaparisom,
    e.g. 
    "
        System.out.println(john.equals(john2));
    ", 
    
    so, This Established How We Can Use The Equals Contract Method To Maintain Uniqueness, 
    
    Now we also say that when'ever we are "Defining The Equals Method", 
    We Also Have To "Override" the "hashCode()" Method,
    
    And to understand why so we need "hashCode()", 
    
    Let's go Back to How "HashMap" works, 
    
    Remember in the "hashMap" or Let's Say even "HashSet" 
    in the "HashSet" we to "Maintain Uniqueness", 
    Now java "Maintain Uniqueness" using "Both Equals And HashCode", 
    
    "HashCode" is Nothing But a Memory Bucket, 
    in java's Memory Where Our Objects is Stored,  
    it's basically a Memory Location, 
    
    so, every "Object" has a "hashCode", 
    and that "hashCode" is the "Actually Memory Footprint where the Object is stored"
    
    And when'ever we are dealing with "hashSet" or "hashMaps" 
    we will be Required to Override Both of these Methods, 
    
    Let's understand this, How it's works, 
    so, if we have a "hashSet", 
    and we are trying to insert an element, then first java will use our equals method, 
    a definination to check if an Object Similar,
    Similar to Object being inserted is already present in the "hashSet" on Not, 
    
    If it's finds an Objects, it's will basically Flag that, this is a Duplicate Object, 
    and it's will Not insert it, 
     
    Let's understand How An "Object" is Fetched From "HashSet", to us some sort of visual presentation 
    Let's Open a "HashSet" example,  
    e.g. 
    " 
    public class HashSetDemo
    {
        public static void main(String[] args)  
        {
                Set<String> hashSet = new HashSet<>();

                hashSet.add("A");
                hashSet.add("B");
                hashSet.add("C");
                hashSet.add("C");
    
                System.out.println(hashSet);
    
                System.out.println("Set contains C or Not? "+ hashSet.contains("C"));
    
                hashSet.remove("A");
                System.out.println("Set after removing A: " + hashSet);
    
                for(String item : hashSet)
                {
                    System.out.println(item);
                }
        }
    }
    
    Result After Running a Program: 
    e.g.
    "
        [A, B, C]
        Set contains C or Not? true
        Set after removing A: [B, C]
        B
        C
    "
    
    So, when we where doing those insertions, 
    though this was a String Object, e.g. "<String>", 
    so, the Java already knew, How to Use the "hashCode and Equals Method" in out of it, 
    
    But If It's a Student Object
    And we are doing Multiple Add, 
    And Then when we are Fetching The Element, Or We Are Doing a Contains, 
    Then How Does It Work, is basically, First it's going to Calculate the "hashCode" of the Object, 
    
    Let's say, we say "hashSet" dot "get" ("B");
    e.g.
    "
        hashSet.get("B");
    ", 
    
    Or 
    
    e.g. 
    " 
        hashSet.get(john1);
    ", 
    
    Then it's is going to Calculate the "hashCode" of our "john1" Object, 
    "hashCode" is a Memory Footprint and "hashCode"
    And they way it's is going to Calculate the "hashCode"
    it's going to based on Definition which we have provide, 
    
    So, the Definition which we have provided, 
    e.g.
    " 
        @Override 
        public int hashCode()
        {
            return this.RollNumber;
        }
    ", 
    
    This "hashCode" will be Run, to Calculate the "Memory Footprint Location", 
    and then that Particular Memory Footprint, Java will go to that Particular Memory Footprint, 
    and see if there is an "Object" present there, or Not?, 
    
    Now java Has A Memory Location Right, 
    And They can be Multiple Objects Stored at that Particular Memory Location, 
    This is possible in java. 
    
    So, if they are Multiple Objects Presents in that Particular Memory Location, 
    which was Caluculated Based on under our "hashCode" Implementation, 
    Then java is going to Runs that "Equals Method" to Find The Exact Matching Method,
    e.g. 
    " 
        @Override
        public boolean equals(Object obj)
        {
            if(this == obj)
            return true;
    
            if(obj == null || obj.getClass() != this.getClass)
            return false; 
    
            Student student  = (Student) obj; 
            
            return(this.RollNumber == this.RollNumber);
        }
    ",
    
    so, try to to visualize this, if we try to visualize this, 
    
    let's say we have this Multiple Memory Locations,
    e.g. 
    "
        Memory Location 1, Memory Location 2, Memory Location 3, Memory Location 4 and Memory Location 5 
    ", 
    
    And let's say our "hashCode" came up to Memory Location: 2   
    
    And then at 2 Memory Location: We have Multiple Objects
    e.g.
    " 
        Memory Location/HashCode 2 there is - obj1, obj2, obj3,  etc. this is possible, 
    ", 
    
    Multiple Objects Can Point to the Same Location, 
    so, if this happens than java is going to use, the "Equals Contract Method",  
    To Compare our "john1 Objects with 'obj1', 'obj2' or 'obj3' etc, 
    This is where the "equals will come in to use, 
    
    So, we see both "HashCode and Equals Method" to Point ot the Right Memory Location, 
    
    and that why we said that "hashSet and HashMap" are where "Equals and HashCode" will come in Full Force, 
    where we will be:  - Required to Implement this,  
    
    and it's a good practise to always "Override" the "Equals and hashCode Methods" on our Application,
    when'ever we are Creating Classes, 
    
    The Reason is that we don't know when and where these classes will be stored into "hashSet or HashMap" Collections,
    and, it's always a good idea to have "equals and hashcode " being implemented, 
    
    and when we implement "hashCode", 
    
    The Rule is that we should use the Same Parameters,
    e.g. 
    " 
        return(student.RollNumber == this.RollNumber); 
    ", 
    
    which have been used in the "Equals Contract Method" in the "hashCode" Contract as well,
    This Method will also be run, if we want to calculate to HashCode
    e.g. 
    "
        @Override
        public int hashCode()
        {
            return this.rollNumber; 
        }
    ",
    
    the Reason for that is, What's if we used 'name' here on the 'return this.rollNumber' e.g. " return this.name ", 
    e.g.
    " 
    
    and we use "name" here,
    e.g. 
    "
        @Override
        public int hashCode()
        {
            return this.name; 
        }
    ",
    
    And we use Equals Method
    e.g. 
    " 
        @Override
        public boolean equals(Object obj)
        {
            if(this == obj)
            return true;
    
            if(obj == null || obj.getClass() != this.getClass)
            return false; 
    
            Student student  = (Student) obj; 
            
            return(this.RollNumber == this.RollNumber);
        }
    ", 
    
    The Two Different Properties are being used to find the: 
    Memory Location: e.g. " public int hashCode() ", and the uniqueness: " public boolean equals(Object obj) ", 
    
    And Remember the Logic we just got,  
    
    Noted
    " 
    so, try to to visualize this, if we try to visualize this, 
    
    let's say we have this Multiple Memory Locations,
    e.g. 
    "
        1 2 3 4 5 
    ", 
    
    And let's say our "hashCode" came up to Memory Location: 2   
    
    And then at 2 Memory Location: We have Multiple Objects
    e.g.
    " 
        Memory Location/HashCode 2 there is - obj1, obj2, obj3,  etc. this is possible, 
    ", 
    
    Multiple Objects Can Point to the Same Location, 
    so, if this happens than java is going to use, the "Equals Contract Method",  
    To Compare our "john1 Objects with 'obj1', 'obj2' or 'obj3' etc, 
    This is where the "equals will come in to use, 
    
    ", 
    
    Here both "hashCode and equals" are working together to find the right Objects,
    
    So, if we make any mistakes in defining the "equals and hashCode", 
    
    If we Making a Mistake in Defining the Sanitry Between Equals and HashCode, 
    then we may get unpredectable result,  
    
    How do we define our hashCode, it's up to us, 
    But make sure to use the same properties, which we have use to define equality, 
    always keep this consistance e.g. " return(student.rollNumber == obj.rollNumber); ", 
    to avoid any unexpected result,  
    
    We can also do this, 
    e.g. 
    "
        @Override
        public int hashCode()
        {
            return 1; 
        }
    ",
    
    Just save it on 1, 
    What's happens when we use this particular 'student class', in a "hasSet", 
    all the Objects are going to be stored at the Single Memory Location, 
    
    and this particular situation will accured,
    we will have a single and all of the Objects will be presented in that Memory Locaction, 
    e.g. " 1  - obj1, obj2, obj3, ", etc, 
    and when we are trying to fetch anything, 
    the "hashCode" will always Point to the Same Memory Location, 
    and that "equals" will make sure to find out the right Objects which we are trying to Fetch From the "hashSet",
    
    So, this is all about the "equals and hashCode" which we wanted to cover in this particular lecturer,
    we must read about this in detail that tons of article available in this particular concepts, 
    becuase this is the very important and porpular concepts from implementation and from interview perspective, 
    
    
    Because "(this)" - is a "Current Object of the Student Class" which is a Refferencer",
    and "obj is a Foreign Object which is a also a Refference",    
    
    Are These Two Objects or These Two Refferences "(this)and(obj)",  
    Pointing to the "Same Object"?
    
    If they are "Pointing To The Same Objects", then this will:
    and we will see that "Equality" hold true, 
    
    "Because Both Are Pointing To The Same Objects",
    e.g.
    "
        return true; 
    ", 
    
    If this doesn't hold "true", 
    
    Then it's moves on to the next line, and it's "Runs" a "Condition" say's that, this "Foreign Object",  
    e.g. " if(obj == null) ",  is Obj null? or " || " obj.getClass() ",is Not Equals e.g. " != ", this.getClass()) ", 
    
    " getClass() ", It's Returns the runtime of this Object. 
     
    "getClass()", is the Method which will tell you The "Class Type",
    Here we are "Checking" is the "'obj', Class Object" e.g. " (Object obj) ", 
    is of the "Type Student" or Not,   
    
    If it's a Different Type, 
    Let's say, it's a "Vehicle Type Class" or Something, Then Definatly They will be Not Equal, 
    And we can directly "return false;", 
    so, that why we are checking that it's should not be "null" e.g. " if(obj == null ",  
    
    @Override 
    public boolean(Object obj)
    {
        if(this == obj)
        return true; 
    
        if(this == null || obj.getClass() != this.getClass())
        return false; 
    
        Student student = (Student) obj; 
    
        return(student.RolNumber == this.RollNumber); 
    }
        
    System.out.println(john.equals(john2));
    
    
     
    
    
    
    
    
    
    
    
     
    
    
    
    
        
         
        
        
    
        
         
    
        
        
        
    

    
    
    
    
  
    
    
    
    
    
    
    
        
    
        
        
        
    */
}










