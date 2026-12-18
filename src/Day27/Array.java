package Day27;

public class Array {
    static  double getAverage(int [] arr) {
        int sum = 0;
        for (int i:arr) {
            sum += i;
        }
        int size = arr.length;
        double avg = sum/ size;
        return avg;
    }
    static  int[] multipyByten(int []arr) {
        int size = arr.length;
        int newArray[] = new int [size];
        for(int i=0; i<size; i++) {
            int element = arr[i];
            int newElement = element*10;
            newArray[i] = newElement;

        }//return updated arrry
        return newArray;
    }
    static  int searchElement(int[]arr,int a) {
        int b=0;
        for(int i=0; i< arr.length; i++) {
            if(a==arr[i]) {
                b=arr[i];
            }

        }
        if(b==0)
        {
            System.out.println("element is not avilable");
        }
        return b;
    }

    static  int FindMaximun(int[] arr) {
        int maximum=0;
        for(int i=0; i< arr.length; i++) {
            if(maximum<=arr[i])
            {
                maximum= arr[i];
            }

        }
        return maximum;
    }
    static int[] Sum(int[] arr) {

        int pos = 0, neg = 0;

        for (int i = 0; i < arr.length; i++) {

            if (arr[i] < 0) {
                neg += arr[i];
            } else {
                pos += arr[i];
            }
        }

        return new int[] {pos, neg};
    }

    static int[] countzeroandones(int[]arr) {
        int countzero=0;
        int countones =0;
        for (int i = 0; i < arr.length; i++) {

            if (arr[i] == 1) {
                countones++;
            } else {
                countzero++;
            }
        }
        int []ans = {countones,countzero};
        return ans;

    }

    static int Unsortedelement(int []arr){


        for(int i=0;i< arr.length;i++)
        {
            if(arr[i+1]<=arr[i])
            {
               return arr[i+1];
            }
        }
        return -1;
    }

    static int[] Swapalternateelement(int [] arr){
       int size = arr.length;
        int newArray[] = new int [size];
        for(int i=0;i< arr.length-1;i=i+2){
            arr[i]=arr[i]^arr[i+1];
            arr[i+1]=arr[i]^arr[i+1];
            arr[i]=arr[i]^arr[i+1];
            newArray[i]=arr[i];
            newArray[i+1]=arr[i+1];
        }
        return newArray;

    }
    static void main(String[] args) {
        int[] arr = {2,4,3,3};
        System.out.println(getAverage(arr));
        int a[]= multipyByten(arr);
        for(int i = 0; i< a.length; i++) {
            System.out.print(a[i]+" ");
        }

        System.out.println(searchElement(arr,4));
        System.out.println(FindMaximun(arr));
        int[] brr = {2,-3,-1,4,6,-9};
        int[] n=Sum(brr);
        for (int i=0; i<n.length; i++)
        {
            System.out.println(n[i]);
        }
        int[]crr= {1,1,1,0,0,1,0,0};
        int[] ans=countzeroandones(crr);
        System.out.println("Count of zeros in array:"+ans[1]);
        System.out.println("Count of ones in array:"+ans[0]);
         int []drr={1,2,3,4,5,3,2,1};
        System.out.println(Unsortedelement(drr));


        int []err = {1,2,3,4,5,6};
        int[] ne = Swapalternateelement( err);
        for(int i =0;i<ne.length;i++) {
            System.out.print(" "+ne[i]+" ");
        }
    }

}
