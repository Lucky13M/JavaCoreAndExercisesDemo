/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StaticKeyWordsDemo;

/**
 *
 * @author pc
 */
class StaticKeywordMainMethodForStudents 
{
    
    public static void main(String[] args)
    {
        System.out.println(Student.college); 
        
        System.out.println();
        
        Student student1 = new Student("Lucky", 35, "08 Indus Road, Copeville");
        Student student2 = new Student("Tiana", 9, "1437 Mhlelembane Road, Sweetwaters");
        Student student3 = new Student("Amanda", 35, "1437 Mhlelembane Road, Sweetwaters");
        Student student4 = new Student("Wonke", 35, "1437 Mhlelembane Road, Sweetwaters");
        
        student1.toString();
        student2.toString();
        student3.toString();
        student4.toString();
        
        System.out.println(student1.toString());
        
        System.out.println(student2.toString());
        System.out.println(student3.toString());
        System.out.println(student4.toString());
        
        System.out.println();
      
        System.out.println("The Total Number of Students is : " + Student.count);
        
        System.out.println();
        
        
    }
    
}
