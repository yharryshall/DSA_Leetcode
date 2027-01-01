// class Solution {
//     public void sortColors(int[] nums) {
//         int CountZero = 0 ;
//         int CountOne = 0 ;
//         int CountTwo = 0 ;
//         for(int i =0 ; i < nums.length ; i++){
//             if(nums[i]== 0){
//                 CountZero++;
//             }
//             else if(nums[i]== 1){
//                 CountOne++;
//             }
//             else{
//                 CountTwo++;
//             }
//         }
//         int index = 0 ;
//         for(int i = 0 ; i < CountZero ; i++){
//             nums[index] = 0;
//             index++;
//         }
//          for(int i = 0 ; i < CountOne ; i++){
//             nums[index] = 1;
//             index++;
//         }
//          for(int i = 0 ; i < CountTwo ; i++){
//             nums[index] = 2;
//             index++;
//         }
//     }
// }
// class Solution {
//    public void sortColors(int[] nums){
//       int left = 0;
//       int mid = 0;
//       int right = nums.length -1 ;
//       while(mid <= right){
//         if(nums[mid] == 0){
//             swap(nums , left , mid );
//             left++;
//             mid++;
//         }
//         else if(nums[mid] == 1){
//             mid++;
//         }else{
//             swap(nums , mid , right);
//             right--;
//         }
//       }
//    }
   
//    public void swap(int nums[] , int i , int j){
//     int temp = nums[i];
//     nums[i] = nums[j];
//     nums[j] = temp;
//    }
// }
class Solution {
    public void sortColors(int[] nums){
        int count0 = 0;
        int count1= 0;
        int count2 = 0;
        int arr[] = new int[nums.length];
        for(int i = 0 ; i < nums.length ; i++){
            if(nums[i] == 0){
                count0++;
            }
            else if(nums[i]== 1 ){
                count1++;

            }else{
                count2++;
            }
        }
        int index =  0 ;
        for(int i = 0 ; i < count0 ; i++){
            nums[index] = 0;
            index++;
        }
         for(int i = 0 ; i < count1 ; i++){
            nums[index] = 1;
            index++;
        }
         for(int i = 0 ; i < count2 ; i++){
            nums[index] = 2;
            index++;
        }
        
    }
}