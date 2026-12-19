package Day28;

import java.security.Key;
import java.util.HashMap;

public class ArrayProblems {
    static  void ReverseArray(int []arr)
    { int size = arr.length;
        int i = 0;
        int j =size-1;

       while ((i< j)){
           //swap
           int temp = arr[i];
           arr[i]  = arr[j];
           arr[j]= temp;
           //i ki aage badhao
           i++;
           //j ko piche lao
           j--;
       }
       // now you array has been reversed
        // print
        for(int k: arr){
            System.out.print(k+" ");
        }
    }
static void ShiftBy1(int[]arr){
         int size = arr.length;
         //storing the data of the last element
         int temp = arr[size-1];

         for(int i = size-1; i>0;i--)
         {
             arr[i]=arr[i-1];
         }
         // now copying the data of thelast elementin first

        arr[0]=temp;
    for(int k: arr){
        System.out.print(k+" ");
    }


}

static void printAlternate(int [] arr){
        int n = arr.length;
        int i = 0;
        int j = n-1;
        while(i<=j){
            if(i == j)
            {
                System.out.println(arr[i]);
                return ;
            }
            else {
                // i<j
                System.out.println(arr[i]);
                i++;
                System.out.println(arr[j]);
                j--;

            }
        }

}
    static int  getMode(int [] arr){
   HashMap<Integer,Integer> freq = new HashMap<>();
   for(int num : arr){
       freq.put(num,freq.getOrDefault(num,0)+1);
   }
//   for (int i: freq.keySet()){
//       // i -> will repersent key
//       System.out.println(i+ " -> "+freq.get(i));
//   }
 int maxFreq = -1;
   int  maxFreqwaliKey=-1;
   for(int key: freq.keySet())
   {
       int currnetKey = key;
       int currentKeyKiFrequency = freq.get(key);
       if(currentKeyKiFrequency> maxFreq){
           maxFreq = currentKeyKiFrequency;
           maxFreqwaliKey = currnetKey;
       }
   }
   // jab loop se vahr aaoge toh max freq wali key ready hogi
        return maxFreqwaliKey;
    }
    static  int [] gerHighestLowestFreqElement(int []arr){
        HashMap<Integer,Integer> freq = new HashMap<>();
        for(int num : arr){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        int highestFreq = Integer.MIN_VALUE;
        int highestNum = -1;
        for (int key: freq.keySet()){
            int currentKey = key;
            int currentFreq = freq.get(key);
            if(currentFreq>highestFreq)
            {
                // highest ko update krna chaiye
                highestFreq = currentFreq;
                highestNum = currentKey;

            }
        }
        int lowestFreq = Integer.MAX_VALUE;
        int lowestNum = -1;
        for(int key:freq.keySet()){
            int currentKey = freq.get(key);
            int currentFreq = freq.get(key);
            if(currentFreq<lowestFreq){
                // its time to update
                lowestFreq = currentFreq;
                lowestNum = currentKey;

            }

        }
        int ans[] = {highestNum,lowestNum};
    return  ans;
    }


    static void shiftByKPosition(int[] arr, int k) {
        int n = arr.length;
        k = k % n;

        int[] pos = new int[k];

        // Store last k elements
        for (int i = 0; i < k; i++) {
            pos[i] = arr[n - k + i];
        }

        // Shift remaining elements right
        for (int j = n - 1; j >= k; j--) {
            arr[j] = arr[j - k];
        }

        // Put stored elements at the beginning
        for (int i = 0; i < k; i++) {
            arr[i] = pos[i];
        }

        for (int t : arr) {
            System.out.println(t);
        }
    }


    static void main(){
        int arr[]= {1,2,3,4,5,6};
//        ReverseArray(arr);
//        System.out.println("");
//        ShiftBy1(arr);
        printAlternate(arr);
        int brr[]={1,2,2,3,3,3,3,4,4,4,4,5,5,5,5};
        int mode = getMode(brr);
        System.out.println(mode);
       int [] ans = gerHighestLowestFreqElement(brr);
        System.out.println("Lowest Freq: "+ans[1]);
        System.out.println("Highest Freq: "+ans[0]);
    }
}
