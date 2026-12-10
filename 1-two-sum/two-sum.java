class Solution {
    public int[] twoSum(int[] nums, int target) {
     // 4,5,3,2 target = 8 
     //i at 0 and j at 1 while i will remain at 0 j will traverse the whole array to find the target value /
     for(int i = 0 ; i < nums.length ; i++){
        for(int j = i + 1 ; j < nums.length ; j++){
            if(nums[i] + nums[j]== target){
                return new int[]{i , j };
            }
        }
     }
     //this is just to satisfy java compliler 
    return new int[]{};
    }
}