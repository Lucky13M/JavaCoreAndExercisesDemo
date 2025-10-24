/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package EncapsulationDemo;

/**
 *
 * @author pc
 */
public class EncapsulationClarification {
    
    /*
        "Encaplualtion"
        Let's get started with "Encapsulation" 
        so, again let's understand what's is Encapsuation"/"Encapsulation", 
        Let's understand what's is encapsulation in general, and then we will apply the concepts to java, 
        
        "Encapsuation", if we just try to break this word it's : 
        "En Cpsul ation" , to make it more visual, 
        `
        we see a word called "Capsul" here.. 
        if we try to imagine the "Capsul", why do we create that, and what is the concepts of the "Capsul", 
        so, "Capsul" try's to pack lot's of things inside a small tube like shape,  
        and the concepts of encapsulation sort of inspired from that, 
        not exactly  or literary, but that the basic idea of this salute word which is call "Encapsulation", 
    
        so, an "Encapsulation" basically means to Restrict Accessing The Properties of Class to the Outside World,
    
        if we want to protect the "Properties" of our Class, 
        How do we do that? 
        
        We do that with the Help of Concepts called "Encapsulation", 
        so, this is a sort of a "Security" feature,
        
        we can think of it, as a "Security" feature, 
        that we want to "protect" the properties of our class, 
        and we will use "Encapsulation" to "protect" the properties, 
        how we implement an "Encapsulation",
    
        Let's have a look at that.... 
    
        So, the Basic Idea is to "Encapsulate" The "Objects" 
    
        create a sort of a "Capsul" around the Objects, which can provide a "protection" Layer,
    
        and we will define how the outside world is going to "Access" the properties of the class if needed, 
         
        we created a simple class here.. 
    
        we created a "Student" class,
    
        public class Student
        {
            defining the properties... inside here.. 
        }
    
        and we created three different properties, of this particular class, 
    
        e.g 
    
            private String name;
            private int age; 
            private String address; 
    
        which name of the Student, address of the Student, and age of the Student, 
        as we see intentionally we have used the Key Word "private" infront of these "properties", 
        and that is the first thing we need to do, 
        to implement an "Encapsulation" on our Objects, 
        that we Hide on the "properties" from Outside the World, 
        
        remember the moment we make anything as "private", 
        only the Class which is a Student Class it'self, can see these variables or these "properties",
        Nothing Outside the "Student" Class will be able to Access the name, the age or the address, 
        directly from the Student Class, it's not posssible, 
        that the Whole Idea of Making Private, Because we don't want the Outside World To Access These "Properties", 
        so, we make those properties as "private", 
    
        Then we create a "Construtor Method", 
    
        e.g.
    
        public Student(int age, String name, String address)
        {
            this.name = name;
            this.age = age;
            this.address = address;
        }
        the Constructor Method Has To Be Public, so that anybody can "Initialize" a Student Object, 
        because we wanted the Object to be accessable, 
        remember so, we want the Object to be accessable, 
    
        but we want the Restriction on the Access, Of The Properties of the Object, 
        and these are the "properties" of the objects:
        
        e.g. 
        "   private String name;
            private int age; 
            private String address; "
            
        so, we have retricted them by making it them "private",
        but that deosn't solve the problem, 
        because they will be some "Inligitimate Consumers" of this "Student" Object,
        which should not be having access to the "Student Properties", 
    
        but they will also be some "Legitimate Consumers" of the "Student" Object,
        which should be having access to the "Properties of the Student", 
    
        for example, 
        The PayRoll Application will need an access to these: 
        e.g. 
        "   private String name;
            private int age; 
            private String address; "
    
        particular "Properties", 
    
        The Examination Appication will require access to these "properties", 
        so how do we do that?, 
    
        We create "getters", we 
        because they start with a Key Word e.g. " get ",
        so, we create a "getter" method e.g. " get() ", for each of the "property" 
        
        we create a method call as " getName() ", and this is a naming conviction that the Java Promote, 
        that we write "get" then we write the name of the "property" in "carmel-case" e.g. " getName() ", 
    
        and this "getName()" "property" is suppose to "return" the name "property" of this particular Object, 
        and here we say " return name; ", 
        so, we returning the "name" which is being stored by the "Current Student Object", 
        when'ever somebody calls "Student Object dot getName() ", 
    
        and this is a way we have "Restricted The Access of this Particular Object as well" 
    
        e.g. 
        "
        public String getName()
        {   
            return name;
        }
        "
    
        so, remember we have made it "private", so that nobody can access it, 
        and then we define our own way, 
        which providing access to the main "property" of this particular class, 
        now if anybody want'e to access the "Name Value" of the Student Object, 
        there is only one and one way to that which via calling "getName()", 
        so, we have provided "Restrictions" and also provide "Descriptive Guidance",  
        On how we are going to expose the "properties" of the class, 
        that the second thing which we need to do,  to implement correct form of an "Encapsulation" on our Object, 
        that is to provide the "getter" Methods with the right visibility, 
        
        we want to make them "public" so that anybody can call them,
        but since we are governing what's is written inside the method, e.g. " return = name; "
        so, we have full control on what's kind of exposure we want to give for this kind of "property",  
    
        similary  we create a "getter" for age, calling " getAge()", 
        return the age, e.g. " return = age; ", 
        e.g. 
    
        public int getAge()
        {
            return age;
        }
    
        public String getAddress()
        {
            return = address;
        }
        
        so, that the basic idea of "getters",  
    
    
        "Setters"/"Set" Method
    
        Now after we have created the Object,
    
        they might be used cases where somebody needs to "@Override" the "Values" of the "properties", 
        like "name", "age", or "address", 
        what's if the "Student name wasn't correctly mentioned"?
        when we call the "Constructor" Method,
        Now they want to "Override" the "name" or "fix the name",
        so, basically we have to "Replace" the existing "Value" of "name" with a new "name",
    
        so, in that case we need to provide what's we call as "setters", 
        and we start with "set" that is why we call them "setters",
         
        and we follow the same kind logic that we provide the "setters", 
        for all the "properties of our "Student" Class, 
        
        so, we had Three/3 "properties", 
        which where "private String name", "private int age" and "private String address",
        and we provided the "setters" for all the 3 of them, 
        
        so, how do we provide that, 
        we again make as "public" because we want the "Outside World" to "Access" this "setter" Method, 
        to "Override" the "Values" of the "name", and also,
        this Method is NOT going to Return Anything so is going to be "void",
        so is going to be "void", 
        and then we write the name of that Method which starts with "set",
        and then the "property name" in "carmerl-cace", example " setName", 
        and then we provide a new "Value", 
        which should be a "New Value", this is the  e.g. " String name ", 
        and this is the "Value" which should "Replace" the existing "Value",
        so, what'ever new "Value" we want to supply, 
        to supply that as the "Argument of the Setter Method,
        e.g. 
        " (Data Type and a temporary variable name) ", e.g. " (int name) ", 
        or set age, e.g. " (int age) ", and also set address e.g. " (int address) ", 
        
        example:
        "
         public void setName(String Name)
        {
            this.name = Name();
        }
        ", 
    
        and then we write this particular line, which say's, 
        " set the current name property of this particular object, 
          with the name which is coming in from the argument"  
        
        remember this "this." represent the current object property, 
        so, what'ever is the Current Object Property Value of The Name is", 
        it's just "Override" the "Value" with that "Argument" comming in, 
        e.g.
        " this.name = Name; ", 
        
        we also to do the same thing with the age and method, 
        when we want to change the age value inside the private object property, 
        e.g. 
        "
        public void setAge(int age)
        {   
            this.age = age;
        }
        "
    
        when also want ot change values of address, 
        e.g. 
        "
        public void setAddress(String address)
        {
            this.address = address; 
        )
        "
    
        So, this is how we are going to provide "Stetters" and "Getters" Methods, 
        so, they can also be generated on "Source" options of "menu items of NetBeans", 
        and and it's will give us a lists of fields which are avaiable to be having getters and setters,
        as it's going to these methods automatically, 
        sometimes we don't need even to write it,.
        and this is the power of the smart IDE's, 
        
        Let's just Revert on Whats's we did here, 
    
        So, we Created everything on the "properties" as "private" the Objects Properties, 
        e.g. 
    
        "   private String name;
            private int age; 
            private String address; 
        "
    
        We also Control the "Objects Properties" on How they are going to get Initialized by doing a Construtor Method, 
        e.g. 
    
        public Student(String name, int age, String address)
        {
            this.name = name;   
            this.age = age;
            this.address = address;
        }
        
        And we define how we want to "Replace the "Values", 
        by providing "Setters", 
        e.g.
    
        "
    
        public void setName(String Name)
        {
            this.name = Name();
        }
    
        public void setAge(int age)
        {
            this.age = age;
        }
    
        public void setAddress(String adde)
        {   
            this.address = address; 
        }
    
        "
     
        And We Define How we want the "OutSide World" to "Access" our propeties, 
        e.g. 
    
        "
        public String getName()
        (
            this.name = name; 
        }
    
        public int getAge()
        {
            this.age = age;
        }
    
        public String Address()
        {
            this.address = Address;
        }
        ", 
        
        The first thing we need to is to create a "@Override" Annotation,
        before we start creating a "toString()" Method 
        We creating a "toString()" that will print all the values from these above created method, 
        remember we will use "Getters and Setters" Methods, 
        with "toString" Method to return all the inserted values in a raw 
    
        public String toString()
        {
             return ("Student name is: " + this.getName() + ", age is: " + this.getAge() + " and address is:  "+ this.getAddress());
        }
        
    
        A statement with public static void main, 
    
        public static void main(String[] args)
        {
            Student student1 = new Student("Lucky", 35, "K458 Sigonyela Road, SA);
            
            System.out.println(student1.getName();
            System.out.println(student1.getAge();
            System.out.println(student1.getAddress();
        }
        So, we have a full control of a "Class" now, 
        we Control the "Visibility", 
        we Control on How they going to get Initialized, 
        Control on how proteties are going to be over written or "Set"/"Setter",
        and we Control on how the propeties are going to be "return", using "get"/"Getters", 
        
    
        So, we have a Complete Control of the "Class", 
    
        so, we have created a perfect "Encapsuation / Encapsulation / Capsul ", 
        a perfect form of encapsulation in this "Class", 
        and this is how we get implement an "Encapsulation". 
 
    
    */
    
}
