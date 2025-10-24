/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StaticKeyWordsDemo;

/**
 *
 * @author pc
 */
public class StaticKeyWordClarification
{
    /*
        Let's get started with the "Static Keyword" in java, 
        
        Now let's first understand the need of this "Static Keyword", 
        and then we will talk about, How java implements the "Static Keyword",
        imagine the "Senarior", 
        
        Let's take the example of a "Class", 
        which we have been using in our different turorials, 
        which was about the "Student" Class, 
        
        So, if we are Building a "College Management System", 
        We have a "Student Class" there..
        
        If We Have an "Entry Property" in the "Student Class", 
        which is "Storing" the "NAME" of the "College", 
        the "NAME" of the "College" is going to be the "SAME FOR ALL OF THIS STUDENTS OF THAT PARTICULAR COLLEGE",
        Its Not Going To Change, 
        
        Another Example, 
        Let's say we are Building a "Employment Management System" for a Organisation, 
    
        and we want to "Maintain" the Employee Numbers, 
        e.g. 
        For the First "Object", The Employee Number Should Be "1/One", 
        For the Second "Object", The Employee Number should Be "2/Two", 
        Foe The Third "Object", The Employee Number should Be "3/Three", 
        so and so forth.... 
    
        So, when we Initialized all the "Employee Objects", 
        The "Last Employee Object" Has The "Final Total Employee Count", 
    
        And we can also treat this "Employee Count" as a, Let's say the Employee Number, as the Employee ID, 
        So, Starting to the First Employee to the Last Employee, 
        The "Employee Number" is the "Employee ID", 
        Which is a way to "Uniquely Identify" an Employee, 
        
        So, talked about Two Different cases, 
    
        In the First Case, 
    
        We had a Particular Value which was "seen" for all of the Objects, 
        which was the "Student and the name of the "College" Relationship, 
    
        And then in the Second Example, which we talked about, 
        where all the "Employees Objects" have to "Share a Particular Property" amongs them,
    
        Because if the "Second Object" did 'Not Know' the "Previous Value" of the "Employee Number",
        its' will "Not Be Able" to "Get" to the "New Number", 
        it's needs to know  was the previous values so that it's can do " + 1 ", 
        
        So, each of the "Object" the "State" of the "Previous Object", 
    
        Two Different Case's, Two Different Senariors and One Single Solution which is "Static Keyword", 
    
        So, the "Static Keyword", are used for those "Members" which belong to the "Class", 
    
        Now apply this defininations Example we got, 
    
        If we "Make" a "Member" of of the "Student Class", 
        Let's say a "College" is the "Property" of "Student Class", 
        and if we Make that "Property" as "Static",
        Now the "Static", That "Static Member" becomes the "Property" of the "Class", 
        and Not The "Property" of the "Objects",  
        it's means it's belongs to the "Class", 
        it's also means all of the "Objects" will "Get" the "Same Copy" of this "Static Member Variable",
        which is a "Class Variable" name of "College", 
        
        And that One of the First Usage, 
        and we can Make Any "Property" or "Any "Member" of "Class" a "Static",
        by just putting a "Static" Keyword infront of it, 
        
        We also call a "Static Member" as "Class Variables",
        
        so, we uses for the "Case's", 
        where the "Value Across The Different Objects Doesn't Change",
        We can Make Those "Variables" as "Class Variables/Static Members", 
        
        Similary, where also try to "identify" the "Case's", 
        where a "Particular Value Has To Be Shared In Terms Of Knowing The Previous State", 
        in those "Case's" as well we can use a "Particular Member" in that "Particular Class",
        and "Make" that "Static", 
    
        For Example, in this "Case", 
        e.g.
        "
        public class Bicycle
        {
            private int cadence
            private int gear;
            private int speed;
            private int id; 
    
            private static int NumberOfBicycle = 0;
    
            //Constructor 
            public Student(int startCadence, int startGear, int startSpeed)
            {
                this.cadence = startCadence;
                this.gear = startGear;
                this.speed = startSpeed;
    
                //Incrementing The Number of Bicycle
                
                // And Assign the Number of Bicycle into the ID 
    
                id = ++ NumberOfBicycles;
            }
    
            //@Return cadence
            public Integer getCadence()
            {
                return cadence;
            }
    
            //@Return gear
            public Integer getGear()
            {
                return gear;
            }
    
            //@Return speed
            public Integer getSpeed()
            {
                return speed;
            }
    
            //@Return id
            public Integer id()
            {
                return id;
            }
    
            //Param cadence the cadence set
            public void setCadence(int cadence)
            {
                this.cadence = cadence;
            }
            
            //@Param gear the gear set
            public void setGear(int gear)
            {
                this.gear = gear;
            }
    
            //@Param speed the speed set
            public void setSpeed(int speed)
            {
                this.speed = speed;
            }
        }
    
    We have a "Bicycle Class",
    e.g. 
    " public class Bicycle
      {
       
      }
    "
    and we have a "Static Variable", which say's "Number Of Bicycles",
    e.g. 
    "
        private static int NumberOfBicycles = 0;
    "
    so, everytime when we Initialize the "Bicycle" which is "Object",
    this "NumberOfBicycle" will be "Shared", 
    
    and we can see here... is "incrementing The Number Of Bicycles" ,
    so everytime when we create a "Object"/ or everytime when add a "Studene", 
    The " id " becomes 1, to the "Previous Count" of the "Number Of Bicycles", 
    which was "Initialized to Zero" e.g. " private static int NumberOfBicycle = 0; ", 
    exactly same example as we got from the "Employee Number", 
    
    so, everytime we create an "Object" we do a " + 1 " to the "Previous Value",e.g. " count = 1 + NumberOfBicycles;
    "Next Object" will take the "Prevoius Value to + 1, and so on and so forth..
    e.g. " id = ++NumberOfBicycles; ", 
    
    so, we can use "Static" Keyword infront of a "Property" of the Class  
    e.g. " private static int NumberOfBicycle; " - This is a "Property of the Class" Not for a Object as a "Student"
    and Make it a "Class Level Variable" which will be Tied to the "Class",     
    and Not Tied to the "Objects", 
    
    we can also "Make" a "Method" to be "Static" as well, 
    
    The same kind of "Rule" will apply on the "Methods" as well, 
    that the "Methods" will belong to the "Class" instead of Belonging to The "Object", 
    
    Let's say again we have a "Common Functionality Which We Want To Share Amongs Objects", 
    as "Functionality Are Found On The Methods", 
    Just "Make That Common Functionlity as a "Static Method", 
    and that will be "Shared Amongs The Objects", 
    
    For Example,
    We want to get a "Total Number Of Bicycle's", for the previous example,
    e.g. 
    "
        //@Return NumberOfBicycle
        public static int getNumberOfBicycles()
        {
            return NumberOfBicycle;
        }
    "
    which we just shared in this particular doc here...
    
    so, we can just create a "Method" as "static" 
    And any "Objects" will will call this "Method" will get the "Latest Count" of the Number Of Bicycle, 
    
    We can also "Make" these "Static Variables / Class Variables" as "Constant" by putting the "Final" Modifier,
    infront of it, 
    e.g. 
    " 
        static final double PI = 3.14444333;
    "
    So, if a "Variable" in a "Particular Class" is "Static" and "Final" both, 
    then technically becomes a "Constant"
    
    so, these are some of the interesting use case's and constraints of the static method and static variables,
    is also "Think" on "Static Block", 
    Just a "Code Block" which we can write inside our "Class", 
    and we will have a look at that example as well, 
    
    So, let's shift to the "IDE" and see how we can use these "Static" Keyword, 
    
    So, We have used again the Same Class, which we have been using, which "Student.java"
    
    So, we will see we have the Same Class and the Code Below is exactly the same, 
    just Object Properties, Setters, Getters, and Constructor
    e.g. 
    " 
    
    class Student
    {
    
        private String name;
        private int age;    
        private String address;
    
        String college = "XYZ";
    
        public Student(String name, int age, String address)
        {
            this.name = name;
            this.age = age;
            this.address = address;
        }
    
        //@Return name 
        public String getName()
        {
            return name;
        }
    
        //@Return age
        public Integer getAge()
        {
            return name;
        }
    
        //@Return address 
        public String getAddress()
        {
            return address;
        }
    
        //@Param name the name set
        public void setName(String name)
        {
            this.name = name;
        }

        //@Param age the age set
        public void setAge()
        {
            this.age = age;
        }
    
        //@Param address the address set
        public void setAddress()
        {
            this.address = address;
        }
    }
    
    ",
    
    And it's has an Additional Property which is called "College",
    e.g. 
    "
        String college = "XYZ";
    "
    
    College name "XYZ", is a Same For All The Students, 
    so, we have just hard-coded it, 
    
    But we see what's is "Happing" Here.. is that, 
    Every time we create a "Student Object" this "Variable" get's "Initialized", 
    Even though the "Variable" for all the Objects has the Same Value, 
    still it's get initialized again and again, so technically is the waste of memory, 
    we just wasting a new memory of allegation everytime, 
    even though the value is same, 
    
    What's if we create this "Object" Once and This "Member" Variable Once, 
    and just "Used It Across Objects", 
    We can by just writting "Static" Keyword infront of it, 
    e.g. " static String college = "XYZ"; ",
    
    If we do that, the we see this "college" name is changing to sort of like Italic 'college', 
    and that java convection, to show that this particular variable is a static variable,
    we can also see the static keyword infornt of it, 
    and then what's ever value we have specified, 
    " static String String college = "XYZ"; ", this will be initialized only when the class is loaded, 
    
    Remeber we are not talking about the "Objects" Initialization, 
    We are talking about the Loading of The Class JVL...
    
    So, the First Time, The Class is Loaded, 
    This particular variable will be initialized e.g. " static String college = "XYZ";  ", 
    and that it, 
    After that No Metter How Many Student We Create, 
    The Same College Refference will be used again again, 
    and the College variable will not be Initialized again, 
    
    it's will be initialized Once, and the "Same College Refference", will be used again and again, 
    
    That the Power of "Static Variables", 
    
    For Example,
    If we are going to Access the this "Particular Variable" e.g. "college", 
    How to do that?, 
    
    so, Let's look at the "Main Class",
    Where we have Initialized this "Particular Student Class" with an "Object" named as "John", 
    e.g.
    "
        Student john = new Student(John, 35, "23 East, California");
    ", 
    
    and we are printing those "Values" 
    e.g.
    "
        System.out.println("The Name of a Student is : " + john.getName());
        System.out.println("The Age of the Student is :" + john.getAge());
        System.out.println("The Address of the Student is : " + getAddress());\
    "
    
    How do we Access The "Static Variable", 
    if we say "john", dot  "Do we get Access to the College Variable, 
    Yes we do have an Access to it. 
    e.g. 
    " 
        John
        35
        23 East, Carlifonia
        XYZ
    "
    
    But does it work, Let's see, 
    we will get a "Yellow Line" but we come in a while but yes it's will work, 
    we can see that the "college" name is printed here as... " XYZ " as wev have set,
    
    Let's look at the "error", or the warning,
    it's say's the "Static Field" which is " student.college "college" should be Access in a "Static" way,
    becuause the way we are Accessing it right, is the "Instance" way of Accessing a "Particular Member", 
    is Not a "Static" way of Accessing a Member, 
    
    If we want to Access the "Member" it in a "Static" way, 
    This is going to erase a lot of violations, and lot's of questions for us as to, why we are Accessing it?, 
    via the "Classes", 
    
    So, this is the correct way of Accessing it, 
    e.g. 
    " 
        System.out.println(Student.college);
    ", 
    
    Then we will get the same output, but with no yellow line, 
    as we retrieve a property field from the Class, not from the Object.
    
    Now nometter how many "Objects" we create of the "Student Class", 
    
    e.g.
    "
        Student student1 = new Student("Lucky", 35, "1436 Mhlelembane Road, Sweetwater's"); 
        Student student2 = new Student("Tiana", , "1436 Mhlelembane Road, Sweetwater's"); 
    ", 
    we can always Access "(Student.college); ", 
    and we can always get the same value of the "college" name, e.g. " college = " XYZ "; " that the Value XYZ, 
    
    That The First Used Case, 
    
    The Second thing it's about "Static" Methods,
    
    so, we will use the "Static" Method in a Case, 
    where we describe about the counting, counting the Employee Members, 
    Let's say in this case, we have the same kind of senairor,
    where we have to Count the Number of Students, 
    Because we that Particular Count as let's say, 
    Role Number of the Students, 
    so if that kind of requirement, Then we Need to Create a "Static Method", 
    Because we need to "Share The State Of The Objects Across All Objects", 
    Remember that, 
    
    so, what's we can do simple, 
    
    is create a "Static Method", 
    so, let's say we create a normal method and and we just put static infront of it,
    e.g.
    "
        static void studentCount()
        {
            count = count + 1;
        }
    ",
    saying "static void studentCount() ", 
    and now we want to count the students, 
    
    so, let's create a Simple Count Variable, within/where we declared the "property objects and class variables"
    and let's start it with "zero/0",
    e.g.
    " 
        int count = 0;
    ",
    
    and then we can increment the Count Variable again and again int the "Static Method", 
    
    but we got an error inside the "Static Method", 
    the error is, if we go to the ballon, it's says "cannot make a static refference to a non static field 'count'", 
    this is one of the "Properties Static Method",
    the moment we "Make The Methods As Static", then that "Particular Static Method",
    can only Access the "Static Member Variables Of The Class", 
    
    The "Static Methods" will not be able to Access The "Non-Static Variables", 
    so, "count" is a "Non-Static Variable", e.g. " int count = 0; ", 
    is a Normal Instance Variable, so, a Normal Instance Variable, for that Metter name, age, or address, nothing 
    will be aacessable here.. 
    
    if we try to acces name here..
    e.g. " System.out.println(name);, it's will also give us the same king of error, 
    becuase "Static Method" cannot Access the, "Non-Static Member Variables of the Class",
    
    so, we have to make this "Count Variable" as "Static" as well, 
    e.g. 
    " 
        static int count = 0;
    ",
    Then only that compilation error will be fixed, 
    Now the "Static Method" is fine, we can increment the count, Everytime when the Object is Created.
    
    Aand that is one of the used case, 
    of using the "Static Method" that we can "Share The State Across All The Different Objects", 
    
    And if we want to "Fetch" this "Particular Variable"
    e.g.
    "
        
        //@Return count
        public int getCount()
        {   
            return count;
        }
    ", 
    
    But a "Static Method" cannot Access the "Non-Static Variable" 
    Remember that, 
    
    But a "Non-Static Method"  can ......valiable..... access anything including the static variable, 
    
    That the second thing, 
    
    The Third Concopts, 
    
    It's about "Static Block" 
    and "Static Block" also has a similar usega that if we have a block of code, 
    it's Not just a Variable, it's Not just a Method, 
    
    But we have a block of Logic, which we want to execute only once, when the class is Loaded into the RunTime, 
    if that is our Requirement then we can write a "Static Block",
    and the way we write it, 
    we will be writting it at the begining of the "Class", 
    e.g.
    "
        class Student
        {
            //Block of Code or Static Block,
    
            static
            {
                System.out.println("Initializer Code");
            }
        }
    ",
    
    And the way we will write it, we will write "static" e.g. " static " and we put curly braces e.g. " { } ", 
    and we may start write code inside the "static block" as to what'sever,
    e.g. " System.out.println("Initializer Code");
    
    The Only Key, is that in the "static block", 
    we will be only be able "To Access The Only the Static Member Variables Of The Class",
    
    so, we will Not Able To Access These Variables, we can Only Access These Two, "Static Member of the Variables",
    e.g. "static String college = " XYZ "; ", and " static int count = 0; ", 
    so, we will be not able to access these variables, 
    e.g. 
    " 
        private String name;
        private int age;
        priavte String adddress;
    "
    we only Access these Two Variable,
    e.g
    "
        static int count = 0;
        static String college =  "XYZ";
    ",
    
    We can even move these Two Variables here...
    e.g.
    "
        static 
        {
            static int count = 0;
            static String college = "XYZ";
        }
    ", 
    
    We can drop the "static" key word because every in the static block is automatically static, 
    so we dont's need to expecictly call out "static variable" and now this code is fine, 
    e.g. 
    "
        static 
        {
             System.out.println("Initializer Code");
    
             //But it's refusing to used 
             int count = 0;
             String college = "XYZ";
        }
    ", 
    
    We do get some "Warning" because it's Not used anywhere in the "Class",
    but that fine becuase, this is just a simple demo, 
    
    but the whole point is that we we can write the "static block", e.g.
    " static { and we can write all of these "Initializer Code" which we want to write here... 
                which we only execute want's, we in the whole of execution program}",
    
    Just to show us, the reason and the way it's works,
    let's try to see if the "static block" works, 
    Comment all the static Method Code, and go back to the static main method, and remove the sys(Student.college), 
    Now we will just Runm this Student.java, then  we will see if the "static key block" get executed or not, 
    so, let's Run this particular class, 
    which is the main class and we have a main method,
    and we have a student object initialized, 
    
    if we run this we see the First Line of Code, which get printed in the "Output Console", 
    is the "static block code" 
    
    Let's do one more thing just for fun sake, 
    Let's create more objects of it, 
    let's just call them john1, 2, 3, 4, and jonh 5, 
    and let's see how many times the Initializer Code get printed. 
    
    we see that the code still get printed only once,
    even when we created 5 different objects, of the Student Class, 
    
    And that the "Property of Static Block", 
    that it's will be executed only once, when the program is Loaded into the RunTime, 
    and that all. 

    */
    
}
