public class Arthematic {
    public static void main(String[] args)  
    {
         // Arthemetic operators + , - , * , / , %  , += , -= , %= , /= , ++ , -- .
        int a = 10;
        int b = 5;
       int c = a+b;  // 15
       int d = a-b; // 5
       int e = a*b ; // 50
       int f = a/b ; // 2
       int g = a%b ; // 0

       System.out.println(c + " " + d + " " + e + " " +f + " " + g  );

       a +=a;
       b -=a;
       c %=e;

       System.out.println(a + " " + b + " " + c);

       //increment and decrement operators 

       int i;
       i = 10;
       i++;
       System.out.println(i);
       i--;
       System.out.println(i);

       int j = 0;
       System.out.println(j);
      
      System.out.println(j++); // 0 post increment.
      System.out.println(j); // 1

      System.out.println(++j); // 2 pre increment.
      System.out.println(j); // 2

      System.out.println(j--); // 2 post decrement.
      System.out.println(j); // 1
      System.out.println(--j); // 0 pre decrement.
      System.out.println(j); // 0 


      int k = 5;
      int l = k++; // l =k ; , k = k +1;
      System.out.println(l + " " + k);
      int m = ++k; // m = k+1;
      System.out.println(m + " " + k);


       


    }  

    
}
