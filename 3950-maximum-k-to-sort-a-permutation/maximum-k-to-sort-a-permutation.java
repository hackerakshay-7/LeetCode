class Solution {
    public int sortPermutation(int[] nums) {
        int xor = -1; // all bits set
        int n = nums.length;
        for(int i=0;i<n;i++){
            if(nums[i]!=i) xor&=nums[i];
        }
    return xor==-1?0:xor;}
}