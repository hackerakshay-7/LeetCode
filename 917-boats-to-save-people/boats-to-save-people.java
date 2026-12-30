class Solution {
    public int numRescueBoats(int[] people, int limit) {
        Arrays.sort(people);
        int n = people.length;
        int count =0;
        int i = 0, j = n-1;
        while(i<=j){
              if(limit>=(people[i]+people[j])){ i++;}
            j--;
             count++;
        }
   return count; }
}