
import java.util.Arrays;

public class Find_closest {
    public static void main(String[] args) {
        int[] nums = {-1,2,1,-4};
        int target = 1;
        Solution solution = new Solution();
        int closest = solution.threeSumClosest(nums, target);
        System.out.println(closest);
    }
}
class Solution {
    public int threeSumClosest(int[] nums, int target) {
      
        Arrays.sort(nums);
        int sum =0;
       int closest = nums[0]+nums[1]+nums[2];   
        for(int i=0 ; i<nums.length ; i++){
            int l = i + 1;
            int r = nums.length - 1;
            while (l<r){
                sum = nums[i]+nums[l]+nums[r];
                if(Math.abs(sum-target)<Math.abs(closest-target)){
                    closest = sum;
                }
                if(sum==target)
                return sum;
                
                else if(sum<target){
                    l++;
                }
                else{
                    r--;
                }
            }
        }
         
        return closest;
    }
}