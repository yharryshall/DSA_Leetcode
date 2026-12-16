class Solution {
    public int removeElement(int[] nums, int val) {
    int k = 0;
    for(int i = 0 ; i < nums.length ; i++){
       if(nums[i] != val){
        //ye important line hai 
        //ismw same array me channge kiya hai saare different elements ko aage laye hai 
        nums[k] = nums[i];
        k++;
       }
    }
    return k;
    }
}