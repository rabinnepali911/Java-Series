public class switching {
    public static void main(String[] args) {
        // swtich statement.
        // almost same as if - else - if ladder but is more optimized.

        // int i = 1;
        // switch(i)
        // {
        //     case 1:
        //         System.out.println("i is 1");
        //         break;
        //     case 2:
        //         System.out.println("i is 2 ");
        //         break;
        //     case 3:
        //          System.out.println("i is 3");
        //          break;
        //     default : 
        //         System.out.println("i doesn't fall under scope.");
        //         break;
        // }

        
        int i = 1;
        int j =2;
        switch(i)
        {
            case 1:
                switch (j)
                {
                    case 1:
                        break;
                    case 2:
                        break;
                }
                break;
            case 2:
                System.out.println("i is 2 ");
                break;
            case 3:
                 System.out.println("i is 3");
                 break;
            default : 
                System.out.println("i doesn't fall under scope.");
                break;
        }
    }
}
