class Solution {
    public int[] productExceptSelf(int[] nums) {
        int size = nums.length;
        int[] prefixProduct = new int[size];
        int[] suffixProduct = new int[size];

        int[] result = new int[size];

        prefixProduct[0]=1;
        for(int i = 1 ; i < size ; i++)
        {
            prefixProduct[i] = prefixProduct[i-1] * nums[i-1];
        }

        suffixProduct[size-1]=1;
        for(int i = size-2 ; i >= 0 ; i--)
        {
            suffixProduct[i] = suffixProduct[i+1] * nums[i+1];
        }

        for(int i = 0 ; i < size ; i++)
        {
            result[i] = prefixProduct[i] * suffixProduct[i];
        }

        return result;
        
    }
}  
