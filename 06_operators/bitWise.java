
public class bitWise {
    public static void main(String[] args) {
        // byte b = 2;
        // byte c = 3;
        // int d = b & c;
        // int e = b|c;
        // int f = b^c;
        // int g = ~b;
        // System.out.println(g);
        // System.out.println(f);
        // System.out.println(e);
        // System.out.println(d);

        // shift operation 

        // shift left different cases are studid in the note book.
        // byte x = 1;
        // x = (byte) (x<<6); // 64 
        // // x =(byte) (x<<7) // -128
        // // x = (byte) (x<<8) // 0 since byte is promoted into int and int and long is only used in shift operation 
        //  System.out.println(x);
        // int y = 1;
        // //y = y<<30; // 1073741824
        // y = y<<31; // -2147483648
        // y = y<<32; // y << 0;
        // System.out.println(y);


        // right shift

        byte a = 64;
        // a = (byte) (a>>1);  // 32 a>>1 = a/2 ; 
        byte b = -128; // -64 right shift copy msb of orginal bit so sign doens't change . unlike right shift with zeroes.
        b = (byte) (b>>1);
        b = (byte) (b>>1);

        System.out.println(a);
        System.out.println(b);

        // right shift with zeroes

        byte k = -128;
        k = (byte) (k>>>1);
        k = (byte) (k>>>1); // in byte it is promoted to int and perform the shift: -128 =  11111111  11111111 11111111 10000000 if k>>>1 then 01111111 11111111 11111111 11000000. the msb of int is inserted with dumb 0 not in the bite. and then it is stored in the byte.
        System.out.println(k);






       

     


        
        
    }    
}
