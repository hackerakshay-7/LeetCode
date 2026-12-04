class Solution {
    public int firstMatchingIndex(String s) {
       int hariom=0;
       int e = s.length()-1;
       while(hariom<=e){
        if(s.charAt(hariom)==s.charAt(e)) return hariom;
        hariom++;
        e--;
       }
   return -1; }
}