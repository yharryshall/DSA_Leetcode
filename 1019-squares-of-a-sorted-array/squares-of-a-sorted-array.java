import java.util.*;
// class Solution {
//     public int[] sortedSquares(int[] nums) {
//         for(int i = 0 ; i < nums.length;i++){
//             nums[i] = nums[i] * nums[i];
//         }
//         Arrays.sort(nums);
//         return nums;
//     }
// }

class Solution {
    public int[] sortedSquares(int[] nums) {
       int n = nums.length;
       int answer[] = new int[n];
       int left = 0 ;
       int right = n - 1 ;
       int id = n-1;
        while(left<=right){
            int Lsqr = nums[left] * nums[left];
            int Rsqr = nums[right] * nums[right];
            if(Lsqr>Rsqr){
                answer[id] = Lsqr;
                left++;
                id--;
            } else{
                answer[id]= Rsqr;
                right--;
                id--;
            }
           
        }
        return answer;
    }
}