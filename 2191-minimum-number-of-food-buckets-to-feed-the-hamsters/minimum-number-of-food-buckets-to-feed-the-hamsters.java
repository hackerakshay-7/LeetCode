class Solution {
   /*
   if(i-1<0 && i+1>=n && h.charAt(i)=='H') return -1; // len 1 and H
            if(c=='H' && i-1<0 && s.charAt(i+1)=='H') return -1; // HH---
            if(i==n-1 && s.charAt(i-1)=='H') return -1; //----HH
            if(c=='H' && s.charAt(i-1)=='H' && s.charAt(i+1)=='H') return -1; // HHH
 */

    public int minimumBuckets(String s) {
        int n = s.length();
        int ans = 0;
        int i =0;
        while(i<n){
            char c = s.charAt(i);
            if(c=='H'){
                if( i<n-1 && s.charAt(i+1)=='.') {ans++; i+=3;}
                else if( i>0 && s.charAt(i-1)=='.'){ ans++; i++;}
                else{
                    return -1;
                }

            }
            else{
                i++;
            }
        }
    return ans;}
}