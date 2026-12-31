class Solution {
   public static  int[] productExceptSelf(int[] nums) {
        int leftProd[] = new int[nums.length];
        int rightProd[] = new int[nums.length];

        for (int i = 0; i < nums.length; i++) {
            if (i == 0) {
                leftProd[i] = nums[i];
            } else {
                leftProd[i] = leftProd[i - 1] * nums[i];
            }
        }

        int n = nums.length;

        for (int i = n - 1; i >= 0; i--) {
            if (i == n - 1) {
                rightProd[i] = nums[i];
            } else {
                rightProd[i] = rightProd[i + 1] * nums[i];
            }
        }

        int ans[] = new int[n];

        for (int i = 0; i < n; i++) {
            if (i == 0) {
                ans[i] = rightProd[i + 1];
            } else if (i == n - 1) {
                ans[i] = leftProd[i - 1];
            } else {
                ans[i] = leftProd[i - 1] * rightProd[i + 1];
            }
        }

        return ans;
    }

}  
