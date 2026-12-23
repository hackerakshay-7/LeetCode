class Solution {
    public long extremumRatioSum(int[] nums) {
        int n = nums.length;
        long count =0;
        int j = 0;
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i =0;i<n;i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
            while(map.size()>1){
                map.put(nums[j],map.get(nums[j])-1);
                if(map.get(nums[j])<=0) map.remove(nums[j]);
                j++;
            }
           count+=(i-j+1);
        }
        
    return count;}
}