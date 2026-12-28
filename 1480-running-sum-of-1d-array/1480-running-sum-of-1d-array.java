class Solution {
    public int[] runningSum(int[] nums) {
        int sum =0 ;
        int n = nums.length;
        int[] ans = new int[n];
        for(int i=0; i<nums.length; i++){
            sum= sum+nums[i];
            ans[i] = sum;

        }

        return ans;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna