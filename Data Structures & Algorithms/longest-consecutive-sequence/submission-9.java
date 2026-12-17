
class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0)
            return 0;
        Arrays.sort(nums);
        int i = 1; 
        int max = 1;
        int streak = 1;
        int current = nums[0];

        while ( i < nums.length)
        {
            
            if(nums[i] == current+1)
            {
                streak++;
                current++;
            }
            else
            {
                current = nums[i];
                streak = 1;
            }
            while( i < nums.length && nums[i] == current)
                i++;
            max = Math.max(streak, max);
        
        }
        return max;
    }
}
