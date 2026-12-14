
class Solution {
    public boolean hasDuplicate(int[] nums) {
        HashMap<Integer,Integer> map = new HashMap<Integer,Integer>();
        boolean hasDuplicate = false;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(map.containsKey(nums[i])) {
                hasDuplicate = true;
                break;
            }
            map.put(nums[i],1);
        }
        return hasDuplicate;
    }
}