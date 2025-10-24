/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package StaticKeyWordsDemo;

/**
 *
 * @author pc
 */
class Student 
{
    static
    {
        System.out.println("The Name of the University is: ");
        System.out.println();
        
    }
    
    private String name;
    private int age;
    private String address;
    
    static int count = 0;
    static String college = "Mangosuthu University of Technology";
    

    
    public Student( String name, int age, String address)
    {
        this.name = name;
        this.age = age;
        this.address = address;
        
        ++count;
  
    }
    
    
    //@Param name the name set
    public void setName(String name)
    {
        this.name = name;
    }
    
    //@Param age the age set
    public void setAge(int age)
    {
        this.age = age;
    }
   
    //@Param address the address set
    public void setAddress(String address)
    {
        this.address = address;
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
    
    //@Return address 
    public String getAddress()
    {
        return address;
    }
    
    //Static Method 
    static void studentCount()
    {
        count += 1;
    }
    
    //ToString 
    @Override
    public String toString()
    {
        return ("The Name of the Student is : " + name + ", and the Age is : " + age + "and Address is : " + address);
    }
    
    
    
}
