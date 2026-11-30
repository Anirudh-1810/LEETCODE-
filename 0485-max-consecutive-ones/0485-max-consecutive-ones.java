class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int max =0;
        int r=0;
        for(int i =0;i<nums.length;i++){
            if(nums[i]==1){
                r++;
                max=Math.max(max,r);
            }
            else{
                r=0;
            }
            
        }
        return max;
    }
}