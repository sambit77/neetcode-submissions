//import java.util.*;
class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        int isZeroCount = 0;
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(nums[i]!=0)
                product = product * nums[i];
            else
                isZeroCount++;
        }

        int[] arr = new int[nums.length];
        for(int i = 0 ; i < arr.length ; i++)
        {
            if(isZeroCount > 1)
            {
                arr[i] = 0;
            }
            else if(isZeroCount == 1)
            {
                arr[i] = nums[i] != 0 ? 0 : product;
            }
            else
            {
                arr[i] = product / nums[i];
            }
        }

        return arr;
        
    }
}  
