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
}

}
