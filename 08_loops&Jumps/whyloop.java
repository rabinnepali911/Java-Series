public class whyloop {
    public static void main(String[] args) {
        // why loops are required 
        // suppose we want to print number from 1 to 10.
        

        // without loop 
        int i = 1;
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        System.out.println(i++);
        // this is what we learned from our previous classes.
        // or 
        System.out.println(1);
        System.out.println(2);
        System.out.println(3);
        System.out.println(4);
        System.out.println(5);
        System.out.println(6);
        System.out.println(7);
        System.out.println(8);
        System.out.println(9);
        System.out.println(10);
        // but if we had a work that requires 1k  or 100k iteration than this would have been impossible / very inefficient.
        // so loops comes in play for such work.

        // while loop
        int j = 1;
        while(j<=10){
            System.out.println("Output from while:" + j);
            j++;
        }

    }
}
