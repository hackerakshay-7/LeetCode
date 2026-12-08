class Solution {
    public int minimumAverageDifference(int[] nums) {
        long minscore = Long.MAX_VALUE;
        int n = nums.length;
        long [] prefix = new long [n];
        long [] postfix = new long[n];
        int ans = -1;
        int i = 0 , j = n-1;
        long presum =0, postsum=0;
        while(i<n){
            presum+=nums[i];
            prefix[i]= presum;
            postsum+=nums[j];
            postfix[j]=postsum;
            i++;j--;
        }
        i=0;
        for(;i<n;i++){
            long a ;
            if(i<n-1) { a = Math.abs((prefix[i]/(i+1))-((postfix[i]-nums[i])/(n-i-1)));}
            else{a = (prefix[i]/(i+1));}
            if(a<minscore){ ans = i; minscore = a;}
        }
   return ans; }
}