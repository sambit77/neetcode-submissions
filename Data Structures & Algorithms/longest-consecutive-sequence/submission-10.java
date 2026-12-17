class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> seen = new HashSet<>();

        for(int num : nums)
        {
            seen.add(num);
        }
        int max = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            int length = 0;
            if(!seen.contains(nums[i]-1))
            {
                while(seen.contains(nums[i]+length))
                {
                    length++;
                }
            }
            max = Math.max(max, length);
        }

        return max;

        
    }
}
