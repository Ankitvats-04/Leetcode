class Solution {
    public int maxScore(int[] cardPoints, int k) {
        int sum=0;
        int max1 = 0;

        for(int i=0; i<k; i++){
            sum+=cardPoints[i];
        }
        max1 = Math.max(max1, sum);

        int right = cardPoints.length-1;
        for(int i=k-1;i>=0; i--){
            sum-=cardPoints[i];
            sum+=cardPoints[right];
            max1 = Math.max(max1,sum);
            right--;
        }
      return max1;
        
    }
}

// Synced seamlessly with LeetHub Pro
// Pro features: https://bit.ly/leethubpro | Free version: https://bit.ly/leethubv4
// Get it here: https://chromewebstore.google.com/detail/bcilpkkbokcopmabingnndookdogmbna