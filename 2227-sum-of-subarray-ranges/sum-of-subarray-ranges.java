class Solution {
    public long subArrayRanges(int[] nums) {
        long sum = 0l;
        int n = nums.length;
        for(int i =0;i<n;i++){
            int max = nums[i];
            int min = nums[i];
            for(int j = i+1;j<n;j++){
                max = Math.max(max,nums[j]);
                min= Math.min(min,nums[j]);
                sum+=max-min;
            }
        }
    return sum;}
}
/**
class Solution {
    // sum of subarray maximums - sum of subarray minimums
    public long subArrayRanges(int[] nums) {
        long sum =0l;
        int n = nums.length;
        int ng[] = new int[n];
        int ns[] = new int[n];
        int pg [] = new int[n];
        int ps[] = new int[n];

        for(int i =0;i<n;i++){
            sum = sum + (ng[i])
        }
    }
   private void nge(int arr [] , int nums[]){

   }
   private void pge(int arr [] , int nums[]){}
   private void pse(int arr [] , int nums[]){}
   private void nse(int arr [] , int nums[]){} 
} */