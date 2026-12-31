public class test {
    public static void main(String[] args) {
        
        for(int x =1 , y = 1 ; x<=10 && y <=50; x++ , y+=2)
        {
            System.out.println(x*y);
        }
        
        for(int x =1 , y = 1 ; x<=10 || y <=50; x++ , y+=2)
        {
            System.out.println(x*y);
        }
    }
}
