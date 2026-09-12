class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length ; i++){
            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
        }
        // PriorityQueue<int[]> heap = new PriorityQueue<>((a,b) -> b[1]-a[1]);
        // for(Map.Entry<Integer,Integer> entry : map.entrySet()){
        //     heap.add(new int[]{entry.getKey(),entry.getValue()});
        // }
        int[][] array = new int[nums.length][2];
        int i = 0;
        for(Map.Entry<Integer,Integer> entry: map.entrySet()){
            array[i][0] = entry.getKey();
            array[i][1] = entry.getValue();
            i++;
        }
        Arrays.sort(array,(a,b) -> b[1]-a[1]);
        int[] arr = new int[k];
        for(int j = 0; j < k ; j++){
            arr[j] = array[j][0];
        } 
        return arr;
    }
}
