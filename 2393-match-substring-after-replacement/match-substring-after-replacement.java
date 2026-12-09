class Solution {
    public boolean matchReplacement(String s, String sub, char[][] mappings) {
        HashMap<Character, HashSet<Character>> map = new HashMap<>();
        for (int i = 0; i < mappings.length; i++) {
            map.putIfAbsent(mappings[i][0], new HashSet<>());
            map.get(mappings[i][0]).add(mappings[i][1]);
        }
        int n = s.length();
        int m = sub.length();
        for (int i = 0; i <= n - m; i++) {

            int count = 0;
            int k = 0;
            while (k < m) {
                char target = s.charAt(i + k);
                char source = sub.charAt(k);
                if (source == target || (map.containsKey(source) && map.get(source).contains(target))) {
                    count++;
                }
                else{
                    break;
                }
                k++;
            }
            if (count == m)
                return true;
        }
        return false;
    }
}