class Solution {
    public int trap(int[] height) {
        int n = height.length;

        int[] leftMax = new int[n];
        int[] rightMax = new int[n];

        int max = height[0];
        
        leftMax[0] = max;
        for(int i = 0; i < n; i++) {
            max = Math.max(max, height[i]);
            leftMax[i] = max;
        }

        max = height[n-1];
        rightMax[n-1] = max;
        for(int i = n - 1; i >= 0; i--) {
            max = Math.max(max, height[i]);
            rightMax[i] = max;
        }

        int water = 0;
        for(int i = 0; i < n; i++) {
            int boundary = Math.min(leftMax[i], rightMax[i]);
            water += Math.max(0, boundary - height[i]);
        }

        return water;
    }
}