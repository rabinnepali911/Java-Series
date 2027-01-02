public class array {
    public static void main(String[] args) {
        // Array declaration.
        int[] rollNo;
        // Array defination.
        rollNo = new int[3];

        // inefficient way of defining and retriving array elements. 

        rollNo[0] = 101;
        rollNo[1] = 102;
        rollNo[2] = 103;
       
        System.out.println(rollNo[0]);
        System.out.println(rollNo[1]);
        System.out.println(rollNo[2]);

        // defining and retriving array using loop.

        int[] employeeId = new int[10];

        int ids = 201;

        // defining array using loop.

        for(int i = 0; i<10;i++){
            employeeId[i] = ids;
            ids++;
        }

        // retriving array element using loop
            int j =1;
        for(int i =0 ; i<10;i++){
            
            System.out.println("Employee " + j + " ID = " + employeeId[i]);
            j++;
        }

        // another way to defining array.

        int[] sId = new int[] { 101, 102,103,104};

        for(int i =0; i<sId.length;i++){
            System.out.println(sId[i]);
        }

        // what is .length ?
        // .length is the property(field) of array which return the size of an array.
        System.out.println(sId.length);


        // another way of defining array.

         int[] examRollNo= {81020235, 81020236,81020237 };

         for(int i =0; i<examRollNo.length;i++){
            System.out.println(examRollNo[i]);
         }

         // index out of bound exception.
         // this will throw the index out of bound exception because array index 4 doesn't exist in examRollNo .
        //  System.out.println(examRollNo[4]);

        // other way to declare array 

        int num[] = new int[3]; 
        //this is also the valid method of declaring array.
        num[0] = 121;
        System.out.println(num[0]);


        int num1[] = {11 , 22 , 33 }; 
        System.out.println(num1[1]);

     
       
        
        

    }
}
