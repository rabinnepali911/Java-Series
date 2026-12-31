public class loops {
    public static void main(String[] args) {
        
        // while loop syntax

        /*
            while(expression)
            {
                //code
                
            }
        */

        int i = 10;
        while(i>=1) // boolean -> true / false.
        {
            System.out.println("Inside while loop: " + i);
            i--;
        }

        // do while loop

       /*
        it has a very specific use
        - menu item selection.
         1. play game.
         2. return to saved game.
         3. exit.

         so it atleast runs one time.
       */
        int j =1;
        do{ 
            System.out.println("Inside do-While loop:" + j);
            j++;
        }
        while(j<=10); // boolean -> true / false.

        // For loop syntax

            /*
                for(initialization variable ; conditional statement ; increment / decrement condition ; )
                {
                    // code.
                }
            */

        
        for(int k =1; k<=10; k++) // boolean -> true / false.
        {
            System.out.println("Inside for loop: " + k);
        }


        // In addition we have for - each loop. we will learn about it after array and object.
    }

    
}
