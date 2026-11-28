class Solution {
    public int missingNumber(int[] nums) {
        // (nums+(nums+1))/2

        int ans=0;
        int i=0;
        for(i=0;i<nums.length;i++){
            ans=ans+i-nums[i];
        }
        ans=ans+i;
        return ans;
    }
}
