class Solution {
public int longestConsecutive(int[] nums) {
        Arrays.sort(nums);

        if(nums.length == 0)
            return 0;

        int streak = 1;
        int max = 1;
        int current = nums[0];
        int i = 1;

        while(i < nums.length)
        {
            if(nums[i] == current+1)
            {
                streak++;
                current++;
                i++;
            }
            else
            {
                current = nums[i];
                streak=1;
                i++;
            }

            while (i < nums.length && nums[i] == current) {
                i++;
            }

            max = Math.max(max, streak);
        }

        return max;
        
    }
}
