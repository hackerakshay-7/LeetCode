class Solution {
    public String kthDistinct(String[] arr, int k) {
        int count = 0;
        Map <String,Integer> map = new LinkedHashMap<>();
        for(String a : arr){
            map.put(a,map.getOrDefault(a,0)+1);
        }
        for(Map.Entry<String,Integer> et : map.entrySet()){
            if(et.getValue()>1) continue;
            else{
                count++;
            }
            if(count == k) return et.getKey();
        }
  return "";  }
}