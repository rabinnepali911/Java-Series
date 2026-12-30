public class logical {
    public static void main(String[] args) {
        int a = 11;
        int b = 22;
        int c = 23;
        // both does short circuiting.
        boolean check = (a>b) && (b<c) ; // both condition true -> return true. even one condition is false -> returns false.
        boolean check1 = (a>b) || (b<c); // aleast one conditon is  true -> returns true . both is false -> return false.

        // bitwise operator (avoid short circuting.) other work are same.(interview type question. )
        boolean chec3 = (a>b) & (b<c) ; 
        boolean check4 = (a>b) | (b<c); 

        System.out.println(check);
        System.out.println(check1);
        System.out.println(chec3);
        System.out.println(check4);

    }
    }

