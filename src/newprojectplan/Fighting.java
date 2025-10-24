/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package newprojectplan;
import java.util.Random;
import java.util.Scanner;

/**
 *
 * @author pc
 */
public class Fighting {
    
    public static void main(String[] args)
    {
        //First of all we going to read the attribute of Me and the Monster 
        
        /*This is the Monster Attribute
        We are reading in numbers, this is the tool for reading numbers, then we create Scanner and always import*/
        Scanner sc = new Scanner(System.in);
        
        System.out.println("We reading Attack Points of a Monster");
        //The variable name will be MonsterAttackPoint and we reading from the user/Monster
        int MonsterAttackPoints = sc.nextInt();
        
        System.out.println("We reading Attack Defence Points of a Monster");
        int MonsterDefencePoints = sc.nextInt();
        
        System.out.println("We reading Attack Damage Points of a Monster");
        int MonsterDamagePoints = sc.nextInt();
        
        System.out.println("We reading Attack Life Points of a Monster");
        int MonsterLifePoints = sc.nextInt();
        
        /*The attribute of ME
        For ME the code will be the same as it was for the Monster before
        We continuing reading in numbers,but now these for ME*/
        
        System.out.println("We reading My Attack Points");
        //The variable name will be My Attack Point and we reading from the user/Monster
        int MyAttackPoints = sc.nextInt();
        
        System.out.println("We reading Attack My Defence Points");
        int MyDefencePoints = sc.nextInt();
        
        System.out.println("We reading Attack My Damage Points ");
        int MyDamagePoints = sc.nextInt();
        
        System.out.println("We reading My Attack Life Points");
        int MyLifePoints = sc.nextInt();
        
        /* After all of reading the attribute,
        we start the fighting rounds,
        
        The first think that we need to decide, 
        is that who will be the first attacker?,
        FOR THIS WE WILL DO A COIN-TOSS, IN THE 
        PROGRAM FOR THAT WE WILL USE A RANDO NUMBER GENERATOR
        And his random number generator will generate us a number
        in this case we, would have to decide which parts it's start,
        
        We need NOT A NUMBER but a BOOLEAN VALUE,
        
        So, if (TRUE) is generated, then one of the part will attack,
        And then if (FALSE) generated the other part attacks.
        
        FIGHT (ONE ROUND):
         - Attacker is chosen randomly (coin - toss)
         - Attack Point = 2 Dice? Enemy's Defence Points
         - Attack hits defender, so life points decreased by damage,
         - Otherwise missing - the Attacker is not successfully!
        
        The first thing that we don't know is how to generate numebers,
        
        So, let's create the Random Number Generator
        Since Random it's tool, we will import from java utulities.
        
        */
        
        Random RNGenerator = new Random();
        
        /* So, with this Random Number Generator
           We create a BOOLEAN value,
           This Boolean Value will determine which part will attack,
           we create the NextBoolean() value randomly*/
        
        boolean attacker = RNGenerator.nextBoolean();
        
        //That means if the Attacker is TRUE
        if(attacker)
        {
            System.out.println("I attacked");
            
            /*And whats is needed is to roll 2 dice, 
            therefore we will generate another Random Number/Value
            
            If you write 6 inside the parentesis of nextInt() method
            that means this function will return random value between 0 to 5
            
            We can also add 1 to the value, into 0 to 5 numbers and then 
            we get 0 to 6 Random Numbers and this is a normal time.
            
            */
            
            /* So,I add 1 to the value.
               So we need two dice*/
            
            int dice = RNGenerator.nextInt(6) + 1 + RNGenerator.nextInt(6) + 1;
            
            /* And according to rules the attack value will be by
               the */ 
            int attackValue  = MyAttackPoints + dice; 
            
            System.out.println("My Rolled values of Dice:" +" "+ dice);
            
            System.out.println("My Attack Value: "+" "+ attackValue);
            
            //And then we will decide wheather My Attack was successful on not
            if(attackValue > MonsterDefencePoints)
            {
                System.out.println("My Attck was Successfuly!");
                MonsterLifePoints = MonsterLifePoints - MyDamagePoints;
                System.out.println("Monster Remaining Life its "+" "+ MonsterLifePoints);
            }
            else
            {
                System.out.println(" My attack value was not Successfuly!");
            }
        }
        else
        {
            System.out.println("The Monster Attacked");
            int dice  = RNGenerator.nextInt(6) + 1  + RNGenerator.nextInt(6) + 1;
            int attackValue =   MonsterAttackPoints  + dice;
            
            System.out.println("The Monster Rolled Dice" + " "+ dice);
            System.out.println("The Monster Attack Value its "+ " "+ attackValue);
            
            if(attackValue > MyDefencePoints)
            {
                System.out.println("The Monster attack was Successfuly!");
                MyLifePoints = MyLifePoints - MonsterDamagePoints;
                System.out.println("My Remaining Life Points its "+ " "+ MyLifePoints);
            }
            else
            {
                System.out.println("The Monster was not Successfuly!");
            }
        }
    }     
 } 
        
        
        
      
