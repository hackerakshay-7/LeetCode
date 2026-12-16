class Solution {
    private void calc(int nums[], int prefix[], int[] postfix) {
        int n = nums.length;
        prefix[0] = 1;
        postfix[n-1] = 1;
        for (int i = 1, j = n - 2; i < n; i++) {
            if (nums[i] >= nums[i - 1]) {
                prefix[i] = prefix[i - 1] + 1;
            } else {
                prefix[i] = 1;
            }
            if (nums[j] <= nums[j + 1]) {
                postfix[j] = postfix[j + 1] + 1;
            } else {
                postfix[j] = 1;
            }
            j--;
        }

    }

    public int longestSubarray(int[] nums) {
        int n = nums.length;
        if (n <= 2)
            return n;
        int prefix[] = new int[n];
        int suffix[] = new int[n];
        int maxlen = 0;

        calc(nums, prefix, suffix);
        for (int i = 0; i < n; i++) {
            if (i > 0) {
                maxlen = Math.max(maxlen, prefix[i-1]+1);
            }
            if (i < n - 1) {
                maxlen = Math.max(maxlen, suffix[i+1]+1);
            }
            if (i > 0 && i < n - 1 && nums[i - 1] <= nums[i + 1]) {
                maxlen = Math.max(maxlen, prefix[i-1] + suffix[i+1] + 1);
            }
        }
        return maxlen;
    }
}