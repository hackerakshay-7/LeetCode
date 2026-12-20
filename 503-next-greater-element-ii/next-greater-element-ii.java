class Solution {
    // human looking to the right direction. they will only see incresaing building and cant see middle small ones
    public int[] nextGreaterElements(int[] nums) {
        int n = nums.length;
        int arr[] = new int[n];
        Stack<Integer> st = new Stack<>();
        for (int i = 2* n - 1; i >= 0; i--) {
           
                while (!st.isEmpty() && st.peek() <= nums[i%n]) {
                    st.pop();
                }
                if (st.isEmpty()){
                    arr[i %n] = -1;
                    st.push(nums[i%n]);}
                else {
                    arr[i%n] = st.peek();
                    st.push(nums[i%n]);
                }

        }
        // while(!st.isEmpty()){
        //     if(st.peek()> nums[n-1]){
        //         arr[n-1] = st.peek();
        //         break;
        //     }
        //     st.pop();
        // }

        return arr;
    }
}
/**
for(int i =0;i<nums.length;i++){
            if(!st.isEmpty() && st.peek()<nums[i]){
               st.pop();
               while(j<i){arr[j]=nums[i];j++;}
            }
            st.push(nums[i]);
        } */