
class Solution {
    public int longestConsecutive(int[] nums) {
        if(nums.length == 0)
        {
            return 0;
        }
        Set<Integer> s = new HashSet<>();
        for(int n : nums)
        {
            s.add(n);
        }

        int max = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            int length = 1;
            if(!s.contains(nums[i]-1))
            {
                while(s.contains(nums[i]+length))
                {
                    length++;
                }
            }
            max = Math.max(max, length);
        }

        return max;
        
    }
}
