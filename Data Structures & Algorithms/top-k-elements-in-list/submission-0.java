class Solution {
    public int[] topKFrequent(int[] nums, int k) {
    
        Map<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < nums.length ; i++)
        {
            if(map.containsKey(nums[i]))
            {
                int count = map.get(nums[i]);
                count++;
                map.put(nums[i],count);
            }
            else{
                map.put(nums[i],0);
            }
        }
        //Min heap
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> a[0]-b[0]);

        for(int key : map.keySet())
        {
            heap.offer(new int[]{map.get(key),key});
            if(heap.size() > k)
            {
                heap.poll();
            }
        }

        int[] res = new int[k];
        for(int i = 0 ; i < k ; i++)
        {
            res[i] = heap.poll()[1];
        }

        return res;
        
    }
}
