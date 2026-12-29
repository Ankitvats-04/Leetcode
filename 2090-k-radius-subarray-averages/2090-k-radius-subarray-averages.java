import java.util.*;
class Solution {
    public int[] getAverages(int[] nums, int k) {
        int[] avg = new int[nums.length];
        long sum =0;
        Arrays.fill(avg,-1);
        int window = 2*k+1;

        if(window>nums.length){
            return avg;
        }

        for(int i=0; i<window;i++){
            sum+=nums[i];
        }
        avg[k] = (int)(sum/window);

        for(int i=window; i<nums.length; i++){
            sum = sum-nums[i-window]+nums[i];
            int center = i-k;
            avg[center] = (int)(sum/window);
        }
       

        return avg;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna