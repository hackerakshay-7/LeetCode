class Solution {
    // constant space sorting 0(nlogn) or  
    // hashmap 0(N)
    // boolean[101] could also work;
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        TreeSet<Integer> set = new TreeSet<>();
        ArrayList<Integer> ans = new ArrayList<>();
        for(int a : bulbs){
            if(set.contains(a)){ set.remove(a);}
            else{ set.add(a);}
        }
        for(int a : set){
            ans.add(a);
        }
        return ans;
    }
}
/**
class Solution {
    // constant space sorting 0(nlogn) or  
    // hashmap 0(N)
    public List<Integer> toggleLightBulbs(List<Integer> bulbs) {
        Collections.sort(bulbs);
        ArrayList<Integer> ans = new ArrayList<>();
        int count = 1;
        for (int i = 1; i < bulbs.size(); i++) {
            if (bulbs.get(i - 1).equals(bulbs.get(i)) ) {
                count++;
            } else {
                if (count % 2 != 0) {
                    ans.add(bulbs.get(i-1));
                }
                count = 1;
            }
        }
        if (!bulbs.isEmpty() && count % 2 != 0) {
            ans.add(bulbs.get(bulbs.size() - 1));
        }
        return ans;
    }
} */