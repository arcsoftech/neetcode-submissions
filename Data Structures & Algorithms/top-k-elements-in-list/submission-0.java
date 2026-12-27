class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        for(Integer num: nums)
        {
            map.putIfAbsent(num, 0);
            map.put(num, map.get(num)+1);
        }
        Queue<Integer> queue = new PriorityQueue<>((a,b)->map.get(a)-map.get(b));
         for(Integer num: map.keySet())
         {
            queue.offer(num);
         }
         int size = queue.size();
         int a = size-k;
         while(a>0)
         {
            queue.poll();
            a--;
         }
         return queue.stream().mapToInt(Integer::intValue).toArray();

    }
}
