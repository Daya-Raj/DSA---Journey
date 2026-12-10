class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        int n = nums.length;
        int m = operations.length;
        Map<Integer,Integer> maps = new HashMap<>();
        for(int i = m-1;i>=0;i--){
            maps.put(operations[i][0],maps.getOrDefault(operations[i][1],operations[i][1]));
        }
        for(int i = 0;i<n;i++){
            nums[i]=maps.getOrDefault(nums[i],nums[i]);
        }
        return nums;
    }
}