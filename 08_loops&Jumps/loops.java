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

        // variation of for loop expressions. 
        // this is valid.
        // for(int l = 1; ; l++)
        // {
        //     System.out.println(l);
        // }

        // this is also valid.
        int n = 1 ;
        for(;n<10;n++)
        {
            System.out.println(n);
        }

        // this is also valid 

        for(int o = 1; i<=10; )
        {
            System.out.println(o);
        }

        // this is valid

        // for ( ; ; )
        // {
        //     // code
        // }

        // comma seprated variation.

        for(int x =1 , y = 1 ; x<=10 && y <=20; x++ , y+=2)
        {
            System.out.println(x*y);
        }


        boolean b = true;
        for(int k =1; b == true; k++)
        {
            if(k == 12)
            {
                b = false;
            }
            else
            {
                // some code /action .
            }
        }
        

        // important note : for initialization we should not use byte , or short becuse java compiler will auto promote to int .so we always use int or long. 

        // In addition we have for - each loop. we will learn about it after array and object.
    }

    
}
