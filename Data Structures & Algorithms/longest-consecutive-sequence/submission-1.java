class Solution {
    public int longestConsecutive(int[] nums) {
        HashSet<Integer> newNums = new HashSet<>();

        for(int num: nums){
            newNums.add(num);
        }

        int longest = 0;

        for(int num: newNums){
            if(!newNums.contains(num-1)){
                int count = 1;
                int current = num;
                while(newNums.contains(current + 1)){
                    count++;
                    current++;
                }
                longest = Math.max(longest, count);
            }
        }
        return longest;
    }
}
