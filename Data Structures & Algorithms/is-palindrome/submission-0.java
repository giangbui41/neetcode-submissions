class Solution {
    public boolean isPalindrome(String s) {
        String str = s.toLowerCase().replaceAll("[^a-z0-9]","");

        int left = 0; 
        int right = str.length() - 1;

        while(left < right){
            char f = str.charAt(left);
            char l = str.charAt(right);

            if(f != l) return false;
            left++;
            right--;
        }
        return true;
    }
}
