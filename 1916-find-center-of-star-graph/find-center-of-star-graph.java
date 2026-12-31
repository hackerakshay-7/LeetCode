class Solution {
    public int findCenter(int[][] edges) {
        HashMap<Integer,Integer> map = new HashMap<>();
        int n = edges.length;
        for(int [] a : edges){
            map.put(a[0],map.getOrDefault(a[0],0)+1);
            map.put(a[1],map.getOrDefault(a[1],0)+1);
        }
        int ans = 0 , max = 0;
        for( Map.Entry<Integer,Integer> et : map.entrySet()){
            if(et.getValue() > max){
                max = et.getValue();
                ans = et.getKey();
            }
        }
   return ans; }
}