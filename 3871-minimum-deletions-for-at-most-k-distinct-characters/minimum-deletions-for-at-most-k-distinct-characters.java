class Solution {
    public int minDeletion(String s, int k) {
        int sum =0;
        int arr[] = new int[26];
        int count = 0;
        for(char c : s.toCharArray()){
            if(arr[c-'a'] ==0) count++;
            arr[c-'a']++;
        }
        if(count <=k) return 0;
        Arrays.sort(arr);
        for(int i =0;i<26;i++){
            if(arr[i]!=0){
                for(int j = i ; j< count - k + i ; j++){
                    sum+=arr[j];
                }
                break;
            }
        }
       


   return sum; }
}