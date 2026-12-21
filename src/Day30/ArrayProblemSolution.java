
package Day30;

import java.util.*;

public class ArrayProblemSolution {

    static void FindSum(int[] arr, int k) {
        int n = arr.length;

        for (int i = 0; i < n - 2; i++) {
            if (arr[i] + arr[i + 1] + arr[i + 2] == k) {
                System.out.println(arr[i]);
                System.out.println(arr[i + 1]);
                System.out.println(arr[i + 2]);
                return;
            }
        }

        System.out.println("Triplet not found");
    }

    static List<List<Integer>> threeSum(int[] nums) {
        Set<List<Integer>> result = new HashSet<>();
        int n = nums.length;

        for (int i = 0; i < n - 2; i++) {
            for (int j = i + 1; j < n - 1; j++) {
                for (int l = j + 1; l < n; l++) {

                    if (nums[i] + nums[j] + nums[l] == 0) {
                        List<Integer> temp = new ArrayList<>();

                        temp.add(nums[i]);
                        temp.add(nums[j]);
                        temp.add(nums[l]);

                        Collections.sort(temp);
                        result.add(temp);
                    }
                }
            }
        }

        return new ArrayList<>(result);
    }

    static void duplicteRemove(int[] nums) {

        // Phase 1
        int slow = 0;
        int fast = 0;

        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
                break;
            }
        }

        // Phase 2
        slow = 0;

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        System.out.println("Duplicate: " + slow);
    }

    static void FirstRepeatingElement(int[] nums) {

        // Phase 1
        int slow = 0;
        int fast = 0;

        while (true) {
            slow = nums[slow];
            fast = nums[nums[fast]];

            if (slow == fast) {
               break;
            }
        }

        // Phase 2
        slow = 0;

        while (slow != fast) {
            slow = nums[slow];
            fast = nums[fast];
        }

        System.out.println("repeating element " + slow);
    }

    static  int repeatingelement(int []nums)
    {
        HashMap<Integer,Integer> freq= new HashMap<>();
        // freq store
        for (int num:nums){
            freq.put(num,freq.getOrDefault(num,0)+1);
        }
        for(int i:nums){
            if(freq.get(i)>1){
                return i;

            }
        }

 return 0;   }


    static int pivotindes(int []nums){
        int n = nums.length;
        int leftSum [] = new int[n];
        int rightSum [] = new int[n];
        //fill left su wala array
        leftSum[0] = nums[0];
        for(int i = 1 ; i<n;i++){
            leftSum[i] = leftSum[i-1]+ nums[i];

        }
        // fill right sum wala array
        rightSum[n-1]=  nums[n-1];
        for(int i =n-2 ; i>=0;i--){
            rightSum[i]=rightSum[i+1]+nums[i];
        }
        //cheack for equality
        for(int i =0;i<n;i++){
            if(leftSum[i]==rightSum[i]){
                return i;
            }
        }

        return -1;
    }


    static void main(String[] args) {

        int[] arr = {1, 2, 3, 4, 5, 7, 8};
        int k = 9;

        FindSum(arr, k);

        List<List<Integer>> ans = threeSum(arr);

        for (List<Integer> triplet : ans) {
            System.out.println(triplet);
        }

        int[] brr = {1, 2, 3, 4, 2, 4, 5};

        duplicteRemove(brr);
        FirstRepeatingElement(brr);
        System.out.println(repeatingelement(brr));
        int crr[]={1,7,3,6,5,6};
        System.out.println(pivotindes(crr));
    }
}
