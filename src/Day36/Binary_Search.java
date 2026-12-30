package Day36;

public class Binary_Search {
    static int BinarySearch(int []arr, int k){
        int n = arr.length;
        int start = 0;
        int end = n-1;
        int mid = start+ (end-start)/2;



        while(start<=end)
        {// compare target with midvalue
            if(arr[mid]==k){

                return mid;
                // target found;
            }
            else if( k >arr[mid]){
                start = mid +1;
                //go to the right side

            }
            else if(k<arr[mid]) {
                {
                    end=mid-1;
                }
                // go to the left side
            }
            mid = start+ (end-start)/2;

        }
return -1;
    }

    static void main(String[] args) {
        int [ ]arr = {1,2,3,4,5,6,7,8,9};
        int k=3;
        System.out.println(BinarySearch(arr,k));
    }
}
