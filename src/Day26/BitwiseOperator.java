package Day26;

public class BitwiseOperator {
    static void main(String[] args) {
        int a = 5;
        int b = 6;

       // System.out.println(a & b);
        System.out.println(a | b);
        System.out.println(a ^ b);
        System.out.println(~a);
        int n = 10;
       /* for (int i = 0; i <= 32; i++) {
            {
                n = n << 1;
                System.out.println(n);
                System.out.println();
            }*/
            System.out.println(n>>1);

            // cheacking the no is even or odd
           if((n&1)==0){
               System.out.println("No is even:");
           }
           else{
               System.out.println("No is odd:");
           }

           // cheacking the no is power of two or not

        int z= 15;
//           int count = 0;
//           while(z!=0){
//               if((z&1)!=0)
//               {
//                   count++;
//               }
//               //right shift to remove this bit
//               z=z>>1;
//
//           }
//        System.out.println("Set bit Count :"+ count);
//
           if((z & (z-1)) == 0){
               System.out.println("Power  of 2:");

           }
           else {
               System.out.println(" not a  power of two :");
           }

           // Swaping two no with the help of XOR operator
        int h =5;
           int k= 6;

           h = h^k;
           k= h^k;
           h=h^k;
        System.out.println(h);
        System.out.println(k );


        }

    }

