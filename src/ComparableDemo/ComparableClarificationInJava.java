/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ComparableDemo;

/**
 *
 * @author pc
 */
public class ComparableClarificationInJava
{
    /*
        First Let's get started with Comparable in java, 
        
        And Before we go there, 
        Let's understand Why do we Need "Comparable", 
    
        The need for "Comparable Comes From The Requirement, When'ever we Have To Sort Our Collections", of Java, 
    
        So, to understand that, let's move on, to the java docs, 
        
        Objects Ordering , 
    
        So, the basic Idea is that we want to "Sort" The Collection
        And to do that, java provides us, 
        with a Method Called " Collections.sort(1); ", 
    
        We just supply our "List" of Collections inside this "Sort Method", 
        and all the Elements, or Objects, Inside Our "Collection" will be "Sorted",
        Based on the "Natural Sorted Ordering",
        this "Holds true" for built in "DataTypes",
    
        But if a "List" is a "Type" of "Student Object", 
    
        Then Again the Same Constraint Applies, That Java Deos Not Know How to "Sort Student Objects", 
        Java know's How to "Sort" e.g. Strings, Integers, Float, Double etc, 
        Because those are "Built-in DataTypes", 
    
        But "Student" is a "Custom Type", and java Deosn't know How to Solve that, 
        
        And to Solve that Problem, 
      
        Java Provides an "Interface" Called "Comparable",
    
        Writting Our Own Comparable Interface Types 
        e.g. 
        " 
            public interface ComparableTo<T>
            {
                public int compareTo(T o);
            }
        ",
         
        so, "Comparable" is the Interface which we need to "Implement" from our "Class", 
        when we have a need to "Sort" our "Objects" of our "Class Type", 
    
        so, this is the "Comparable Interface" which our "Class" need to "implement" 
        e.g. 
        " 
            public interface ComparableTo<T>
            {
                public int compareTo(T o);
            }
        ",
         
    
        This "Interface" provides a Single Method,
        Which say's CompareTo, and it's provide the Foregin Object  e.g. (T o),
        e.g. 
        "
            Single Method : public int compareTo(T o);
        ", 
     
        and then we need to compare this "Foreign Object" e.g. "(T o)", with Our "Current Object", 
        
        So, Let's go back to our java class and understand how do we work with this comparable interface, 
        
        So, again we have used the Student Class for the sake of continuity, 
    
        public class Stundent
        {
            private int rollNumber; 
            private String name; 
            private int age;
            
            public Student(int rollNumber, String name, int age)
            {   
                this.rollNumber = rollNumber;
                this.name = name;
                this.age = age;
            }
    
            //@Param rollNumber
            public void setRollNumber(int rollNumber)
            {
                this.rollNumber = rollNumber;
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
    
            //@Return rollNumber
            public int getRollNumber()
            {
                return rollNumber;
            }
    
            //@Return name 
            public String getName()
            {
                return name;
            }
    
            //@Return age 
            public int getAge()
            {
                return age;
            }
    
//            @Override
//            public boolean equals(Object obj)
//            {
//                if(this == obj)
//                {
//                    return true;
//                }
//    
//                if(obj == null || obj.getClass() !=  this.getClass())
//                {
//                    return false;
//                }
//    
//                Student student = (Student) obj;
//    
//                return(student.rollNumber == this.rollNumber);
//            }
//    
//            @Override
//            public int hashCode()
//            {
//                return this.rollNumber;.
//            }
        }
    
        
        And we have the same properties, rollNumber, name  and age, 
        
        But this Time We Say "implements Comparable" of Type Student, 
        e.g. 
        " 
            class Student implements Comparable<Student>
            {
            
            }
        ", 
    
        This is a Generics type e.g " < > ", 
        We will be covering Generics in a bit more detail in this hole series, 
        But the basic idea is that, it's defined that this "Comparable Interface" will only work for "Student Type", 
        To Define the "Class Type" in this particular, which we also called a "Generic Type", 
        e.g. 
        " 
            Comparable<Student>
        ", 
    
        And the moment we do this java, will force us to provide the "implementation" of the "CompareTo Method", 
    
        Which we have provided here, 
        e.g. 
        " 
            @Override
            public int CompareTo(Student student)
            {
                //To do Auto Generate Method Stub
    
                return (this.rollNumber == student.rollNumber);
            }
        ", 
    
        so, the way this "implementation works, as we have a Foreign Object inside the generics here e.g. " <Student> ",
        but this time this "Foreign Object" e.g. "<Student>" since we have define this as a "Type Student" 
        so, the moment we do this e.g. " implements Comparable<Student> { } ", 
        Java will ask us, to "Override" this Method e.g. " implements comparable<Student> ", 
    
        If we "Override" this, then will get this "Signature Method Automatically", 
        e.g.
        "   
            @Override
            public int compareTo(Student student)
            {
                return (this.RollNumber - student.RollNumber);
            }
    `   ", 
        
        Let's show how this works, 
    
        so, if we do this will get a an error here " class Student Comparable<Student>  ", 
        which is "Student" class name, 
        
        and if we Click on the yellow ballon, it's will say "add unimplemented method" 
        and if we double click on this, 
        we will see a "compareTo implementation" here, 
        e.g.
        "
            @Override
            public int CompareTo(Student o)
            {
                return 0;
            }
        ",
    
        and this is exactly the skeleton which we see here, 
        e.g.
        " 
            public int compareTo(Student student)
            {
                return (this.RollNumber - student.RollNumber);
            }
        ", 
    
        By, default it's say " return 0; " 
        but we will just come back to that in a while, 
        
        so, this How this "Signature Method" came up here, 
        eg.
        "
            @Override
            public int compareTo(Student student)
            {
                return ( this.RollNumber - student.RollNumber);
            }
        ", 
    
        and once we have this "Signature Method" available, 
        then We Need To Provide Our Implementation, On How Do We Want To "Sort The Objects", 
    
        Remeber we need to define our Logic here, 
        so, again, I would like to "Sort" my "Student" Based On The "RollNumber" which is the "Natural Sorting Order" for us, 
        for the "Student Objects", 
        so, this is Our "Custom Sorting Logic", 
        which we call it a "Cutom Natural Sorting Order", for our "Student Objects", 
        so, we want to "Sort" them Based on "RollNumber", 
    
        But we have a done a strange thing here, we have done a " minize " e.g. " - " here, 
        on e.g. " return ( this.RollNumber - student.RollNumber); ", 
        
        so, what's we are doing is that, the 
        "Current Object RollNumber" e.g. " this.RollNumber", 
        minize e.g. " - ", 
        the "Foreign Object" e.g. " student.RollNumber ", 
    
        so, if this Value e.g. " return (this.RollNumber - student.RollNumber); " comes as a "Positive Number", 
        than "this.RollNumber" or this "Object" is going to take Priority, 
        this is going to be "Seating Before The "Foreign Student" e.g. " student.RollNumber; ", 
        
        So, if this "Result" e.g. " return (this.RollNumber - student.RollNumber); ", 
        return in a "Negative Value", 
        than this Objects e.g. " student.RollNumber " will come first, 
        and this will come second e.g. " this.RollNumber ", 
        
        And if this e.g. " return (this.RollNumber - student.RollNumber); " returns "Zero", 
        then it's means "Both" of the "Objects" derseve the same "Priority" or the "Same Order Priority", 
        and anyone of them can come after the other,  
    
        so, the Basic Idea is that, 
    
        If this "Result" e.g. e.g. " return(this.RollNumber - student.RollNumber; ",
        in Greater Than Zero" that is "Positive Value",
        Then the "Current Object" is going to take "Presidence", 
    
        If this " return(this.RollNumber - student.RollNumber); is going to return as a "Negative Value", 
        then the "Foreign Object" e.g. " student.RollNumber " which we are supplying here, 
        is going to take "Presidency", 
    
        And if this "Returns" in "Zero",
        then anyone of them can take "Presidecy", 
    
        so, we need to Define our "CompareTo" to Logic, 
        e.g. " return(this.RollNumber - student.RollNumber); ", 
        in the "compareTo Override Implementation", 
    
        Once We have Doe That, 
        
        Let's understand this, with the Help of example:
        
        We have created a "ComparableDemo" class, 
        which has a "public static void main" method, 
        e.g. 
        "
    
        import java.util.*;
        import java.io.*;
    
        class ComparableDemo
        {
            public static void main(String[] args)
            {
    
            }
        }
    
        ", 
    
        We created an ArrayList 
        e.g. 
        " 
    
            ArrayList<Student> arrayList = new ArrayList<Student>(3);
        ", 
    
        And we created 3/Three different Objects, 
        e.g. 
        " 
    
            Student john = new Student(3, "John", 21);
            Student jane = new Student(2, "Jane", 18);
            Student tom = new Student(1, "Tom", 20);
        ", 
    
    
        The Student which is "John" has a "RollNumber" of 3, 
        so, "john" has a "RollNumber" of 3, "jane" has a "RollNumber" of 1, 
        and "tom" has a "RollNumber" of 2, 
    
        so, If Our CompareTo Logic Runs Perfectly, 
        then "jane" should becoming "First", 
    
        First we need to add these Elements into our "ArrayList<Student> list " 
        e.g. 
        "
            list.add(john);
            list.add(jane);
            list.(tom);
        ", 
    
        After we add these 3/Three Elements into our List, 
    
         then we need to "Sort" this "list" of "Collections",
        e.g. 
        "
            Collections.sort(list);
        ", 
    
        Then "jane" should come First, 
        Then "tom" should come Second, 
        and "john" should come Third
        
        Based on "Our Natural Ordering Custom Logic", 
        which we had "implemented" in the "compareTo Method", 
        
        and that what we are doing here.. 
        after we sorted the "list", 
    
        We are just printing the "list" of the Students,
        e.g. 
        " 
            System.out.println("Students After Sorting : ");
    
            list.ForEach(student -> System.out.println(student.getAName());;
    
        by using the "ForEach" Constract of the "Streams" here behind, 
        we just printing the name e.g. " (student.getName), to see which one comes "First and Which One Comes Second",
    
        so, Let's run this Program 
        e.g. 
        "
        
        Result:
        
        Student After Sorting: 
        Jane
        Tom 
        John
    
        ", 
    
        So, this is how. it's looks like, "Jane" comes first, Because She Had A "RollNumber 1", 
        "Tom"  came Second because he had a "RollNumber 2", 
        and "John" came Third because hes "RollNumber was 3", 
    
        So, No-Metter How Many times we run this program, 
        we are going to get the "Collections" in the "Same Sorted Sequence", 
        and this is happeing because of the "compareTo implementation", 
        which we provided here. 
    
        e.g. 
        " 
        
            @Override
            public int compareTo(Student student)
            {
                return(this.RollNumber - student.RollNumber);
            }
        ", 
    
        Now Let's "Comment" this "implementation"
        e.g.
        "
//            @Override
//            public int compareTo(Student student)
//            {
//                return(this.RollNumber - student.RollNumber);
//            }
        ", 
    
        Let's see what's happens, 
    
        and we will remove this "comparable implementation as well" 
        e.g. 
        " 
            class Student implements Comparable<Student>
            {
    
            }
        "
    
        remove this "Implementation Comparable Interface" as well from here.. 
        e.g. 
        "
            class Student
            {
    
            }
        ", 
    
        we just created a simple "Student Class", 
        and Now we try to "Run this Sort", 
        Now we see that we get an "error" here e.g. " Collections.sort(list); "
        and if we "Hoove Over this Yellow Ballon", it's says that the "Method Sort" in Type Collection is Not Applicable, 
        with the "Argument" and "ArrayList" of "Student", 
    
        Java Deos Not Know How To Solve This, 
        so it's will force us to provide a sorted implementation, on the "Student" Class
    
        and the moment we provide comparable, e.g. "implements Comparable<Student>", implementation here,
        and we go back, to the Main Method Class,
        the error is Gone, 
    
        So, this also will force us, to "Provide Our Comparable Implementation", 
        Now we can use this for any kind of Collection Sorting As Well, 
        and when'ever we are doing this, 
        we must always to provide a " compareTo " implementation, 
        and Remember that Contract which we gave about greater than Zero, or Less Than Zero and Equals,
      
    
    */
    
}
