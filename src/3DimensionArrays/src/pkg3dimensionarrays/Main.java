/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package pkg3dimensionarrays;

/**
 *
 * @author pc
 */
public class Main 
{

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) 
    {
        // TODO code application logic here
        
        //Three squair boxes and we have created a variable name as ThreeDimensionArray
        int[][][] ThreeDimensionArray = 
        
        /*We start with the Outerbox Curly Braces as is, so this is there First Dimension
          since we don't have an official name for the First Dimension,
          We are going to use X - Axis,
          
        This is the First Position of X-Axis, its start at Zero Index,
        */
        { 
            
            /* Another Curly Braces start from here, 
               This is the Second Dimension
               since we don't have an official name for the Second Dimension,
               We are going to use Y - Axis. */
            { 
              
                /*These are the Third Dimension
                  since we don't have an official name for the Third Dimension,
                  We are going to use Z - Axis */
                { 
                    /* These are the Values. 
                       The index works with the same fashion its start at 0 Index based position,
                    */
                    //Index [0], Index [1], Index [2]
                    1,2,10 
                    
                    /*This will be X of Zero  = 1,
                      This will be Y of Zero  = 2,
                      And This will be Z of Zero 10
                    */
                },
                
                /*This is the Third Dimension
                  since we don't have an official name for the Third Dimension,
                  We are going to use Z - Axis */ 
                {
                    
                    /* These are the Values. 
                       The index works with the same fashion its say's 0 Index based position,
                    */
                    //Index [0], Index [1], Index [2]
                    3,4,11
                        
                    /*This will be X of One  = 3,
                      This will be Y of One  = 4,
                      And This will be Z of One 11
                    */
                } 
                    
            },// And the Second Dimension its ends here.
            
                
            /* Another Curly Braces start from here, 
               This is the Second Dimension
               since we don't have an official name for the Second Dimension,
               We are going to use Y - Axis. 
            */
            
            //Its start here Second Dimension 
            { 
                  /*These are the Third Dimension
                    since we don't have an official name for the Third Dimension,
                    We are going to use Z - Axis 
                  */ 
                {
                    /* These are the Values. 
                       The index works with the same fashion its say's 0 Index based position,
                    */
                    //Index [0], Index [1], Index [2]
                    5,6,12
                        
                    /*This will be X of Zero  = 1,
                      This will be Y of Zero  = 2,
                      And This will be Z of Zero 10
                    */
                },
                
                  /*These are the Third Dimension
                    since we don't have an official name for the Third Dimension,
                    We are going to use Z - Axis 
                  */
                {
                     /* These are the Values. 
                       The index works with the same fashion its say's 0 Index based position,
                    */
                    //Index [0], Index [1], Index [2]
                    7,8,13
                } 
            } 
                
        }; //Close OuterBox Curly Braces, This is the End of the First Dimension.
           // As we used it as X-Axis.
        
        //[1] its at X Position, [0] its at Y Position, [1] its at Z Position
        System.out.println(ThreeDimensionArray[1][0][2]);  
        /*
        We are trying to Access the Value which is at Zero at X position,
        First Y - Poisition and Second Z position. 
        */
    }
}
        
    
