class Solution {
    public long maxProduct(int[] nums) {
        int a = 0,b=0;
        for(int z : nums){
            if(Math.abs(z)>Math.abs(a)){
                b=a;
                a=z;
                
            }
            else if(Math.abs(z)>Math.abs(b)){
                b=z;
            }
        }
        if(b==0)  return 0;

        return 1l*Math.abs(a)*Math.abs(b)*1000_00;
    }
}