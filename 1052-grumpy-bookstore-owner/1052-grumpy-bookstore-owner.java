class Solution {
    public int maxSatisfied(int[] customers, int[] grumpy, int minutes) {
        int already = 0;
        // Already exit value
        for(int i=0; i<customers.length; i++){
            if(grumpy[i]==0){
                already+=customers[i];

            }
        }

        int additional = 0;
        int max1 = 0;
        for(int i=0; i<minutes; i++){
            if(grumpy[i]==1){
                additional+=customers[i];
            }
        }
        max1 = Math.max(max1, additional);

        for(int i=minutes; i<customers.length; i++){
            if(grumpy[i-minutes]==1){
                additional-=customers[i-minutes];
            }
            
            if(grumpy[i]==1){
                additional+=customers[i];
            }
            max1 = Math.max(max1, additional);
        }


        return max1+already;
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna