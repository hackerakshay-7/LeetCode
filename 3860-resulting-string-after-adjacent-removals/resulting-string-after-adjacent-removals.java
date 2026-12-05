class Solution {
    public String resultingString(String s) {
        // Stack<Character> st = new Stack<>();
        StringBuilder sb = new StringBuilder(s.length());
        for (char a : s.toCharArray()) {
            if (sb.length() > 0) {
                char c = sb.charAt(sb.length()-1);
                // if ( c== (int) (a - 1) || (int)c == (int) (a + 1))
                //     sb.deleteCharAt(sb.length()-1);
                // else if (( c == 'a' && a == 'z') || ( c == 'z' && a == 'a'))
                //      sb.deleteCharAt(sb.length()-1);
                if( Math.abs(c-a)==1 || Math.abs(c-a)==25) sb.deleteCharAt(sb.length()-1);
                else {
                   sb.append(a);
                }
            }
            else{
                sb.append(a);
            }
        }
        // for (Character a : st) {
        //     sb.append(a);
        // }
        return sb.toString();
    }
}