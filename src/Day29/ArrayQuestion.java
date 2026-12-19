package Day29;

import java.sql.SQLOutput;

public class ArrayQuestion {
    static void sortArrayof0and1(int []arr){
        int n = arr.length;
        int i = 0;
        int j=n-1;
        while(i<=j){
              if(arr[i]==0)
            {
                i++;
            } else if (arr[j]==1) {
                j--;

            }

           else if(arr[i]==1&&arr[j]==0)
            {
                arr[i]=arr[i]^arr[j];
                arr[j]=arr[j]^arr[i];
                arr[i]=arr[i]^arr[j];
              i++;
              j--;
            }
                }



//        int count = 0;
//        for(int i= 0; i<n;i++)
//        {
//            if(arr[i]==0){
//                 count++;
//            }
//
//
//        }
// for(int j=0;j<count;j++){
//     arr[j]=0;
// }
//        for(int j=count+1;j<n;j++){
//            arr[j]=1;
//        }


        for(int k: arr){
            System.out.println(k);
        }
    }


    static int MissingNumber(int[]arr){
        int xorSum = 0;
        for(int n : arr)
        {
            xorSum = xorSum^n;
        }
        int n = arr.length;
        for(int i= 0; i<=n;i++){
            xorSum = xorSum^i;
        }
        return xorSum;
    }
    static int findUniqueElement(int [] nums){
        int xorSum = 0;
        for(int n: nums){
            xorSum = xorSum^n;
        }
        return xorSum;
    }
    static void main(String[] args) {
        int []arr ={0,0,1,0,1,0,1};
        sortArrayof0and1(arr);
        int []brr ={10,1,9,14,4,11,5,13,12,6,7,8,3,2 };
        System.out.println( MissingNumber(brr));
        System.out.println(findUniqueElement(arr));
        }
    }

