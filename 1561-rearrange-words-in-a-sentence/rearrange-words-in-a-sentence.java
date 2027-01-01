class Solution {
    public String arrangeWords(String s) {
        int n = s.length();
        s = s.toLowerCase();
        TreeMap<Integer, List<String>> map = new TreeMap<>();
        int j = 0;
        for (int i = 0; i <= n; i++) {
            if (i==n || s.charAt(i) == ' ') {
                int len = i - j ;
                map.computeIfAbsent(len, k -> new ArrayList<>());
                map.get(len).add(s.substring(j, i));
                j = i + 1;
            }
        }
        
        StringBuilder ans = new StringBuilder(n);

        for (Map.Entry<Integer, List<String>> et : map.entrySet()) {
            for(String a : et.getValue()){
                ans.append(a);
                ans.append(' ');
            }
            
        }
       // ans.setCharAt(0, (char)(ans.charAt(0)-32));
       ans.setCharAt(0, Character.toUpperCase(ans.charAt(0)));
        ans.deleteCharAt(ans.length()-1);

   return ans.toString(); }
}