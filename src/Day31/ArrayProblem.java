package Day31;
import java.util.ArrayList;
import java.util.List;

public class ArrayProblem {
    static  List<Integer>findDisppeardNumbers(int[]nums){
        List<Integer> ans = new ArrayList<>();
int n = nums.length;
for(int index =0; index<n; index++){
    int value = Math.abs(nums[index]);
    int position = value -1;
    // mark kardo ye position
    if(nums[position]>0){
        nums[position]=-nums[position];
    }

}
// travel array and whenever you encounter a positive value  prin the number at the same time
        for(int i=0;i<n;i++){
            if (nums[i] > 0) {

                int valueAtThisIndex = i+1;
                ans.add(valueAtThisIndex);
            }
        }
        return  ans;
    }

    static void main(String[] args) {
        int arr[]= {1,2,3,2,4,3};
        System.out.println(findDisppeardNumbers(arr));
    }
}
