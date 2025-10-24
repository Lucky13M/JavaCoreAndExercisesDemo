/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package dowhileloop.CollectionsInJava;

/**
 *
 * @author pc
 */
public class CollectionsInJavaPart2 {
    
    public static void main (String[] args)
    {
        /*
        
            As we covered about the "Interfaces" part1 of the Collection,
            and we also understood about the bit about the "Abstract Classes",
            even though we not going use "Abstract Classes" in much details in the programms, 
    
            Let's get started with discussing the "Concrete Classes" in the Collections Frame Work,
            in the previous session, we talk about, the interfaces part of it,
            where did discussed about "Set", the "List", and the "Queues",
            and we also touched a bit  upon the "Abstract Classes",
            
            as we mentioned earlier we don't need to general use these "Abstract Classes",
            directly on our java programm, but we must be aware that they exist.
        
            As we saw multiple kind of arrows on the Hieracy, 
            these "Arrows" means if the arrows goes from bottom to top, 
            it's means this particular element "TreeSet" "from bottom" is the type of a parent,
            is basically a denoting a Parent, Child kind of relationship,
        
            e.g we see "TreeSet" is basically a "NavigableSet",
            and also extends "AbstractSet", which extends "Set",
        
            so, similary we can see all kind of complex relationships here, 
            and generally we don't need to remember all of those,
            we only need to remember the few, and those few are basically, easly  can be spotted,
        
            for example, when'ever we see a "TreeSet" it's means its basically a type of "Set",
            when'ever we see a word called "LinkedList" it's means that it's the type of "List",
            and wh  en'ever  we see a word called "Queue", than it's means it is type of "Queue",
        
            so, Let's understand the these "Classes",
        
            Let's go to the "List" "Interface",
            So, we can see "List" "Interface" has the relationship with the "AbstractList", 
            and from the it's goes down to "ArrayList",
            
            "AbstractList" 
            "AbstractList has another "Child" which is called "AbstractSequentialList", 
            (which is another "AbstractClass"),
        
            and which has a "Concrete Class" which is called "LinkedList",
        
            So, Let's understand these Two Collections or These Two Types of "List's",
            it's "LinkedList", and "ArrayList".
        
            "ArrayList"
        
            So, when we talk about "ArrayList", let's undetstand this, 
            we already have covered "Arrays", so what are "ArrayList",
            they are very similar to "Arrays", in a way that, 
            they are also index based collections,
            so we can store elements and
            access them based on the index position,
            starting from zero, going till the length minize one e.g (length - 1) index, 
            and this is an ordered collection, 
            we can access the elements only in a predefined sequency, 
            it's can totally accept duplicate as well,
            and these are properties that also applicable to "Arrays",
            the differetiation factor here is, that "ArrayList",
            is the "Dynamic Array", it's not a "Static Array",
            
            if we remember when we talk about "Arrays", 
            we have to initialise it or we have to specify a fixed size of it, 
            while we initialise it,
            want's we have initialized the "Array" size,
            we can not change the "Array" size,
            it's is static, it's is fixed, 
            so, if we created an "Array" of elements 10, 
            and we are trying to store 11 elements, 
            we are going to get an error, 
            of "Array" index mount of exeption,
        
            But incase of "ArrayList",
            it's "Dynamically" update it's size,    
            based on the number of elements stored,
            which can still initialized it with some initial size, 
            let's say we initialized an "ArrayList", 
            and we say that we want to initialize with the size of 10 elements,
            it's ok, but the moment, we try to store the 11 elements,
            "ArrayList" is going to "Dynamically" update it's size,
            from 10 to something else, 
            so it's will keep updating it's size, 
            based on the number of elements, which are comming to the collection, 
            that the whole property of "ArrayList"
            `
            So, remember it's used in the cases, when we have an ordered collection to store, 
            and we want to access them, 
            based on the index,
            and we want a dynamic update of the site.
            
            There is also "LinkedList",
        
            this is also a type of "List", 
            it's has a little different properties than "ArrayList",
            incase of "ArrayList", it's was an index based collection, 
            we access elements based on the indexes,
        
            but on "LinkedList" we access the elements based on previous and the next elements,
            that pretty much work...., 
            so an item can only be access in a particular sequency,
            from starting fromhead to the tale, 
            and we talk about "LinkList", the idea is that
            we have to an element, which have a data    
            and we also have apointer, or basically a reference, 
            and that reference will be pointing to the next element in the "LinkList",
            similary the next element, will store the value that show data, 
            and it's will store a reference to the next element,`
        
            e.g
            so, we can see if we go to the "fifth"/"5" element, 
            we cannot directly say "LinkList" of 5 / LinkList[5],
        
            the way we can say this in "ArrayList" / "ArrayList[5]", 
            because "ArrayList", is an index based position or list, right,
            so we can access the zero at element / index[0], or 
            the fifth element / index[5], or the ten element / index[10], girectly, 
            just in one line or one goal,
        
            But incase of "LinkList", we cannot access the "fifth" / 5 element,
            or the last element of the "LinkList" directly,
            
            so, we have to start from the first element, 
            and keep jumping the references, 
            than we reached the last element, 
            that the property of "ArrayList",
            
            Now let's talk about "Set",
            
            A type of "Set" which is not mentioned here is, "HashSet",
            which is a very porpular type, 
        
            so, a "Set" generaly has two porpular types,
            
            "HashSet" and "TreeSet",
        
            "HashSet"
        
            So, let's talk about both of those,
            if we talk about "HashSet", 
            the proparty is that, it's will inherence the properties of "Set",
            which that element should be "Unique", that good, 
        
            but along with that "HashSet" will not remember or onner,
            the order in which the elements are inserted into it,
            
            e.g
            it will, let's we insert 20 or 15 elements inside "HashSet",
            and then if we try to iterate over the "HashSet" everytime,
            the order in which the elements are accessed and printed will be different,
            everytime the order of accession will be different,
            everytime the way in which the elements are access, the order will be different,
            and we cannot predet that, and that the property of "HashSet"
            
            "TreeSet"
            
            incase of "TreeSet".
            we can have a sort of fixed order, and the "TreeHierachy",
            so. the "TreeHierachy", so if we know about data structure,
            from the data structure ........ section.
            we would already would know what's a "Tree" look like,
            basically it's has root and it's has child,
            
            Basically the whole "Collestion" frame in Java, that is the "Tree" as well
            
            so, when'ever we have to store the values in a "Tree" fashion,
        ````where we can navigate through the parents and childs,
            than we would used the "TreeSet
            
            
            
        
            
            
            
        
            
        
         */
    }
    
}
