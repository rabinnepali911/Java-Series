

public class typePromotionRule {
    public static void main(String[] args)
    {
        byte b = 22;
        short s =1024;
        char c = 'a';
        int i = 50000;
        float f = 11.22f;
        double d = .2323;
        double result = (f*b) + (i/c) - (d*s);
        System.out.println((f*b) +"+"+ (i/c)+"-" + (d*s));
        System.out.println("result " + result);

    }
}
