class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer, Integer> map=new HashMap<>();
        for(int i=0; i<nums.length; i++){
            int key=nums[i];
            map.put(key, map.getOrDefault(key, 0)+1);
        }
        PriorityQueue<Integer> pq=new PriorityQueue<>((a, b)->map.get(a)-map.get(b));
        
        for(int key:map.keySet()){
            pq.add(key);

            if(pq.size()>k){
                pq.poll();
            }
        }
        int[] result=new int[k];
        for(int i=0; i<k; i++){
            result[i]=pq.poll();
        }
        return result;
    }
}
