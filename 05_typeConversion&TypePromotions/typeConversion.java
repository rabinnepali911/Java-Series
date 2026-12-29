public class typeConversion {
    /*
    
There are two types of type conversion:
1)implicit (Automatic conversion from narrow data type to wider data type. )
2)explicit (Manual conversion from wider to narrow. )
*/
public static void main(String[] args)
{
    int i = 300;
    byte b ;
    b = (byte) i;
    System.out.println(b);

    // output will be (after truncate) 44  because only 8 bits can be stored in byte. other mcb bits will be discard simultanusly.

    char c ='a';
    int alpha;
    alpha = c;
    System.out.println(alpha);

    // output : 97 how? because c holds the numeric value equvalent to a in unicode. that is what stored in the alpha and displayed. 

    // truncating conversion.
    float f = 8.125f;
    int num;
    num = (int) f;
    System.out.println(num);

    //output = 8 . decimal part is truncated.

    double d = 11.125;
    int num2 ;
    num2 = (int) d;
    System.out.println(num2);



    // Automatic type promotions 
    byte b1 = 50; 
    // b1 = b1*2; this cause an error becuase b *2  i.e 100 is automatically promoted into int variable as we know it's narrow conversion so we need to perform it manually.z 
    b1 = (byte) (b1 *2);
    System.out.println("example of automatic type promotion :" + b1);

}

}
