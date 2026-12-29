public class floatdlb {
    public static void main(String[] args)
    {
        float f = 8.125f;
        float f1 = 0.7f;
        System.out.println(f);
        System.out.println(f1);
        System.out.println(f1 + "" + f);
        //written a note in obsidian about how sout(f) gives exact value but f1 doesn't. \
        System.out.printf("%.23f" ,f1);
    }
}
