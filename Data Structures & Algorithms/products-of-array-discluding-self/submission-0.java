class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] results = new int[nums.length];
        int[] predix = new int[nums.length];
        int[] suffix = new int[nums.length];

        predix[0] = 1;
        for(int i = 1; i < nums.length; i++){
            predix[i] = nums[i - 1] * predix[i - 1];
        }

        suffix[nums.length - 1] = 1;
        for(int i = nums.length - 2; i >= 0; i--){
            suffix[i] = suffix[i + 1] * nums[i + 1];
        }

        for(int i = 0; i < nums.length; i++){
            results[i] = predix[i] *  suffix[i];
        }
        return results; 
    }
}  
