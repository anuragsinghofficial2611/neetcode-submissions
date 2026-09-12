class Solution {
    public int[] productExceptSelf(int[] nums) {
        int product = 1;
        int[] preproduct = new int[nums.length];
        int[] suffproduct = new int[nums.length];
        Arrays.fill(preproduct,1);
        Arrays.fill(suffproduct,1);
        for(int i = 1; i < nums.length ; i++){
            preproduct[i] = nums[i-1]*product;
            product = preproduct[i];
        }
        product = 1;
        for(int i = nums.length-2; i >= 0 ; i--){
            suffproduct[i] = nums[i+1]*product;
            product = suffproduct[i];
        }
        int[] arr = new int[nums.length];
        for(int i = 0; i < nums.length ; i++){
            arr[i] = preproduct[i]*suffproduct[i];
        }
        return arr;
    }
}  
