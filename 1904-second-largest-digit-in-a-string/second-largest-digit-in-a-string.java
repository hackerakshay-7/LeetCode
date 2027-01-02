class Solution {
    private void  smax(int [] max , int now){
        if(now > max[0]){
            max[1] = max[0];
            max[0] = now;
        }
        else if(now != max[0] && now > max[1]){ max[1] = now ;}
    }
    public int secondHighest(String s) {
        int n = s.length();
        int max [] = {-1,-1};
        for(int i =0;i<n;i++){
            char c = s.charAt(i);
            if(c >= '0' && c <= '9'){
                smax(max,c-'0');
            }
            if(max[1] ==8) return 8;
        }
   return max[1]; }
}