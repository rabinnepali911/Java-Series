public class varabiles {
    public static void main(String[] args){
        // Integers --> byte , short , int , long ;

        // binary , octal , hexadecimal , decimal 

        //binary
        byte bin = 0b101;
        System.out.println(bin);

        // octal ( cananot wirte number greater than 7 : initial 0.)
        byte octal = 05;
        System.out.println(octal);

        //Hexadecimal 0-15 : 0x ;
        byte hexa = 0Xf;
        System.out.println(hexa);


        byte num1 = 11;
        short num2 = 1111;
        int num3 = 372937;
        int result;
        long comaReplacement =98_234_434;
        System.out.println(comaReplacement);
         result = num3 + num1 + num2;
         System.out.println("The sum of three numbers are:" + result);


         // real number --> float , double;
         float deci1 = 4.343f;  // single precision 
         // simple way
         double deci2 = 4.3232; // double precision 
        //scientific way
        double deci3 = 6.022e23;
        System.out.println(deci3);

         System.out.println("Real numbers are: " + deci1 +  " and " + deci2);

         // character
         char res = 'p';
         System.out.println(res);

         // boolean 
         boolean isPass = true;
         System.out.println(isPass);
         
    }
}
