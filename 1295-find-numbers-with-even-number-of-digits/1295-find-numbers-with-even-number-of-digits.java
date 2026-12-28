class Solution {
    public int findNumbers(int[] nums) {
       int number = 0;
        for(int i=0; i<nums.length; i++){
            int count = 0;
            while(nums[i]>0){
                count++;
                nums[i]/=10;

            }
            if(count%2==0){
                number++;
            }
        }
        return number;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna