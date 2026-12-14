class Solution {
    public int[] twoSum(int[] nums, int target) {
        int l = 0;
        int r = 0;
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();

        for(int i = 0 ; i < nums.length ; i++)
        {
            map.put(nums[i],i);
        }

        for(int i = 0 ; i < nums.length ; i++)
        {
            int num = target-nums[i];
            if(map.containsKey(num) && map.get(num) != i)
            {
                l=i;
                r=map.get(num);
                break;
            }
        }

        return new int[]{l,r};
        
    }
}
