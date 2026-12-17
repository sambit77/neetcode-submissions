class Solution {
    public int trap(int[] height) {

        if (height == null || height.length == 0) {
            return 0;
        }
        int total = 0;

        int left = 0;
        int right = height.length -1;
        int leftMax = height[left];
        int rightMax = height[right];

        while(left < right)
        {
            if(leftMax < rightMax)
            {
                left++;
                leftMax = Math.max(leftMax, height[left]);
                total = total + leftMax - height[left];
            }
            else
            {
                right--;
                rightMax = Math.max(rightMax, height[right]);
                total = total + rightMax - height[right];
            }
        }

        return total;
        
    }
}
