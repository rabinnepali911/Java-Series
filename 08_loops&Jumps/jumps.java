public class jumps {
    public static void main(String[] args) {
        // jump statement have two types : break , continue.

        // use or break and continue.

        // for(int i = 1; i<=20; i++)
        // {

        // if(i==5)
        // {
        // System.out.println(i + " is skipped.");
        // continue; // skips the true value i.e 5 .

        // }

        // else if(i==10)
        // {
        // break; // break the condition.
        // }

        // System.out.println(i);
        // }

        // eg : wether a number is prime or not?

        // int i;
        // int p = 1;

        // if (p <= 1) {
        //     System.out.println(p + " is not a prime number.");
        // } else {
        //     for (i = 2; i < p; i++) {
        //         if (p % i == 0) {
        //             System.out.println(p + " is not a prime number.");
        //             break;
        //         }
        //     }
        //     if (i == p) {
        //         System.out.println(p + " is the prime number.");
        //     }
        // }


        // continue use

        //  odd number using continue.

        for(int i=0;i<22;i++)
        {
            if(i%2 ==0)
            {
                continue;
            }
            else{
                System.out.println(i);
            }
        }

        // even number using continue.

        for(int i=0;i<22;i++)
        {
            if(i%2 !=0)
            {
                continue;
            }
            else{
                System.out.println(i);
            }
        }


        // labels here we can put label like outer , innter and use it with break to direclty get out of the outer loop instead of just one.

        // outer: for(int i =1;i<=5;i++){
        //    inner: for(int j = 1; j <=i ; j++)
        //     {
        //         System.out.print("*");
        //         if(j==2){
        //             break outer;
        //         }
        //     }
            System.out.println("");
        }
        //  outer: for(int i =1;i<=5;i++){
        //    inner: for(int j = 1; j <=i ; j++)
        //     {
        //         System.out.print("*");
        //         if(j==2){
        //             continue outer;
        //         }
        //     }
        //     System.out.println("");
        // }


        // code block with lable and without label
        // without label

        {
            // code
        }

        // first: {
        //     second: {
        //         System.out.println("hello world.");
        //     }
        // }

    } 
// 
// }