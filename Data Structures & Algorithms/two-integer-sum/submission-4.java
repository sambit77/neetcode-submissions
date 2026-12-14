class Solution {
    public int[] twoSum(int[] nums, int target) {
        int left = -1;
        int right = -1;
        
        Map<Integer,Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length ; i++)
        {
            map.put(nums[i],i);
        }

        for(int i = 0 ; i < nums.length ; i++)
        {
            int lookup = target - nums[i];
            if(map.containsKey(lookup) && map.get(lookup) != i)
            {
                left = i;
                right = map.get(lookup);
                break;
            }
        }
        return  new int[]{left,right};

    }
}