class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length ; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> b[1]-a[1]);
        for(Map.Entry<Integer,Integer> entry : map.entrySet()){
            heap.add(new int[]{entry.getKey(),entry.getValue()});
        }
        int[] arr = new int[k];
        for(int i = 0; i < k ; i++){
            arr[i] = heap.poll()[0];
        } 
        return arr;
    }
}
