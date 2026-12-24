package Day32;

public class KadanesAlgorithm {
    static int maxSubArray(int[] nums) {
        int sum =0;
        int maxi = Integer.MIN_VALUE;
        for(int i= 0; i<nums.length;i++){
            //step 1: sum create krte h
            sum = sum + nums[i];
            //step2: maxi update krte h
            maxi = Math.max(maxi,sum);
            //step3: sum check kete h for negative value
            if(sum<0)
            {
                sum=0;
            }

        }
        //return max value
        return maxi;
    }

    static void main(String[] args) {
        int [] arr = {-2,1,-3,4,-1,2,1,-5,4};

        System.out.println(maxSubArray(arr));
    }
}


