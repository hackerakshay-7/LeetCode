class Solution {
    public String replaceDigits(String s) {
        int n = s.length();
        StringBuilder sb = new StringBuilder(n);
        for (int i = 1; i < n; i += 2) {

            sb.append(s.charAt(i - 1));

            int one = (int) (s.charAt(i - 1));
            int two = s.charAt(i) - '0';
            sb.append((char) (one + two));

        }
        if(n%2!=0) sb.append(s.charAt(n-1));
        return sb.toString();
    }
}