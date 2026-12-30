class Solution {
    public boolean isPalindrome(String s) {

        String lower = s.toLowerCase().replaceAll("[^a-z0-9]","");
        int left = 0;
        int right = lower.length()-1;
        while(left<right){
            if(lower.charAt(left)!=lower.charAt(right)){
                return false;
            }
            left++;
            right--;
        }
        return true;

        
    }
}