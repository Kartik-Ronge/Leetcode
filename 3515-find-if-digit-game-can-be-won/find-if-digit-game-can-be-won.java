class Solution {
    public boolean canAliceWin(int[] nums) {
        int diff = 0;
        for (int num : nums){
            if (num < 10){
                diff += num; 
            }else {
                diff -= num;
            }
        }
        return diff != 0;
    }
}